package com.omeron.ui.postdetails

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import coil.request.ImageRequest
import com.omeron.R
import com.omeron.data.model.MediaType
import com.omeron.data.model.PostType
import com.omeron.data.model.db.PostEntity
import com.omeron.data.model.preferences.ContentPreferences
import com.omeron.databinding.ItemPostHeaderBinding
import com.omeron.ui.common.widget.RedditView
import com.omeron.ui.postlist.PostListAdapter
import com.omeron.util.extension.load
import com.omeron.util.extension.restoreTextSelection
import com.omeron.util.extension.setRatio
import com.omeron.util.extension.setSaved

class PostAdapter(
    private val contentPreferences: ContentPreferences,
    private val postClickListener: PostListAdapter.PostClickListener,
    private val onLinkClickListener: RedditView.OnLinkClickListener? = null
) : RecyclerView.Adapter<PostAdapter.ViewHolder>() {

    private var post: PostEntity? = null

    // Text to mark in the post body while the find bar is open; blank means no marks.
    var findQuery: String = ""
        set(value) {
            if (field == value) return
            field = value
            notifyItemChanged(0)
        }
    private var preview: String? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return ViewHolder(ItemPostHeaderBinding.inflate(inflater, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        post?.let { holder.bind(it) }
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int, payloads: MutableList<Any>) {
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, position, payloads)
        } else {
            post?.let { holder.update(it) }
        }
    }

    override fun getItemCount(): Int = 1

    fun setPost(post: PostEntity, fromCache: Boolean) {
        // A null payload = full re-bind (re-runs the media `when(post.type)` block in bind());
        // a non-null payload = light update() only. When the authoritative post arrives with
        // different media than what's shown - e.g. a search result opens as a media-less stub
        // (type LINK) and the re-fetched real post is IMAGE/VIDEO - we must full re-bind or the
        // header stays frozen on the stub's rendering. Same-media updates stay cheap (no flicker).
        // mediaUrl too: a search stub and its re-fetched post share type/preview, but only
        // the re-fetch carries the playable (signed) url - the click listener must rebind.
        val mediaChanged = this.post?.type != post.type ||
                this.post?.preview != post.preview ||
                this.post?.mediaUrl != post.mediaUrl
        var payload: Any? = null

        if (fromCache || this.post == null || mediaChanged) {
            // The post page has no still picture for a video; the one the list showed stays.
            preview = post.preview ?: preview
        } else {
            payload = post
        }

        this.post = post

        notifyItemChanged(0, payload)
    }

    override fun onViewAttachedToWindow(holder: ViewHolder) {
        holder.binding.textPostTitle.restoreTextSelection()
    }

    inner class ViewHolder(
        val binding: ItemPostHeaderBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(post: PostEntity) {
            binding.includePostMetrics.post = post
            binding.includePostFlairs.post = post

            binding.includePostInfo.run {
                this.post = post
                textPostAuthor.text = post.author
                textSubreddit.text = post.subreddit
                textPostAuthor.setOnClickListener { postClickListener.onUserClick(post.author) }
                textSubreddit.setOnClickListener { postClickListener.onSubredditClick(post.subreddit) }
            }

            binding.textPostTitle.text = post.title

            binding.includePostMetrics.setRatio(post.ratio)

            binding.includePostInfo.groupCrosspost.isVisible = false
            binding.includePostInfo.textPostAuthor.apply {
                setTextColor(ContextCompat.getColor(context, post.authorColor))
            }

            bindText(post)

            bindAwards(post)

            bindFlairs(post)

            when (post.type) {
                PostType.IMAGE -> {
                    bindImage(post) {
                        error(R.drawable.preview_image_fallback)
                        fallback(R.drawable.preview_image_fallback)
                    }
                    binding.imagePost.setOnClickListener { postClickListener.onImageClick(post) }
                }
                PostType.LINK -> {
                    bindImage(post) {
                        error(R.drawable.preview_link_fallback)
                        fallback(R.drawable.preview_link_fallback)
                    }
                    binding.imagePost.setOnClickListener { postClickListener.onLinkClick(post) }
                }
                PostType.VIDEO -> {
                    bindImage(post) {
                        error(R.drawable.preview_video_fallback)
                        fallback(R.drawable.preview_video_fallback)
                    }
                    // The header is bound again when the signed address replaces the unsigned one.
                    binding.imagePost.setOnClickListener {
                        if (post.hasUnsignedVideoUrl) {
                            Toast.makeText(it.context, R.string.video_not_ready, Toast.LENGTH_SHORT)
                                .show()
                        } else {
                            postClickListener.onVideoClick(post)
                        }
                    }
                }
                else -> {
                    // Ignore
                }
            }

            binding.buttonTypeIndicator.apply {
                when {
                    post.mediaType == MediaType.REDDIT_GALLERY ||
                            post.mediaType == MediaType.IMGUR_ALBUM ||
                            post.mediaType == MediaType.IMGUR_GALLERY -> {
                        visibility = View.VISIBLE
                        setIcon(R.drawable.ic_gallery)
                    }
                    post.type == PostType.VIDEO -> {
                        visibility = View.VISIBLE
                        setIcon(R.drawable.ic_play)
                    }
                    post.type == PostType.LINK -> {
                        isVisible = true
                        setIcon(R.drawable.ic_link)
                    }
                    else -> {
                        visibility = View.GONE
                    }
                }
            }

            // The post bound here is replaced by the network copy and updated through update(),
            // which does not set listeners again. Reading the adapter's post at click time keeps
            // the saved flag current, so the second tap removes the post from saved.
            binding.includePostMetrics.buttonMore.setOnClickListener {
                postClickListener.onMenuClick(this@PostAdapter.post ?: post)
            }

            binding.includePostMetrics.buttonSave.setOnClickListener {
                postClickListener.onSaveClick(this@PostAdapter.post ?: post)
            }

            when {
                post.crosspost != null -> {
                    binding.includeCrosspost.run {
                        root.isVisible = true
                        root.setOnClickListener { postClickListener.onClick(post.crosspost) }
                        title.text = post.crosspost.title
                        includePostInfo.post = post.crosspost
                        includePostInfo.textPostAuthor.text = post.crosspost.author
                        includePostInfo.textSubreddit.text = post.crosspost.subreddit
                        includePostInfo.textPostAuthor.setOnClickListener {
                            postClickListener.onUserClick(post.crosspost.author)
                        }
                        includePostInfo.textSubreddit.setOnClickListener {
                            postClickListener.onSubredditClick(post.crosspost.subreddit)
                        }
                        includePostInfo.groupCrosspost.isVisible = false
                    }
                }

                post.crosspostScrap != null -> {
                    binding.includeCrosspost.run {
                        root.isVisible = true
                        title.text = post.crosspostScrap?.title
                        includePostInfo.textPostAuthor.text = post.crosspostScrap?.author
                        includePostInfo.textSubreddit.text = post.crosspostScrap?.subreddit
                        includePostInfo.textPostAuthor.setOnClickListener {
                            post.crosspostScrap?.author?.let(postClickListener::onUserClick)
                        }
                        includePostInfo.textSubreddit.setOnClickListener {
                            post.crosspostScrap?.subreddit?.let(postClickListener::onSubredditClick)
                        }
                        includePostInfo.textPostDate.isVisible = false
                        includePostInfo.groupCrosspost.isVisible = false
                    }
                }

                else -> binding.includeCrosspost.root.isVisible = false
            }

            binding.includePostMetrics.setSaved(post.saved)
        }

        fun update(post: PostEntity) {
            binding.includePostMetrics.post = post
            binding.includePostFlairs.post = post

            binding.includePostMetrics.setSaved(post.saved)

            bindText(post)

            bindAwards(post)

            bindFlairs(post)
        }

        private fun bindText(post: PostEntity) {
            binding.textPost.apply {
                if (post.selfRedditText.isNotEmpty()) {
                    visibility = View.VISIBLE
                    setText(post.selfRedditText)
                    highlight(findQuery)
                    enableSelection()
                    setOnLinkClickListener(onLinkClickListener)
                } else {
                    visibility = View.GONE
                }
            }
        }

        private fun bindFlairs(post: PostEntity) {
            when {
                post.hasFlairs -> {
                    binding.includePostFlairs.root.visibility = View.VISIBLE
                    binding.includePostFlairs.postFlair.apply {
                        if (!post.flair.isEmpty()) {
                            visibility = View.VISIBLE

                            setFlair(post.flair)
                        } else {
                            visibility = View.GONE
                        }
                    }
                }
                post.isSelf -> {
                    binding.includePostFlairs.root.visibility = View.GONE
                }
                else -> {
                    binding.includePostFlairs.postFlair.visibility = View.GONE
                }
            }
            binding.includePostInfo.postFlair.apply {
                if (!post.authorFlair.isEmpty()) {
                    visibility = View.VISIBLE

                    setFlair(post.authorFlair)
                } else {
                    visibility = View.GONE
                }
            }
        }

        private fun bindAwards(post: PostEntity) {
            binding.awards.apply {
                if (post.totalAwards > 0) {
                    visibility = View.VISIBLE
                    setAwards(post.awards)
                } else {
                    visibility = View.GONE
                }
            }
        }

        private fun bindImage(
            post: PostEntity,
            requestBuilder: ImageRequest.Builder.() -> Unit = {}
        ) {
            binding.imagePost.apply {
                visibility = View.VISIBLE
                load(preview, !post.shouldShowPreview(contentPreferences), builder = requestBuilder)
            }
        }
    }
}
