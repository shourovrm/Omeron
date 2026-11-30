package com.omeron.ui.postmenu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.setFragmentResult
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.omeron.NavigationGraphDirections
import com.omeron.R
import com.omeron.data.model.db.PostEntity
import com.omeron.databinding.FragmentPostMenuBinding
import com.omeron.util.HtmlParser
import com.omeron.util.extension.copyToClipboard
import com.omeron.util.extension.doAndDismiss
import com.omeron.util.extension.openExpanded
import com.omeron.util.extension.openExternalLink
import com.omeron.util.extension.parcelable
import com.omeron.util.extension.serializable
import com.omeron.util.extension.shareExternalLink
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PostMenuFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentPostMenuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPostMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        openExpanded()

        val type = arguments?.serializable(BUNDLE_KEY_TYPE) ?: MenuType.GENERAL
        binding.type = type

        val post = arguments?.parcelable<PostEntity>(BUNDLE_KEY_POST)
        post?.let {
            binding.post = it
            initActions(it)
        }
    }

    private fun initActions(post: PostEntity) {
        val postUrl = "https://www.reddit.com${post.permalink}"

        with(binding) {
            buttonRefresh.setOnClickListener {
                doAndDismiss { setFragmentResult(REQUEST_KEY_REFRESH, bundleOf()) }
            }

            buttonSort.setOnClickListener {
                doAndDismiss { setFragmentResult(REQUEST_KEY_SORT, bundleOf()) }
            }

            buttonUser.setOnClickListener {
                doAndDismiss {
                    findNavController().navigate(NavigationGraphDirections.openUser(post.author))
                }
            }

            buttonSubreddit.setOnClickListener {
                val subreddit = post.subreddit.removePrefix("r/")
                doAndDismiss {
                    findNavController().navigate(NavigationGraphDirections.openSubreddit(subreddit))
                }
            }

            buttonOpen.setOnClickListener {
                doAndDismiss { openExternalLink(post.url) }
            }

            buttonShareLink.setOnClickListener {
                doAndDismiss { shareExternalLink(post.url) }
            }

            buttonSharePost.setOnClickListener {
                doAndDismiss { shareExternalLink(postUrl, post.title) }
            }

            buttonCopyText.setOnClickListener { copyText(post) }

            buttonCopyLink.setOnClickListener {
                doAndDismiss { copyToClipboard(R.string.link_clipboard_label, post.url) }
            }

            buttonCopyPostLink.setOnClickListener {
                doAndDismiss { copyToClipboard(R.string.link_clipboard_label, postUrl) }
            }

            buttonRemoveHistory.setOnClickListener {
                doAndDismiss {
                    setFragmentResult(REQUEST_KEY_REMOVE_HISTORY, bundleOf(BUNDLE_KEY_POST to post))
                }
            }

            buttonRemoveSaved.setOnClickListener {
                doAndDismiss {
                    setFragmentResult(REQUEST_KEY_REMOVE_SAVED, bundleOf(BUNDLE_KEY_POST to post))
                }
            }
        }
    }

    // Posts opened from the history carry only the HTML of their body, so it is parsed here.
    private fun copyText(post: PostEntity) {
        viewLifecycleOwner.lifecycleScope.launch {
            val body = HtmlParser(Dispatchers.Default).separateHtmlBlocks(post.selfTextHtml)
            val text = "${post.title}\n\n${body.toPlainText()}".trim()
            doAndDismiss { copyToClipboard(R.string.text_clipboard_label, text) }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    enum class MenuType {
        GENERAL, SUBREDDIT, USER, HISTORY, SAVED, DETAILS
    }

    companion object {
        private const val TAG = "PostMenuFragment"

        const val REQUEST_KEY_REMOVE_HISTORY = "REQUEST_KEY_REMOVE_HISTORY"
        const val REQUEST_KEY_REMOVE_SAVED = "REQUEST_KEY_REMOVE_SAVED"
        const val REQUEST_KEY_REFRESH = "REQUEST_KEY_REFRESH"
        const val REQUEST_KEY_SORT = "REQUEST_KEY_SORT"

        const val BUNDLE_KEY_POST = "BUNDLE_KEY_POST"
        private const val BUNDLE_KEY_TYPE = "BUNDLE_KEY_TYPE"

        fun show(
            fragmentManager: FragmentManager,
            post: PostEntity,
            type: MenuType = MenuType.GENERAL
        ) {
            PostMenuFragment().apply {
                arguments = bundleOf(
                    BUNDLE_KEY_POST to post,
                    BUNDLE_KEY_TYPE to type
                )
            }.show(fragmentManager, TAG)
        }
    }
}
