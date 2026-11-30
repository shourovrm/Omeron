# 0.10.3 - 2026/11/30

### Added
- Select text on the post page: long-press a word in the title, post or
  a comment, drag the handles and tap Copy
- Copy text and link options in the post and comment menus

### Changed
- Long-press a comment's author, score or time to open its menu;
  long-pressing the text now selects it

# 0.10.2 - 2026/11/20

### Changed
- Comments no longer show profile pictures; the author name still opens
  the user

# 0.10.1 - 2026/11/20

### Added
- Comment authors show their profile picture; tap the picture or name to
  open the user
- The post page bar shows the community picture, and under the community
  the author and age; tap the author to open the user
- Join button on the community header

### Changed
- Community and user pages have a shorter header with the banner behind
  the picture, name and numbers, so posts start higher
- Community pictures, banners, member counts and user pictures load when
  logged in
- Comments use one header line instead of two

### Fixed
- GIFs standing still in the media viewer and in galleries
- Galleries of GIFs loading slowly: the thumbnail row no longer downloads
  every full file, and the next two pictures load ahead

# 0.10.0 - 2026/11/20

### Added
- The media viewer has a share button: share the picture or video link, or
  the post link
- The last feed page opens without a connection
- Each community remembers the sort chosen in it
- Videos linked in comments play in the app

### Changed
- Community search finds plain words such as "funny"
- The post page shows the full community name; Sort moved into the menu
- The Undo bar after a delete stays for 8 seconds
- History keeps the 100 newest posts
- A crosspost of a picture already in the feed is not shown twice
- The feed loads further ahead, and watched videos are kept for replay

### Fixed
- Crash when deleting several history posts at once
- Communities missing from search after changing the post sort
- Viewer buttons moving when a video starts
- Crash when switching tabs with a post open
- Feed stopping after a page of repeated posts
- A collapsed comment thread reopening while comments load
- Long press on a card's picture not selecting it
- Black box in place of a video's picture on the post page

# 0.9.1 - 2026/11/14

### Changed
- Lists load a smaller version of each picture, so tiles and thumbnails
  appear sooner and use less data
- The full-screen view shows that version at once and swaps in the
  original when it arrives
- Reopening a picture does not download it again

# 0.9.0 - 2026/11/14

### Changed
- Card and compact layouts are tighter and share one order: title, picture,
  then one line with community, age, score, comments, save and menu.
  Compact rows show a square picture on the left edge
- A post page shows its comments without waiting for the video address,
  and the first comments appear before the rest are ready
- Reopening a post within two minutes does not download it again
- Pictures and pages share their connections

### Fixed
- A feed could show the same post twice, and going back from the viewer
  landed on the first copy
- Searching saved posts and comments did the same work on every key
  press; it now waits for a pause in typing
- Tapping a row while it was being removed from a list could close the app

# 0.8.6 - 2026/10/28

### Fixed
- In the filmstrip, a swiped-to page briefly showed the previous post's
  picture under the new post's caption until its own picture loaded

# 0.8.5 - 2026/10/28

### Fixed
- The filmstrip could jump back to an earlier post while you swiped
  down, when the feed list changed behind the current post
- The app now checks the notification permission before posting a
  notification

# 0.8.4 - 2026/10/27

### Added
- Search a post: the search button in the post page bar finds text in the
  post and its comments, marks every match and steps between them
- The post title stays pinned under the bar, up to two lines, once you scroll
  past it; tap it to jump back to the top. The bar names the community
- People in the menu: the users you follow, with Manage and a long-press to
  unfollow
- The follow button on user pages is a star, filled while you follow, and its
  label switches to Unfollow

### Fixed
- Tapping a tile in gallery mode opened the post page before the filmstrip;
  it now opens the filmstrip
- Rotating in the filmstrip sometimes left the bottom tabs showing in
  landscape
- The sort badge on user pages drew on top of the follow button
- A wide gap between the sort and menu buttons on the post page

### Changed
- The app now builds with JDK 21 (Gradle 8.5, Android Gradle plugin 8.2)


# 0.8.0 - 2026/10/20

### Added
- New look: post pictures run full width with square corners instead of
  sitting in cards, posts are separated by space, text posts are a solid
  block with a large title, and the cobalt colours sit on neutral greys
- Saved posts carry a tick on their picture; saved tiles in the filmstrip
  grid get a circle
- You tab in the bottom bar: your saved posts, saved comments and history
  open straight away, with the profile switcher on top and Settings behind
  the gear icon; the menu keeps only community search, multis and
  communities
- Select several saved posts, saved comments or history entries: hold a
  row, then tick rows, a whole day of history, or everything, and unsave or
  remove them with Undo
- Card and compact layouts for saved posts, saved comments and history,
  each tab remembering its own
- "Clear" for recent searches
- Switch profile by tapping the profile row; the sheet lists every profile
  with Add profile and Manage profiles

### Fixed
- Saving a post from the filmstrip viewer did nothing, and posts opened
  there never reached History
- The filmstrip grid turned into full-width rows after going back from a
  post in search and on user pages
- Gallery thumbnails in the viewer are rounded squares instead of circles
- The menu button on compact saved rows sits at the right edge

# 0.7.0 - 2026/10/18

### Added
- Material 3 look: one spacing scale, nine text styles, filled 12dp cards,
  an 80dp bottom bar with an active pill, 56dp search field and 48dp touch
  targets on every screen, in light, dark and AMOLED themes
- Every screen behind the Reddit login wall now shows "Log in" instead of a
  retry that cannot succeed, including search, communities, users, multis
  and post details

### Changed
- Interface text rewritten in one calm voice: Join and Leave instead of
  Subscribe, "multi" instead of "multireddit", verb buttons on every
  confirmation dialog, and no technical wording in Settings
- The Teddit source and Gfycat links are gone; both services are offline
- Settings rows are plain list items; unused resources removed, so the APK
  is about 0.7 MB smaller

### Fixed
- The Reddit login saved on the device is no longer included in Android
  backups
- Info bar text wraps beside its button instead of running under it on
  narrow screens
- Building without a signing keystore produces an unsigned APK instead of
  failing

# 0.6.7 - 2026/10/14

### Changed
- About screen and README now describe Omeron as a lightweight Reddit
  client whose saved posts, history and subscriptions stay on the device

# 0.6.6 - 2026/10/14

### Added
- Gallery posts in the Filmstrip viewer show a strip of thumbnails at the
  top: the image on screen is outlined, the strip follows as you swipe,
  and tapping a thumbnail opens that image

# 0.6.5 - 2026/10/14

### Added
- Rotate button in the Filmstrip viewer: switches between landscape and
  portrait while the viewer is open; a post page opened from it uses the
  device's own orientation, and closing the viewer releases it

### Fixed
- Filmstrip viewer: a sideways or diagonal swipe no longer jumps to the
  previous or next post; horizontal swipes stay inside a gallery
- Post page: tapping the save button a second time removes the post from
  saved

# 0.6.4 - 2026/10/14

### Fixed
- Filmstrip viewer no longer crashes while a page is updating
- A quick second swipe to the next post no longer brings the previous
  post back

# 0.6.3 - 2026/10/12

### Added
- Post page opened from a feed: the Filmstrip viewer opened on its media now
  swipes up or down to the feed's next or previous media post
- After swiping to another post there, the comments button opens that post's
  page, and Back returns to the feed at the post last viewed

# 0.6.2 - 2026/10/12

### Fixed
- Filmstrip viewer: tapping "Open post" in the details sheet could close the app

# 0.6.1 - 2026/10/08

### Changed
- Search from a community page: the bottom Search tab opens limited to that
  community, shown as a chip in the field; remove the chip to search all of
  Reddit. Results use the same screen as the site-wide search
- Search inside a community lists the newest matches first
- The Search entry in a community's three-dot menu is removed

### Fixed
- Search inside a community returned nothing

# 0.6.0 - 2026/10/08

### Added
- Search is a bottom-bar tab with an always-visible field, recent searches,
  your communities as you type, and a hint for queries that are too short
- Manage pages for communities and multireddits, opened from the drawer:
  hide or show with one tap, add to a multireddit, unsubscribe, edit, delete
- Update notice as a banner on the home screen instead of a dialog at launch
- Settings: default post layout and "Start videos muted"
- Profile: history grouped by day, saved count, profile switcher as a list

### Changed
- One media viewer everywhere: the post page, saved posts, history and links
  in comments open the same full-screen viewer as the feed
- Video in the viewer: a tap hides all controls, another tap brings them back
  with a play/pause button in the centre
- Bottom bar is Feed, Popular, Search, Multis and stays on community,
  multireddit, user and search screens
- Hidden communities and multireddits no longer appear in the drawer
- Search results for communities and users use the same rows as the drawer
- Settings regrouped and relabelled; "Blur" switches replace "Show preview"
- Shorter About page

### Fixed
- About in the drawer did nothing
- Multireddit feed jumped to the top when returning to the app
- No "loading more" row or retry on user and search lists
- A comment loading error turned into "no comments" after leaving the app
- Search results could open the wrong link for some posts

# 0.5.1 - 2026/10/07

### Added
- Filmstrip viewer: swipe up or down on the picture or video to move to the
  next or previous post; the media follows the finger and slides a full page
- Card layout: tapping a post's image, gallery or video opens the Filmstrip
  viewer at that post and continues through the feed's other media posts

### Changed
- Closing the viewer scrolls the list to the post last viewed, in any layout
- The viewer keeps loading further pages when a page contains no media

# 0.5.0 - 2026/10/07

### Added
- Filmstrip: a fourth layout showing only posts with images, videos or
  galleries as a three-column grid, on Home, subreddits, multireddits, user
  pages and search results
- Filmstrip viewer: tap a tile for full screen, swipe left/right through a
  gallery's images and on to the next post, videos autoplay and loop with a
  seek bar, swipe up on the title for post details and the comments button,
  tap the subreddit or user name to open that page
- Navigation drawer is now a community switcher: filter field, multireddits
  and every subscribed community one tap away
- Post rows show a community avatar, post age, score, comment count and a
  text excerpt; text posts no longer show a placeholder image
- Home feed shows a "log in" prompt with a button when Reddit asks for a login

### Changed
- Save is a bookmark instead of a heart; score and comment icons are no longer
  coloured like buttons
- Neutral hairline between posts instead of the blue divider

### Fixed
- Doubled `r/r/` prefix in compact rows
- Bottom bar showing Feed while a multireddit or Popular was displayed
- Posts and the app bar drawing under the status bar while scrolling Home
- Layout toggle icon and layout resetting after leaving and returning to Home
- Multireddit and large home feeds repeating the first page instead of ending
- Crash when opening a removed post or when a page failed to parse
- Comment ages off by the device's UTC offset
- Unreadable grey metadata text in dark theme
- Subscription names misaligned; subscribing with a blank name

# 0.4.1 - 2026/08/22

### Added
- Post screen: the app-bar menu now opens the full post sheet (Refresh, go to
  user, go to subreddit, open externally, share) instead of only Refresh
- README setup guide: throwaway account, in-app login, account preferences for
  NSFW visibility/search and for less email & tracking

# 0.4.0 - 2026/08/22

### Added
- Reddit account login (Settings → Reddit account): WebView login, only the
  `reddit_session` cookie is stored and sent with scraping requests. Needed since
  Reddit put old.reddit behind a login wall.

### Fixed
- Feeds fail fast with a clear error when Reddit redirects to its login wall

# 0.3.0 - 2026/07/23

### Added
- Complete visual redesign: cobalt theme, Inter typography, flat UI
- Navigation drawer (Profile, Settings, About, profile switcher)
- Bottom bar now switches feeds directly: Feed, Popular, Multis, Subs
- Search, layout and sort actions in the top app bar
- Reddit share links (`reddit.com/r/*/s/*`) now open the linked post

### Fixed
- Lists no longer lose scroll position after opening a post

---
*Older entries below are from upstream Stealth.*

# 2.3.1 - 2025/06/01

### Fixed
- Redgifs videos

# 2.3.0 - 2023/08/15

This version is only compatible with Android 6.0 onwards.

### Added
- Monochrome icon

### Changed
- Improve NSFW consent when scraping
- Minimum Android version (now Android 6.0)

### Fixed
- App not starting on Android 14
- Email intent on About page

# 2.2.2 - 2023/07/30

### Fixed
- Missing audio in Reddit videos

# 2.2.1 - 2023/06/05

### Fixed
- Missing ratio in post details

# 2.2.0 - 2023/06/04

### Added
- Web Scraping source (based on old.reddit.com)
- Disclaimer for Reddit's API policy change

# 2.1.1 - 2023/03/18

### Added
- More Teddit API endpoints

### Fixed
- Redgifs videos

# 2.1.0 - 2022/12/28

### Added
- Privacy Enhancer: redirect services to privacy-friendly frontends
- More Teddit instances

### Changed
- Automatically upgrade media links to HTTPS

### Fixed
- Various bugs

# 2.0.3 - 2022/12/13

### Fixed
- Fix unselectable backup files when using the import feature

# 2.0.2 - 2022/12/10

### Fixed
- Crashes with blank profile names

# 2.0.1 - 2022/11/28

### Changed
- Better sorting when having more than 100 subscriptions

### Fixed
- Endless loading in case of errors
- Padding on home screen

# 2.0.0 - 2022/11/26

This includes changes from previous alpha versions.

### Added
- Teddit API: choose between Reddit official API and Teddit API to fetch data (experimental)
- Amoled theme
- Import/Export feature: back up and restore data from Stealth or Reddit
- Profile Switcher on home screen
- Pull to refresh
- Support for more than 100 subscriptions

### Changed
- Improved performances
- Various UI improvements

### Removed
- In-app browser: replace with CustomTab

### Fixed
- Some crashes and UI bugs

# 2.0.0-alpha04 - 2022/09/10

### Added
- Support for body text in all posts
- Log crashes to a file on external storage

### Changed
- Moved bottom navigation bar to the side (with left-handed support)

### Fixed
- Redgifs videos (temporary fix)
- Crashes when domain or url is null in a post

# 2.0.0-alpha03 - 2022/04/17

### Fixed
- Crashes when restoring backups

# 2.0.0-alpha02 - 2022/04/17

### Added
- Import/Export feature: back up and restore data from Stealth or Reddit

### Fixed
- Discrepancies in comments when leaving and coming back to post detail
- Bottom navigation not hiding on scroll in Post List
- Crashes when clicking on poll links (thanks to @mwiggins)

# 2.0.0-alpha01 - 2021/12/13

### Added
- Teddit API: choose between Reddit official API and Teddit API to fetch data (experimental)
- Amoled theme
- Incognito mode by default for keyboard

### Changed
- Improved performances
- Various UI updates

### Removed
- In-app browser: replace with CustomTab
- Max limit for search queries

### Fixed
- Unordered images in galleries
- Comments not saved on configuration change
- Banner not collapsing when navigating to/from Subreddits

# 1.1.3 - 2021/10/25

### Fixed
- Crashes on Android 12+

# 1.1.2 - 2021/08/28

### Added
- Support for redd.it links

### Fixed
- Redgifs videos
- Reddit permalinks opened as external links

# 1.1.1 - 2021/08/19

### Added
- Support for physical keyboards

### Fixed
- NSFW content not showing in search results
- Reddit galleries not loading in saved posts
- Crashes with some user and Subreddit links

# 1.1.0 - 2021/07/17

### Added
- Built-in browser
- Media downloader: save images and videos from posts
- Ability to rename profiles

### Changed
- Improve navigation

### Fixed
- Crashes on some Subreddits
- Wiki links opened as Subreddit links

# 1.0.1 - 2021/05/09

### Fixed
- Fix external links on Android 11+

# 1.0.0 - 2021/05/09

### Added
- Profiles: create different profiles to have distinct subscriptions, history and saved items
- Support for crossposts
- Ability to save posts and comments
- Suggested sort
- Mute button in Media Viewer
- Clickable links in tables
- German translation (thanks to @uDEV2019)
- Spanish translation (thanks to @another-sapiens)

### Changed
- Open drawer more easily on a Subreddit page

# 0.1.1 - 2021/04/06

### Fixed
- Fix Reddit videos not playing when audio is not found
- Fix crash when opening Subreddit from user page
- Fix share feature
- Fix wrong search query being displayed in search page
- Fix for some Gfycat videos not playing

# 0.1.0 - 2021/03/27

### Added
- Subscriptions
- Search
- Sort
- History
- NSFW filter
- Flairs
- Awards
- Light/Dark theme
