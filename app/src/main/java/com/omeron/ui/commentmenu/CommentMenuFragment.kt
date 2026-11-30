package com.omeron.ui.commentmenu

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.setFragmentResult
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.omeron.NavigationGraphDirections
import com.omeron.R
import com.omeron.data.model.Block
import com.omeron.data.model.Comment
import com.omeron.databinding.FragmentCommentMenuBinding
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

class CommentMenuFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentCommentMenuBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCommentMenuBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        openExpanded()

        val type = arguments?.serializable(BUNDLE_KEY_TYPE) ?: MenuType.DETAILS
        binding.type = type

        val comment = arguments?.parcelable<Comment.CommentEntity>(BUNDLE_KEY_COMMENT)
        comment?.let {
            binding.comment = it

            binding.textTitle.text = if (it.body.isFirstBlockText()) {
                (it.body.blocks.first().block as Block.TextBlock).text
            } else {
                it.subreddit
            }

            initActions(it)
        }
    }

    private fun initActions(comment: Comment.CommentEntity) {
        val url = "https://www.reddit.com${comment.permalink}"

        with(binding) {
            buttonUser.setOnClickListener {
                doAndDismiss {
                    findNavController().navigate(NavigationGraphDirections.openUser(comment.author))
                }
            }

            buttonSubreddit.setOnClickListener {
                val subreddit = comment.subreddit.removePrefix("r/")
                doAndDismiss {
                    findNavController().navigate(NavigationGraphDirections.openSubreddit(subreddit))
                }
            }

            buttonSave.run {
                setOnClickListener {
                    doAndDismiss {
                        setFragmentResult(REQUEST_KEY_COMMENT, bundleOf(BUNDLE_KEY_COMMENT to comment))
                    }
                }
                if (comment.saved) {
                    text = getString(R.string.unsave)
                    chipIcon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_save_filled)
                } else {
                    text = getString(R.string.save)
                    chipIcon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_save_outline)
                }
            }

            buttonOpen.setOnClickListener {
                doAndDismiss { openExternalLink(url) }
            }

            buttonShareLink.setOnClickListener {
                doAndDismiss { shareExternalLink(url) }
            }

            buttonCopyText.setOnClickListener { copyText(comment) }

            buttonCopyLink.setOnClickListener {
                doAndDismiss { copyToClipboard(R.string.link_clipboard_label, url) }
            }
        }
    }

    // The parsed body does not survive the fragment being recreated, but its HTML does.
    private fun copyText(comment: Comment.CommentEntity) {
        viewLifecycleOwner.lifecycleScope.launch {
            val body = HtmlParser(Dispatchers.Default).separateHtmlBlocks(comment.bodyHtml)
            val text = body.toPlainText()
            if (text.isEmpty()) {
                Toast.makeText(requireContext(), R.string.comment_no_text, Toast.LENGTH_SHORT).show()
                return@launch
            }
            doAndDismiss { copyToClipboard(R.string.text_clipboard_label, text) }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    enum class MenuType {
        USER, DETAILS
    }

    companion object {
        private const val TAG = "CommentMenuFragment"

        const val REQUEST_KEY_COMMENT = "REQUEST_KEY_COMMENT"

        const val BUNDLE_KEY_COMMENT = "BUNDLE_KEY_COMMENT"
        private const val BUNDLE_KEY_TYPE = "BUNDLE_KEY_TYPE"

        fun show(
            fragmentManager: FragmentManager,
            comment: Comment.CommentEntity,
            type: MenuType
        ) {
            CommentMenuFragment().apply {
                arguments = bundleOf(
                    BUNDLE_KEY_COMMENT to comment,
                    BUNDLE_KEY_TYPE to type
                )
            }.show(fragmentManager, TAG)
        }
    }
}
