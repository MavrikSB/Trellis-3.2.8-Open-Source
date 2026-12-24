# Much lighter on your battery

If Vine lost its connection to the server, it could keep retrying nonstop in the background and drain your battery. That's fixed.

## Battery and performance

- A failed server request now stops instead of repeating forever.
- Liking, following, unfollowing, deleting a post or changing a setting no longer leaves the app working nonstop in the background afterwards.
- Leaving a private message chat now fully closes its connection. Before, it could reconnect in the background.
- Loop counts are now sent only while the app is running, without a repeating system alarm.
- If background sync can't run yet, its retries no longer wake your phone from sleep.
- Fixed a memory leak that grew with every server request.

Notifications still arrive in the background as before.

## New

- Vine now sends a notification when a new build is released. Tap it to open the Updates screen.
- The changelog in the app is easier to read, with proper headings and bullet points.

## Fixes

- Your messages inbox now loads your chats, so VMs should no longer open blank.
- If a chat fails to load, the app tries again when you come back to it.
- Tapping a chat in the inbox no longer risks opening the wrong one or crashing.
- Profiles opened from notifications no longer get stuck loading. If the account was deleted, the app now tells you.
- The follow button now stays checked when someone you follow follows you back.
- Fixed a possible freeze when loading content that mentions other users.
- Fixed a possible crash when leaving a chat while it was still connecting.
