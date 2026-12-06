package app.hushmessenger.extension;

import android.R;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
public final class SettingsActivity extends Activity {
    static final String DRAWER_ALIAS = "app.hushmessenger.extension.SettingsLauncher";
    static final String HIDE_QUICK_SETUPS = "hide_quick_setups";
    static final String OPEN_EXTRA = "app.hushmessenger.open";
    static final String OPEN_SECTIONS = "open";
    static final int PICK_AUTO_REPLY_PICTURE = 7104;
    static final int PICK_FONT = 7103;
    static final int PICK_HOME_HEADER = 7106;
    static final int PICK_RECORDING_FOLDER = 7108;
    static final int PICK_TAB_ICON = 7107;
    static final int READ_CHOICES = 7102;
    static final int READ_THEME = 7110;
    static final int SAVE_CHOICES = 7101;
    static final int SAVE_MESSAGE_LOG = 7105;
    static final int SAVE_THEME = 7109;
    static final String SECTIONS_STORE = "hushmessenger_sections";
    static final String SUPPORT_PAGE = "https://ko-fi.com/X8K126YVER";
    static final int UNDO_MILLIS = 10000;
    static Toast toast;
    private TextView accessHelp;
    private String accessHelpId;
    private boolean accessHelpMenuRow;
    private String activeCategory;
    private LinearLayout appContent;
    private LinearLayout appPage;
    private ScrollView appScroll;
    private Button batteryUse;
    private boolean binding;
    private LinearLayout brand;
    private LinearLayout categoryGridRow;
    private LinearLayout categoryList;
    private int categoryScroll;
    private int categoryTiles;
    private Button clearFilters;
    private Button clearQuery;
    private LinearLayout controlsContent;
    private LinearLayout controlsPage;
    private ScrollView controlsScroll;
    private NewRowDots dots;
    private Button drawerSearchLink;
    private TextView emptyHelp;
    private LinearLayout emptyState;
    private TextView emptyTitle;
    private TextView enabledCount;
    private TextView gmsCoreNotice;
    private LinearLayout header;
    private LinearLayout hiddenChats;
    private SettingsDialog licenses;
    private boolean lightTheme;
    private TextView quickHomeStatus;
    private LinearLayout quickPanel;
    private LinearLayout quickSection;
    private LinearLayout quietCallers;
    private LinearLayout recordCallers;
    private boolean recreatingTheme;
    private Button resetSearchLink;
    private LinearLayout restartRow;
    private TextView restartWaiting;
    private Button safeModeAction;
    private EditText search;
    private LinearLayout searchRow;
    private TextView searchStatus;
    private boolean searching;
    private LinearLayout setupCard;
    private TextView setupNote;
    boolean started;
    private View studioIndicator;
    boolean studioSizing;
    private boolean styleBuilt;
    private LinearLayout styleContent;
    private LinearLayout stylePage;
    private ScrollView styleScroll;
    SettingsText text;
    SettingsUi ui;
    private Runnable undoAction;
    private Button undoButton;
    private Runnable undoExpiry;
    private boolean undoLaidOut;
    static final Set<String> WAYS_IN = SettingsActivity$$ExternalSyntheticBackport0.m(new Object[]{"hide_menu_row", "hide_icon_shortcuts", "hide_logo_press"});
    static final Set<String> EXPERIMENTAL = SettingsActivity$$ExternalSyntheticBackport0.m(new String[]{"pinned_chats", "hidden_chats", "nearby_scans", "phone_id_sync", "mark_read_button", "story_hold", "chat_preview", "chat_preview_size", "chat_menu_items", "quiet_calls", "quiet_mode", "save_voice", "gallery_to_chat", "paste_photo", "instant_gallery", "call_recording", "inbox_search_bar", "inbox_typing", "media_caption", "landscape", "restricted_notify", "tab_bar_scroll_away", "floating_tab_bar", "tab_swipe", "story_seen_button", "special_contacts", "menu_blur", "call_captions", "tab_icons", "link_player", "profile_menu_items", "chat_bar_plus", "recovery_code_row", "longer_notes", "refresh_rate", "thin_story_rings", "search_suggested", "search_reels", "ai_chat_block", "story_create_tile", "pinned_bar", "open_chat_sound", "tab_instants_show"});
    static final String[][] CONTROLS = {new String[]{"people", "Hide People You May Know", "Hides suggested people in chats, search and stories, and on the People and Notifications tabs. Good if you only want people you know.", "inbox"}, new String[]{"friend_requests", "Hide friend request cards", "Hides friend request cards in your chat list. It doesn't accept or decline anyone.", "inbox"}, new String[]{"community_inbox", "Hide joined community chats", "Hides joined community chats from your main chat list. Search and community folders still show them. The list updates the next time it refreshes.", "inbox"}, new String[]{"growth", "Hide growth prompts", "Hides prompts to add more people, tip sheets in notes like Make my notes public, and the Share your own story card.", "inbox"}, new String[]{"inbox_promotions", "Hide inbox promotions", "Hides promotion banners in your chat list.", "inbox"}, new String[]{"stories", "Hide stories and notes", "Hides the row of stories and notes above your chats, and the story rings around profile pictures.", "inbox"}, new String[]{"story_create_tile", "Hide Create story", "Takes the Create story tile off the start of the row of stories and notes above your chats. Your own story and note sit on that tile, so they go with it.", "inbox"}, new String[]{"instants_button", "Hide the Instants button", "Hides the + button that slides in at the right edge of your chat list and the one under your chat heads. Both open Instants.", "inbox"}, new String[]{"subtabs", "Hide inbox tabs", "Hides the All, Unread and Groups tabs above your chats.", "inbox"}, new String[]{"inbox_typing", "Typing in your chat list", "Writes typing over a chat's last message in your list while the other person types, instead of only showing it once you're in the chat. Messenger carries this already and Meta's server keeps it off. Restart Messenger to see it start.", "inbox"}, new String[]{"inbox_search_bar", "Keep the search bar", "Brings back the search bar at the top of your chat list when Messenger has swapped it for a search icon. Restart Messenger to see the change. Nothing changes if you never got the icon.", "inbox"}, new String[]{"search_suggested", "Hide Suggested in search", "Hides the suggested people at the top of search before you type anything. People still come up when you search for them.", "inbox"}, new String[]{"search_reels", "Hide recent reels in search", "Hides the reels you watched lately from search before you type anything.", "inbox"}, new String[]{"longer_notes", "Write longer notes", "Lets the note box take up to 500 characters instead of 60. Facebook decides whether a long note goes through.", "inbox"}, new String[]{"chat_preview", "Preview chats on long press", "Press and hold a chat to peek at it in Messenger's own preview, with the chat's menu under it, without opening the chat.", "chat_menu"}, new String[]{"chat_preview_size", "Bigger chat preview", "Gives the chat more room in the preview you get when you press and hold a chat, and lets you scroll back through it there. The menu under it keeps a set height and scrolls when it has more items.", "chat_menu"}, new String[]{"mark_read_action", "Hide Mark as read", "Hides Mark as read in the menu you get when you press and hold a chat in your chat list, so you can't mark a chat read by accident. Mark as unread stays.", "chat_menu"}, new String[]{"pinned_chats", "Pin more chats", "Lets you pin chats past Messenger's limit and puts Pin back on chats that don't offer it. Pins past the limit stay on this phone, so they won't show on your other devices.", "chat_menu"}, new String[]{"hidden_chats", "Hide chosen chats", "Adds Hide from chat list to the menu you get when you press and hold a chat. A hidden chat stays off your chat list when new messages come in, and search still finds it. Hiding stays on this phone, and you can unhide chats in HushMessenger settings. It doesn't stop notifications, so mute the chat in Messenger for that.", "chat_menu"}, new String[]{"special_contacts", "Special contacts", "Adds Track this person to the menu you get when you press and hold a chat with one person. HushMessenger then keeps a history of when they come online, go offline, type to you and change their name, from what Messenger already shows you. The history stays on this phone, and you can read it in HushMessenger settings.", "chat_menu"}, new String[]{"chat_menu_items", "Hide chat menu items", "Hides the items you pick from the menu you get when you press and hold a chat in your chat list. Press and hold any chat once, and that menu's items show up under this switch for you to pick.", "chat_menu"}, new String[]{"profile_menu_items", "Hide profile menu items", "Hides the items you pick from the menu you get when you tap someone's picture beside their message in a chat. Tap one picture once, and that menu's items show up under this switch for you to pick.", "chat_menu"}, new String[]{"facebook", "Hide Facebook shortcuts", "Hides Facebook buttons, profile and sharing shortcuts, and the Also from Meta and Subscriptions sections in the Menu tab. Handy if you only use Messenger.", "navigation"}, new String[]{"meta_ai", "Hide Meta AI", "Hides the Meta AI floating button, toolbar button, tab and menu entries, AI in search and in @ suggestions, and the offer to summarize a chat's unread messages. Restart Messenger to see the tab go.", "navigation"}, new String[]{"ai_chat_block", "Block Meta AI chats", "Stops chats with Meta AI and other AI bots from opening, from search, a link or your chat list. A group with an AI in it still opens.", "navigation"}, new String[]{"moments", "Hide Chat Moments", "Hides Chat Moments in the menu.", "navigation"}, new String[]{"reels_badge", "Hide Reels badge", "Hides the Reels notification badge.", "navigation"}, new String[]{"chat_animation", "Slide chats in and out", "Slides a chat in from the side when you open it and out when you go back. Chat heads and bubbles aren't affected.", "navigation"}, new String[]{"story_hold", "Hold stories at the end", "Keeps a story on screen when it ends instead of moving on to the next one, so you go on with a tap or a swipe. Photos and videos both wait, and the last story stays open until you close it.", "navigation"}, new String[]{"tab_people", "Hide People tab", "Hides the People tab in the bar at the bottom. Restart Messenger to see the tab go.", "tab_bar"}, new String[]{"tab_people_show", "Show People tab", "Puts the People tab back in the bar at the bottom, right after Chats, on accounts where Messenger took it away. Hide People tab wins if both are on. Restart Messenger to see the tab.", "tab_bar"}, new String[]{"tab_settings_show", "Show settings tab", "Puts Messenger's own settings tab at the end of the bar at the bottom, with your picture on it, so your account settings are one tap away. Restart Messenger to see the tab.", "tab_bar"}, new String[]{"tab_instants_show", "Show Instants tab", "Puts Instants in the middle of the bar at the bottom, where Messenger has it on some accounts. Turn on Hide the Instants button too to take the + out of Chats. Restart Messenger to see the tab.", "tab_bar"}, new String[]{"tab_badges", "Hide tab badges", "Hides the red dots and counts on the tabs at the bottom and on the Facebook button at the top. Turn on Keep for any you still want. Restart Messenger to see the change.", "tab_bar"}, new String[]{"hide_tab_labels", "Hide tab labels", "Takes the words off the tabs at the bottom and leaves the icons on their own. Screen readers still name every tab. Restart Messenger to see the change.", "tab_bar"}, new String[]{"tab_icons", "Your own tab icons", "Swaps the icons in the bar at the bottom for plain outlined ones, and lets you put your own picture on any tab. Restart Messenger to see the change.", "tab_bar"}, new String[]{"tab_notifications", "Hide Notifications tab", "Hides the Notifications tab in the bar at the bottom. Restart Messenger to see the tab go.", "tab_bar"}, new String[]{"tab_stories", "Hide Stories tab", "Hides the Stories tab in the bar at the bottom. Restart Messenger to see the tab go.", "tab_bar"}, new String[]{"tab_bar_scroll_away", "Hide the tab bar while scrolling", "Slides the tab bar at the bottom out of the way as you scroll down your chats and brings it back when you scroll up. Restart Messenger to see the change.", "tab_bar"}, new String[]{"floating_tab_bar", "Floating tab bar", "Switches the tab bar at the bottom to the floating style Messenger is trying out, which sits over your chats instead of below them. Messenger may keep its usual bar on some screens. Restart Messenger to see the change.", "tab_bar"}, new String[]{"tab_swipe", "Swipe between tabs", "Swipe sideways on your chats to move to the next tab in the bar at the bottom, instead of reaching down for its button. Hidden tabs are skipped, and a list that scrolls sideways keeps the swipe. Restart Messenger after you turn it on.", "tab_bar"}, new String[]{"ai_stickers", "Hide AI sticker tools", "Hides the Generate and Generate AI sticker buttons, the AI sticker tab and AI sticker suggestions. Custom and music stickers in the Generate menu go with it.", "stickers"}, new String[]{"avatar_stickers", "Hide avatar stickers", "Hides the avatar tab in the sticker keyboard.", "stickers"}, new String[]{"emoji_drawer", "Restore old emoji drawer", "Brings back the earlier emoji keyboard layout by turning off Meta's redesign. Restart Messenger to see the change. Nothing changes if you never got the redesign.", "stickers"}, new String[]{"emoji_search", "Keep emoji search on emoji", "Typing while the emoji keyboard is open no longer jumps to sticker search. The keyboard stays on emoji.", "stickers"}, new String[]{"chat_promotions", "Hide chat promotions", "Hides promotion banners inside conversations.", "conversations"}, new String[]{"ad_context_banner", "Hide ad banners in business chats", "In a chat you started from a business's ad, hides the banner that shows that ad.", "conversations"}, new String[]{"suggested_replies", "Hide business reply suggestions", "Hides suggested replies in conversations with businesses.", "conversations"}, new String[]{"business_suggestions", "Hide business typing suggestions", "Hides business suggestions that pop up as you type.", "conversations"}, new String[]{"event_prompts", "Hide event prompts", "Hides event promotion prompts inside chats.", "conversations"}, new String[]{"typing", "Hide typing indicator", "Stops Messenger from showing others when you're typing, even in end-to-end encrypted chats.", "conversations"}, new String[]{"disappearing_swipe", "Ignore the swipe up for disappearing messages", "Swiping up at the bottom of a chat no longer turns on disappearing messages. Scrolling works as usual, and you can still set them in the chat's settings.", "conversations"}, new String[]{"message_actions", "Customize message actions", "Choose the order of the actions you get when you press and hold a message, and hide the ones you don't use, separately for messages you sent and messages you got. The first ones show in the row under the message and the rest under More. Press and hold a message once and its actions show up below.", "conversations"}, new String[]{"auto_reply", "Auto reply", "Answers a message with a reply you write below when it has words you pick, or any message if you leave the words empty. Replies go out through Messenger's own notification reply, encrypted chats too, at most once every five minutes per chat. One-to-one chats only unless you allow groups. A chat with disappearing messages on gets no notification reply from Messenger, so it isn't answered.", "conversations"}, new String[]{"text_style", "Bold and italic text", "Select words you typed and pick Bold or Italic in the menu that pops up (it can be behind the three dots). Pick it again to undo. Bold changes the letters A to Z (accents are fine) and digits. Italic changes only the letters, and other alphabets stay as they are. They're special Unicode letters, so they show on any phone, but screen readers may read them oddly.", "conversations"}, new String[]{"local_chat_search", "Search saved messages", "Adds a button to a chat's search results that searches the messages saved on this phone. It helps with old chats Messenger's own search finds nothing in. It works in chats that aren't end-to-end encrypted, and it can only find what the phone has loaded, so scroll up in the chat first.", "conversations"}, new String[]{"chat_jump", "Jump to the first message or a date", "Long press a chat's name at the top of the chat to jump to its first message or to a day you pick. An arrow at the bottom left of a chat goes to its first message, and a long press on the arrow asks for a day. Tapping one of the dates between the messages opens the same day picker on that day. Messenger loads a chat a page at a time, so it scrolls back with a count on screen until it gets there, and Cancel stops it. It can only go as far back as Messenger can load.", "conversations"}, new String[]{"pinned_bar", "Show pinned messages", "Shows a chat's pinned messages in a bar under its name. Messenger has that bar already, but only turns it on in some chats.", "conversations"}, new String[]{"landscape", "Allow landscape", "Lets Messenger turn sideways with your phone, for a wider keyboard and bigger photos and videos. It follows your phone's auto-rotate setting. Calls, the camera, payments and a few other screens stay upright. Restart Messenger after you change it.", "conversations"}, new String[]{"chat_bar_plus", "Chat bar buttons in the + menu", "Only + stays next to the message box. The camera, gallery and mic buttons become rows in the menu + opens, and they work the same from there. Needs Android 10 or newer.", "conversations"}, new String[]{"quiet_mode", "Quiet mode", "A break from Messenger. Pick 15 minutes, an hour, two hours, eight hours or until you end it yourself, and nothing from Messenger makes a sound or vibrates for that long. Messages and calls still arrive and wait in the notification shade, so nothing goes missing while you're away from it. Every night, under it, does the same between two times you pick. Anyone on your Special contacts list still comes through, whether they message you or call.", "notifications"}, new String[]{"restricted_notify", "Notify for restricted chats", "Chats with people you've restricted notify you like your other chats, unless they're end-to-end encrypted. A chat you've muted stays quiet. Restricted people still can't see when you're active or when you've read their messages.", "notifications"}, new String[]{"open_chat_sound", "Sound in the open chat", "Plays Messenger's in-app message sound when a message comes into the chat you have open. Messenger already does that for likes and stickers. A silent phone or Messenger's own In-app sounds switch still keeps it quiet.", "notifications"}, new String[]{"car_messages", "Android Auto messages", "Lets Android Auto read your messages out loud and send the replies you speak, on its own messaging screen. Android Auto only shows apps from the Play Store. Unknown sources in its developer settings opens that up on a desktop head unit, and a real car can still leave Messenger out. Playing a message aloud marks the chat read and shows Seen, even with Hide read receipts on.", "notifications"}, new String[]{"quiet_calls", "Quiet incoming calls", "Calls still come in, but Messenger doesn't ring, vibrate or pop the call up over your screen. The call waits in the notification shade with Answer and Decline. A call you miss still shows in the chat. Only chosen chats keeps this to the chats you pick, and every other call rings. If the Facebook app is on your phone, it can still ring for the same call.", "calls"}, new String[]{"call_recording", "Record calls", "Adds a Record button over Messenger during a call. The call goes into one sound file in Recordings/Messenger Calls on your phone (Music/Messenger Calls on Android 10 and 11). While it's on, calls use Android's regular audio path instead of Messenger's own, and Messenger needs a restart after you change it. Messenger doesn't tell the other people, and recording laws differ from place to place, so get everyone's OK first.", "calls"}, new String[]{"call_captions", "Live captions on calls", "Shows what the other people say during a call as captions over Messenger. Your phone makes them itself, and it can translate them into your language and read them aloud. It needs Android 13 or newer with speech recognition on the phone. While it's on, calls use Android's regular audio path instead of Messenger's own, and Messenger needs a restart after you change it.", "calls"}, new String[]{"hide_call_buttons", "Hide call buttons", "Takes the audio and video call buttons out of a chat's top bar, business chats and the New message screen, so you can't tap one by accident. Calls still ring, and you can still join one that's going.", "calls"}, new String[]{"call_confirm", "Ask before a call", "Tapping an audio or video call button asks first, so a stray tap doesn't ring anyone. That covers a chat's top bar, the menu on someone's picture, business chats and the New message screen. Call starts it, Cancel doesn't. Calls coming in aren't affected.", "calls"}, new String[]{"original_photo", "Send photos at original quality", "With HD on, sends JPEG photos at their full size, not a smaller copy. Location is still removed. Photos over 20 MB are still made smaller.", "photos_videos"}, new String[]{"original_video", "Send videos without re-encoding", "Sends a video as the original file when Messenger allows it, instead of a recompressed copy. Videos over 25 MB and edited videos are still compressed.", "photos_videos"}, new String[]{"xhe_audio", "Fix videos that won't send", "Some videos fail with \"Unable to send\", even in stock Messenger, because of a newer sound format (xHE-AAC) or a tag Samsung's screen recorder adds. This fixes the sound or drops the tag before the video goes out, whether you share it into Messenger or pick it in a chat. The picture isn't touched.", "photos_videos"}, new String[]{"media_caption", "Put your words above the photo", "Type something, attach a photo or video, and your words go out first, as their own message above it, instead of underneath it. Mentions come along. With nothing typed, the photo goes out on its own, the way it always did.", "photos_videos"}, new String[]{"recent_media", "Hide the recent photo card", "Opening a chat right after you take a screenshot, photo or video no longer shows a card above the message box offering to send it. You can still pick it from the gallery.", "photos_videos"}, new String[]{"save_voice", "Save voice messages you play", "Each voice message you play is also saved to Recordings/Messenger on your phone (Music/Messenger on Android 10 and 11), where a file manager or another player can open it. Playing it again doesn't save another copy.", "photos_videos"}, new String[]{"save_voice_menu", "Save button for voice messages", "Hold a voice message and tap More: Save voice message is the top row there, for saving just that one. It goes in the same folder as Save voice messages you play, and that switch can stay off.", "photos_videos"}, new String[]{"share_story", "Hide Your story when sharing", "When you share a photo, video or link into Messenger from another app, your phone's share menu no longer offers Messenger's Your story, so it goes straight to Chats. The Send to list drops Your story too, so a tap on Add can't post it by mistake. Your chats and groups are still there.", "photos_videos"}, new String[]{"system_camera", "Use the phone's camera app", "The camera button in a chat opens your phone's camera app. The photo opens in Messenger's editor, ready to send. Turn on Ask photo or video to record videos too.", "photos_videos"}, new String[]{"external_gallery", "Open your gallery app", "The gallery button in a chat opens your phone's own gallery app. One photo or video opens in Messenger's editor for that chat, ready to send. Pick several and Messenger's Send to sheet opens with all of them and that chat at the top.", "photos_videos"}, new String[]{"gallery_to_chat", "Put gallery picks in the chat", "With Open your gallery app on, what you pick goes into the chat's message box like Messenger's own gallery, instead of the editor or the Send to sheet. Nothing sends until you tap Send. A chat that was already open needs opening again.", "photos_videos"}, new String[]{"paste_photo", "Paste a photo into the chat", "A photo you paste into a chat goes into the chat's message box like a pick from your gallery, instead of going out on its own. Nothing sends until you tap Send, so you can add a caption or change your mind. Pasted text and the keyboard's GIFs work as they did. A chat that was already open needs opening again.", "photos_videos"}, new String[]{"instant_gallery", "Send Instants from your gallery", "Tapping the shutter in Instants opens your phone's gallery app instead of taking a photo. The photo you pick goes out as the Instant, cut to the camera's shape. Back out of the gallery and nothing is sent.", "photos_videos"}, new String[]{"view_once_anywhere", "Offer View once in every chat", "Messenger's gallery shows the View once toggle in some chats only, so a group never gets it. This offers it everywhere the gallery opens. Whether the other side's Messenger treats it as View once is still up to Meta.", "photos_videos"}, new String[]{"external_browser", "Open web links externally", "Opens web links (http and https) in your default browser. Other link types work as before.", "links_bubbles"}, new String[]{"link_player", "Play video links in the chat", "A shared YouTube, TikTok, Instagram or Facebook video plays in a window over the chat instead of sending you to the app or the browser. The video comes from the site's own player, and the window keeps no cookies. Shortened links (youtu.be aside), Facebook stories and anything that isn't a video page open the way they always did.", "links_bubbles"}, new String[]{"bubbles", "Allow chat bubbles", "Choose Stock, Chat heads or Android bubbles below. Android bubbles need Android 11 or newer, a supported account and notification permission. Restart Messenger after changing.", "links_bubbles"}, new String[]{"analytics_uploads", "Stop analytics uploads", "Stops Messenger's background services from uploading usage statistics. It still records them on your phone, and they can upload after you turn this off.", "tracking"}, new String[]{"attribution_uploads", "Stop ad attribution uploads", "Stops the job that reads your phone's advertising ID and sends it to Meta with your ad tracking setting. The ID itself doesn't change.", "tracking"}, new String[]{"ad_events", "Stop inbox and ad link logging", "Stops two reports Messenger logs. One says which part of your chat list was on screen, which Messenger files under inbox ads. The other says which ad brought you in when a link from an ad opens a chat.", "tracking"}, new String[]{"dwell_tracking", "Stop attention time logging", "Stops the report Messenger files when you leave a screen, which says how long you looked at each thing on it, in what order, and how often you came back.", "tracking"}, new String[]{"mqtt_telemetry", "Stop live connection logging", "Drops the health reports and push logging Messenger sends over its live connection (MQTT). Messenger sends most of its traffic another way, so there's often little for it to drop. Messages, calls and active status keep working.", "tracking"}, new String[]{"nearby_scans", "Stop nearby scans", "Stops Messenger from reading the list of Wi-Fi networks around you, and hides the name and hardware address of the one you're connected to, the way Android does when Messenger can't see your location. Also stops the timer it can run while it's open to check your location and scan for Wi-Fi networks and Bluetooth devices.", "tracking"}, new String[]{"phone_id_sync", "Stop app list and device ID sharing", "Stops Messenger from going through the apps on your phone to find other Meta apps, and from asking them for the device ID Meta uses to link the apps on one phone. Messenger keeps the ID it already has.", "tracking"}, new String[]{"message_log", "Keep a message log", "Saves each message when its notification arrives, so you can read it after it's unsent, and marks the ones that were. Works in encrypted chats. Stays on your phone. In a chat with disappearing messages on, Messenger leaves the words out of its notification, so those messages aren't logged.", "privacy"}, new String[]{"allow_screenshot", "Allow screenshots", "Lets you screenshot protected chat media, such as view-once photos and Quicksnap, and stops screenshot notices. A switch under it puts a Save button on the view-once viewer. It doesn't add replay.", "privacy"}, new String[]{"secure_chat", "Block screenshots in chats", "Stops a screenshot or a screen recording of a chat you have open on this phone, and leaves the chat out of the app switcher's preview. Android refuses the screenshot itself, so it covers every chat and not only the disappearing ones. A chat that was already open needs opening again. The person you're chatting with still has their own phone to screenshot on.", "privacy"}, new String[]{"appear_offline", "Appear offline", "Stops Messenger from telling people you're active, while you keep seeing who else is. Messenger's own Active status setting stays on, so the green dots in your chat list and the People tab work as they always did, and only what Messenger reports about you changes. It takes effect the next time Messenger goes to the background or comes back, so restarting it makes the change land right away.", "privacy"}, new String[]{"hide_read_receipts", "Hide read receipts", "Opening a chat no longer tells people you read their message, and the chat stays unread here. Marking it read yourself, replying or reacting to a message marks it read and shows Seen, like Messenger does. Group chats aren't tested. Messenger's own Read receipts setting under Privacy & safety marks chats read without Seen.", "privacy"}, new String[]{"mark_read_button", "Mark as read button", "Puts Messenger's Mark as read icon in a chat's top bar while Hide read receipts is on. Opening the chat still sends nothing. Tap the icon when you want the sender to see Seen, and the chat turns read here too. When the bar is full it takes the place of the chat details button (tapping the chat's name opens the same page), or of another button that isn't for calls when a chat doesn't have one, so the call buttons stay put.", "privacy"}, new String[]{"read_chats_locally", "Mark chats read on this phone", "Clears the unread look of a chat you've opened while Hide read receipts is on, so the chat list stops showing it bold with a count. Nothing goes to Messenger, so the other person still isn't told you read it. A new message in the chat brings the unread look back.", "privacy"}, new String[]{"keep_unsent", "Keep unsent messages", "Keeps messages on screen after someone unsends them. In encrypted chats it keeps the words you already saw in the chat or a notification, and still has them after Messenger restarts. Group chats aren't tested. Your own unsends may be limited.", "privacy"}, new String[]{"hidden_words", "Hide messages with your words", "Hides messages that have words you choose. Type them below, separated by commas. A message that arrives with one of them shows as [hidden] in the chat instead of its words, and no notification goes up for it. Nothing is sent back and nothing is deleted, so the message is still there for whoever sent it, and the messages you send go out as they always did. The chat list's last line still shows Messenger's own preview of the message.", "privacy"}, new String[]{"anonymous_stories", "View stories anonymously", "Opens other people's stories without adding you to their viewer list. Messenger still marks them as seen on your side.", "privacy"}, new String[]{"save_stories", "Save any story", "Adds Save to the More options menu on other people's stories, so you can keep the photo or video on your phone.", "privacy"}, new String[]{"blocked_list_pictures", "Hide pictures on the Blocked list", "Hides people's profile pictures on the list of people you've blocked, under Privacy and safety. Their names and Unblock stay.", "privacy"}, new String[]{"passkey_login", "Skip passkey sign-in", "Signing in no longer offers a passkey from this phone, so Facebook falls back to approving the login from another device you're signed in on, the way it does for an account with no passkey. A patched Messenger can't pass Facebook's passkey check, and that's what leaves some logins going round the browser check again and again. While it's on, Messenger can't use a passkey for its encrypted backups either, so leave it off unless a login is stuck. Long-press Messenger's home screen icon to reach these settings without signing in.", "privacy"}, new String[]{"recovery_code_row", "Show the 40-character code option", "Adds Messenger's own Generate 40-character code row to Message storage when your account only shows More options. Everything else on that page stays the same.", "privacy"}, new String[]{"material_you", "Material You theme", "Colors Messenger's dark mode with your wallpaper colors on Android 12 and newer, and a fixed blue on Android 11. Turn on dark mode in Messenger first. Light mode keeps its colors unless you turn on Light mode accent.", "theme"}, new String[]{"avatar_shape", "Square profile pictures", "Shows people's profile pictures as squares instead of circles. Turn on Round the corners below for rounded squares. Restart Messenger to see the change.", "theme"}, new String[]{"thin_story_rings", "Thin story rings", "Draws the colored ring around a profile picture with a story at half its usual width, so it takes less room.", "theme"}, new String[]{"home_header", "Your own home header", "Puts words or a picture of your own at the top of the chat list in place of Messenger's wordmark. Type the words or choose the picture below. With neither, the wordmark stays. Restart Messenger to see a change.", "theme"}, new String[]{"custom_font", "Use your own font", "Shows Messenger's text in your phone's font instead of Meta's, or in a .ttf or .otf font file you choose below, which you can also make larger or smaller and move up or down. Emoji don't change. Restart Messenger to see a change.", "theme"}, new String[]{"use_system_emoji", "Use system emoji", "Shows emoji in your phone's own style instead of Messenger's built-in set.", "theme"}, new String[]{"menu_blur", "Blur behind menus", "Blurs the screen behind the menu you get when you press and hold a chat or a message, and behind Messenger's other pop-up menus and sheets, like on an iPhone. It needs Android 12 or newer.", "theme"}, new String[]{"invisible_buttons", "Invisible buttons", "Makes buttons you pick below invisible or partly see-through while they keep their place, their size and what they do, so a tap still lands on them. Works on the chat list, inside chats and in menus, HushMessenger's own buttons included. Every button Messenger has shown you is listed by the name a screen reader says for it, so use Messenger for a bit to fill the list.", "theme"}, new String[]{"ios_bars", "Translucent chat bars", "The chat's top bar and message box go see-through, with the messages scrolling under them and showing through blurred, the way the bars on an iPhone do it. Needs Android 12 or newer.", "theme"}, new String[]{"refresh_rate", "Screen refresh rate", "Asks your screen for the refresh rate you pick below every time a Messenger screen opens, like 60 Hz to save battery or the fastest your screen does for smoother scrolling. Your phone can still overrule it, for example in power saving mode or when its own motion smoothness setting caps the rate.", "theme"}};
    private int restoreStyleScroll = -1;
    private final ArrayList<String> studioHistory = new ArrayList<>();
    private final Set<String> matchedGroups = new HashSet();
    private int restoreControlsScroll = -1;
    private int restoreAppScroll = -1;
    private final List<Switch> switches = new ArrayList();
    private final List<RadioButton> bubbleModes = new ArrayList();
    private final Map<String, TextView> activityLabels = new HashMap();
    private final Map<Switch, CharSequence> switchDescriptions = new HashMap();
    private final UpdateCheck updates = new UpdateCheck(this);
    private final MessageLogSheet messageLog = new MessageLogSheet(this);
    private final AutoReplySheet autoReplies = new AutoReplySheet(this);
    private final ThemeColors themeColors = new ThemeColors(this);
    private final ChoicesBackup backup = new ChoicesBackup(this);
    private final FontFileRow fontFile = new FontFileRow(this);
    private final HomeHeaderRow homeHeader = new HomeHeaderRow(this);
    private final HiddenWordsRow hiddenWords = new HiddenWordsRow(this);
    private final TabIconsRow tabIcons = new TabIconsRow(this);
    private final MessageActionsRow messageActions = new MessageActionsRow(this);
    private final ChatMenuItemsRow chatMenuItems = new ChatMenuItemsRow(this);
    private final ProfileMenuRow profileMenuItems = new ProfileMenuRow(this);
    private final InvisibleButtonsRow invisibleButtons = new InvisibleButtonsRow(this);
    private final MenuRowsRow menuRows = new MenuRowsRow(this);
    private final CallCaptionsRow callCaptions = new CallCaptionsRow(this);
    private final RefreshRateRow refreshRates = new RefreshRateRow(this);
    private final CallRecordingRow callRecording = new CallRecordingRow(this);
    private final SpecialContactsRow specialContacts = new SpecialContactsRow(this);
    private final QuietModeRow quietMode = new QuietModeRow(this);
    private final Runnable filterSearch = new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda4
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.applySearch();
        }
    };
    private final Runnable refreshAfterChanges = new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda5
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.refreshChoices();
        }
    };
    private final SharedPreferences.OnSharedPreferenceChangeListener preferenceListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda6
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            this.f$0.m40lambda$2$apphushmessengerextensionSettingsActivity(sharedPreferences, str);
        }
    };
    private String page = "controls";
    private final List<View> controlRows = new ArrayList();
    private final List<Switch> quietCallerSwitches = new ArrayList();
    private final List<Switch> recordCallerSwitches = new ArrayList();
    private final List<String[]> installedControls = new ArrayList();
    private final List<LinearLayout> groups = new ArrayList();
    private final List<Button> tabs = new ArrayList();
    private final Set<String> openSections = new LinkedHashSet();
    private final Map<String, LinearLayout[]> sections = new LinkedHashMap();
    private final Map<String, LinearLayout> wayControls = new LinkedHashMap();
    private final Map<String, String> wayBuilt = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public void applySearch() {
        if (this.search == null || isFinishing() || isDestroyed()) {
            return;
        }
        filterControls(this.search.getText().toString());
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m40lambda$2$apphushmessengerextensionSettingsActivity(SharedPreferences sharedPreferences, String str) {
        if (str == null || "paused".equals(str) || Settings.SUB_SWITCHES.containsKey(str) || Settings.installed.contains(str)) {
            this.backup.choicesChanged();
        }
        View decorView = getWindow().getDecorView();
        decorView.removeCallbacks(this.refreshAfterChanges);
        decorView.postOnAnimation(this.refreshAfterChanges);
    }

    static void syncDrawerIcon(Context context) {
        applyDrawerIcon(context, Settings.drawerIconHidden());
    }

    static void applyDrawerIcon(Context context, boolean z) {
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context.getPackageName(), DRAWER_ALIAS);
        try {
            if (z != (packageManager.getComponentEnabledSetting(componentName) == 2)) {
                packageManager.setComponentEnabledSetting(componentName, z ? 2 : 0, 1);
            }
        } catch (IllegalArgumentException | SecurityException e) {
            Log.w("HushMessenger", "Can't change the app drawer icon", e);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        HostScreens.start(this);
        Settings.initialize(this);
        syncDrawerIcon(this);
        boolean zStudioLight = studioLight();
        this.lightTheme = zStudioLight;
        setTheme(zStudioLight ? R.style.Theme.Material.Light.NoActionBar : R.style.Theme.Material.NoActionBar);
        super.onCreate(bundle);
        this.text = new SettingsText(this);
        this.ui = new SettingsUi(this, zStudioLight);
        this.dots = NewRowDots.create(this);
        setTitle(this.text.get(Settings.preview ? "preview_title" : "settings", new Object[0]));
        if (HostScreens.hosted(this)) {
            setTaskDescription(new ActivityManager.TaskDescription(getTitle().toString()));
        }
        getWindow().setNavigationBarColor(this.ui.background);
        getWindow().setStatusBarColor(this.ui.background);
        getWindow().getDecorView().setSystemUiVisibility(zStudioLight ? 8208 : 0);
        getWindow().setSoftInputMode(16);
        if (bundle != null) {
            this.page = SettingsReopen.page(bundle.getString("page", "controls"));
            this.restoreStyleScroll = bundle.getInt("style_scroll");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("studio_history");
            if (stringArrayList != null) {
                this.studioHistory.addAll(stringArrayList);
            }
            this.activeCategory = bundle.getString("studio_category");
            this.studioSizing = bundle.getBoolean("studio_sizing");
            this.categoryScroll = bundle.getInt("studio_category_scroll");
            this.restoreControlsScroll = bundle.getInt("controls_scroll");
            this.restoreAppScroll = bundle.getInt("app_scroll");
        } else {
            this.page = SettingsReopen.page(getIntent().getStringExtra("app.hushmessenger.page"));
        }
        for (String str : sectionStore().getString(OPEN_SECTIONS, "").split(",")) {
            if (!str.isEmpty()) {
                this.openSections.add(str);
            }
        }
        String stringExtra = getIntent().getStringExtra(OPEN_EXTRA);
        if (bundle == null && stringExtra != null && !stringExtra.isEmpty() && this.openSections.add(stringExtra)) {
            saveSections();
        }
        RestartWaiting.baseline(Settings.preferences, readAtStart());
        final LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutDirection(this.text.layoutDirection());
        if (this.text.layoutDirection() == 1) {
            linearLayout.setTextDirection(4);
        }
        linearLayout.setBackgroundColor(this.ui.background);
        linearLayout.setFocusableInTouchMode(true);
        linearLayout.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda34
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return SettingsActivity.lambda$3(view, windowInsets);
            }
        });
        FrameLayout frameLayout = new FrameLayout(this);
        StudioGlass.attach(this, frameLayout, linearLayout, this.ui.light);
        setContentView(frameLayout);
        buildHeader(linearLayout);
        LinearLayout linearLayoutColumn = this.ui.column();
        this.controlsPage = linearLayoutColumn;
        linearLayoutColumn.setTag("controls_page");
        this.controlsPage.setAccessibilityPaneTitle(this.text.get("controls", new Object[0]));
        linearLayout.addView(this.controlsPage, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        ScrollView scrollViewScrollPage = scrollPage(this.controlsPage);
        this.controlsScroll = scrollViewScrollPage;
        LinearLayout linearLayoutPageContent = pageContent(scrollViewScrollPage);
        this.controlsContent = linearLayoutPageContent;
        buildControls(linearLayoutPageContent);
        if (stringExtra != null && isFeatureCategory(stringExtra) && bundle == null) {
            this.activeCategory = stringExtra;
            this.page = "controls";
        }
        LinearLayout linearLayoutColumn2 = this.ui.column();
        this.appPage = linearLayoutColumn2;
        linearLayoutColumn2.setTag("app_page");
        this.appPage.setAccessibilityPaneTitle(this.text.get("app", new Object[0]));
        linearLayout.addView(this.appPage, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        ScrollView scrollViewScrollPage2 = scrollPage(this.appPage);
        this.appScroll = scrollViewScrollPage2;
        this.appContent = pageContent(scrollViewScrollPage2);
        LinearLayout linearLayoutColumn3 = this.ui.column();
        this.stylePage = linearLayoutColumn3;
        linearLayoutColumn3.setTag("style_page");
        this.stylePage.setAccessibilityPaneTitle(studioTitle("style"));
        linearLayout.addView(this.stylePage, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        ScrollView scrollViewScrollPage3 = scrollPage(this.stylePage);
        this.styleScroll = scrollViewScrollPage3;
        this.styleContent = pageContent(scrollViewScrollPage3);
        buildApp(this.appContent);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.ui.dp(10);
        this.appContent.addView(this.setupCard, 1, layoutParams);
        ErrorLog.addSection(this, this.appContent);
        placeRestartBar(linearLayout);
        paintNewSections();
        this.search.setText(bundle != null ? bundle.getString("query", "") : "");
        this.search.removeCallbacks(this.filterSearch);
        if (bundle != null) {
            int length = this.search.length();
            this.search.setSelection(Math.max(0, Math.min(length, bundle.getInt("selection_start", length))), Math.max(0, Math.min(length, bundle.getInt("selection_end", length))));
        }
        filterControls(this.search.getText().toString());
        showPage(this.page);
        updateSetup();
        if (bundle != null) {
            final String string = bundle.getString("focused_control");
            if (string != null) {
                linearLayout.post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda35
                    @Override // java.lang.Runnable
                    public final void run() {
                        SettingsActivity.lambda$4(linearLayout, string);
                    }
                });
            }
            final Bundle bundle2 = bundle.getBundle("auto_reply_draft");
            if (bundle2 != null) {
                this.autoReplies.restorePick(bundle2);
            }
            this.messageLog.restoreState(bundle);
            this.backup.restoreState(bundle);
            if (bundle2 != null) {
                linearLayout.post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda36
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m66lambda$5$apphushmessengerextensionSettingsActivity(bundle2);
                    }
                });
            } else if (bundle.getBoolean("message_log_open")) {
                final MessageLogSheet messageLogSheet = this.messageLog;
                messageLogSheet.getClass();
                linearLayout.post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda37
                    @Override // java.lang.Runnable
                    public final void run() {
                        messageLogSheet.showMessageLog();
                    }
                });
            }
        }
        this.messageLog.adopt(getLastNonConfigurationInstance(), linearLayout);
        if (bundle == null && getIntent().getBooleanExtra("hush_open_message_log", false)) {
            final String stringExtra2 = getIntent().getStringExtra("hush_message_log_thread");
            linearLayout.post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda38
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m68lambda$7$apphushmessengerextensionSettingsActivity(stringExtra2);
                }
            });
        }
    }

    static /* synthetic */ WindowInsets lambda$3(View view, WindowInsets windowInsets) {
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        int systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft();
        int systemWindowInsetTop = windowInsets.getSystemWindowInsetTop();
        int systemWindowInsetRight = windowInsets.getSystemWindowInsetRight();
        int systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom();
        if (displayCutout != null) {
            systemWindowInsetLeft = Math.max(systemWindowInsetLeft, displayCutout.getSafeInsetLeft());
            systemWindowInsetTop = Math.max(systemWindowInsetTop, displayCutout.getSafeInsetTop());
            systemWindowInsetRight = Math.max(systemWindowInsetRight, displayCutout.getSafeInsetRight());
            systemWindowInsetBottom = Math.max(systemWindowInsetBottom, displayCutout.getSafeInsetBottom());
        }
        view.setPadding(systemWindowInsetLeft, systemWindowInsetTop, systemWindowInsetRight, systemWindowInsetBottom);
        return windowInsets.consumeSystemWindowInsets().consumeDisplayCutout();
    }

    static /* synthetic */ void lambda$4(LinearLayout linearLayout, String str) {
        View viewFindViewWithTag = linearLayout.findViewWithTag(str);
        if (viewFindViewWithTag == null || !viewFindViewWithTag.isShown()) {
            return;
        }
        viewFindViewWithTag.requestFocus();
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m66lambda$5$apphushmessengerextensionSettingsActivity(Bundle bundle) {
        this.autoReplies.showAutoReplies(bundle);
    }

    /* JADX INFO: renamed from: lambda$7$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m68lambda$7$apphushmessengerextensionSettingsActivity(String str) {
        this.messageLog.showMessageLog(str);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra(OPEN_EXTRA);
        if (stringExtra != null && isFeatureCategory(stringExtra)) {
            showPage("controls");
            openCategory(stringExtra);
        } else if (stringExtra != null && this.sections.containsKey(stringExtra)) {
            if (this.openSections.add(stringExtra)) {
                saveSections();
            }
            bindSection(stringExtra);
        }
        if (intent.getBooleanExtra("hush_open_message_log", false)) {
            final String stringExtra2 = intent.getStringExtra("hush_message_log_thread");
            getWindow().getDecorView().post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda27
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m69lambda$8$apphushmessengerextensionSettingsActivity(stringExtra2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$8$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m69lambda$8$apphushmessengerextensionSettingsActivity(String str) {
        this.messageLog.showMessageLog(str);
    }

    @Override // android.app.Activity
    public Object onRetainNonConfigurationInstance() {
        return this.messageLog.retained();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        this.started = true;
        Settings.preferences.registerOnSharedPreferenceChangeListener(this.preferenceListener);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        refreshChoices();
        if (this.hiddenChats != null) {
            fillHiddenChats();
        }
        if (this.quietCallers != null) {
            fillQuietCallers();
        }
        fillRecordCallers();
        this.messageActions.fill((String) null);
        this.chatMenuItems.fill((String) null);
        this.profileMenuItems.fill((String) null);
        this.invisibleButtons.fill((String) null);
        this.menuRows.fill((String) null);
        this.specialContacts.fill((String) null);
        this.quietMode.fill();
        this.updates.syncUpdateChoice(false);
        showGmsCoreNotice();
    }

    private void showGmsCoreNotice() {
        TextView textView = this.gmsCoreNotice;
        if (textView != null) {
            textView.setVisibility(GmsCore.withoutPush(this) ? 0 : 8);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        NewRowDots newRowDots = this.dots;
        if (newRowDots != null) {
            newRowDots.markShown();
            this.dots.save();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onStop() {
        getWindow().getDecorView().removeCallbacks(this.refreshAfterChanges);
        this.started = false;
        this.homeHeader.saveWords();
        this.hiddenWords.saveWords();
        this.messageLog.stop();
        endUndo();
        Settings.preferences.unregisterOnSharedPreferenceChangeListener(this.preferenceListener);
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.autoReplies.destroy();
        this.messageLog.destroy();
        this.backup.destroy();
        this.themeColors.destroy();
        this.updates.cancelUpdateCheck();
        SettingsDialog settingsDialog = this.licenses;
        if (settingsDialog != null) {
            settingsDialog.dialog.dismiss();
        }
        super.onDestroy();
    }

    private static boolean quickSetupsHidden() {
        return Settings.preferences.getBoolean(HIDE_QUICK_SETUPS, false);
    }

    private void showQuickSetups() {
        int i = quickSetupsHidden() ? 8 : 0;
        LinearLayout linearLayout = this.quickSection;
        if (linearLayout != null) {
            linearLayout.setVisibility(i);
        }
        TextView textView = this.quickHomeStatus;
        if (textView != null) {
            textView.setText(this.text.get(quickSetupsHidden() ? "quick_setups_home_hidden" : "quick_setups_home_shown", new Object[0]));
        }
    }

    private void holdToHide(View view) {
        view.setOnLongClickListener(new View.OnLongClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda39
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return this.f$0.m70lambda$9$apphushmessengerextensionSettingsActivity(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$9$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ boolean m70lambda$9$apphushmessengerextensionSettingsActivity(View view) {
        Settings.preferences.edit().putBoolean(HIDE_QUICK_SETUPS, true).apply();
        showQuickSetups();
        SettingsText settingsText = this.text;
        feedback(settingsText.get("quick_setups_hidden", new Object[]{settingsText.format("quick_setups_home", new Object[0]), this.text.format("choices", new Object[0])}), 1);
        return true;
    }

    private String wayHelp(String str) {
        if (!"hide_menu_row".equals(str)) {
            return str + "_help";
        }
        if (Settings.iconShortcutsShown(this)) {
            return Settings.logoPressOn() ? "hide_menu_row_help" : "hide_menu_row_help_without_logo";
        }
        return Settings.logoPressOn() ? "hide_menu_row_help_without_shortcut" : "hide_menu_row_help_plain";
    }

    private String wayReason(String str) {
        if (Settings.available(str)) {
            return null;
        }
        if (!"hide_menu_row".equals(str)) {
            return "last_way_in";
        }
        if (Settings.iconShortcutsShown(this)) {
            return "menu_row_needs_shortcut";
        }
        return Settings.logoPressOn() ? "menu_row_needs_logo" : "menu_row_needs_way";
    }

    private LinearLayout wayControl(String str) {
        String strWayHelp = wayHelp(str);
        this.wayBuilt.put(str, strWayHelp + "|" + wayReason(str));
        LinearLayout linearLayoutControlRow = controlRow(str, this.text.format(str, new Object[0]), this.text.format(strWayHelp, new Object[0]), false);
        this.wayControls.put(str, linearLayoutControlRow);
        return linearLayoutControlRow;
    }

    private void rebuildWayControls() {
        for (String str : new ArrayList(this.wayControls.keySet())) {
            LinearLayout linearLayout = this.wayControls.get(str);
            LinearLayout linearLayout2 = (LinearLayout) linearLayout.getParent();
            if (linearLayout2 != null) {
                if (!(wayHelp(str) + "|" + wayReason(str)).equals(this.wayBuilt.get(str))) {
                    this.switches.remove(linearLayout.findViewWithTag(str));
                    int iIndexOfChild = linearLayout2.indexOfChild(linearLayout);
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    LinearLayout linearLayoutWayControl = wayControl(str);
                    linearLayout2.removeViewAt(iIndexOfChild);
                    linearLayout2.addView(linearLayoutWayControl, iIndexOfChild, layoutParams);
                }
            }
        }
    }

    private String accessHelpText() {
        boolean zLogoPressOn = Settings.logoPressOn();
        boolean z = this.accessHelpMenuRow && !Settings.menuRowHidden();
        if (!Settings.iconShortcutsShown(this)) {
            StringBuilder sb = new StringBuilder();
            if (z) {
                sb.append(this.text.get("way_menu", new Object[0])).append(' ');
            }
            if (zLogoPressOn) {
                sb.append(this.text.get("way_logo", new Object[0])).append(' ');
            }
            if (Settings.drawerIconShown(this)) {
                sb.append(this.text.get("way_drawer", new Object[0])).append(' ');
            }
            return sb.append(this.text.get("way_shortcuts_hidden", new Object[0])).toString();
        }
        if (!this.accessHelpMenuRow) {
            return this.text.get(this.accessHelpId, new Object[0]);
        }
        if (z) {
            return this.text.get(this.accessHelpId + (zLogoPressOn ? "_menu" : "_menu_without_logo"), new Object[0]);
        }
        return this.text.get(this.accessHelpId + (zLogoPressOn ? "_logo" : ""), new Object[0]);
    }

    void reloadAfterRestore() {
        if (!this.recreatingTheme) {
            this.recreatingTheme = true;
            recreate();
        }
    }

    void followRestored(Set<String> set) {
        if (set.contains("hide_drawer_icon")) {
            syncDrawerIcon(this);
        }
        if (set.contains("share_story") || set.contains("paused")) {
            Settings.syncStoryShareTarget(this);
        }
        if (set.contains("hide_icon_shortcuts") || ((set.contains("hide_logo_press") || set.contains("hide_drawer_icon")) && Settings.preferences.getBoolean("hide_icon_shortcuts", false))) {
            HostScreens.refreshShortcuts(this, new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda29
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m31lambda$10$apphushmessengerextensionSettingsActivity();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$10$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m31lambda$10$apphushmessengerextensionSettingsActivity() {
        runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m32lambda$11$apphushmessengerextensionSettingsActivity();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$11$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m32lambda$11$apphushmessengerextensionSettingsActivity() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        refreshChoices();
    }

    void refreshChoices() {
        getWindow().getDecorView().removeCallbacks(this.refreshAfterChanges);
        if (this.lightTheme != studioLight()) {
            if (!this.recreatingTheme) {
                this.recreatingTheme = true;
                recreate();
                return;
            }
            return;
        }
        rebuildWayControls();
        if (this.accessHelp != null) {
            String strAccessHelpText = accessHelpText();
            if (!strAccessHelpText.contentEquals(this.accessHelp.getText())) {
                this.accessHelp.setText(strAccessHelpText);
            }
        }
        this.binding = true;
        try {
            for (Switch r2 : this.switches) {
                r2.setChecked(studioChoice((String) r2.getTag()));
                refreshStatus(r2);
            }
            for (RadioButton radioButton : this.bubbleModes) {
                radioButton.setChecked(radioButton.getTag().equals("bubble_" + Settings.selectedBubbleMode()));
            }
            this.themeColors.showStyle();
            this.binding = false;
            if (this.batteryUse != null) {
                String strBatteryLabel = batteryLabel();
                if (!strBatteryLabel.contentEquals(this.batteryUse.getText())) {
                    this.batteryUse.setText(strBatteryLabel);
                }
            }
            this.fontFile.refreshFontFile();
            this.callRecording.fill();
            updateSetup();
        } catch (Throwable th) {
            this.binding = false;
            throw th;
        }
    }

    private boolean studioChoice(String str) {
        return "light".equals(str) ? studioLight() : Settings.preferences.getBoolean(str, false);
    }

    private boolean studioLight() {
        return Settings.preferences.getBoolean("light", (getResources().getConfiguration().uiMode & 48) != 32);
    }

    private void placeRestartBar(LinearLayout linearLayout) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(this.ui.dp(16), this.ui.dp(6), this.ui.dp(16), this.ui.dp(8));
        linearLayout.addView(this.restartRow, layoutParams);
    }

    private void buildHeader(LinearLayout linearLayout) {
        LinearLayout linearLayoutColumn = this.ui.column();
        this.header = linearLayoutColumn;
        int i = 16;
        int i2 = 8;
        linearLayoutColumn.setPadding(this.ui.dp(16), this.ui.dp(8), this.ui.dp(16), 0);
        this.header.setClipToPadding(false);
        this.ui.add(linearLayout, this.header, 0);
        this.brand = this.ui.row();
        if (this.ui.largeText) {
            this.brand.setOrientation(1);
        }
        LinearLayout linearLayoutRow = this.ui.row();
        ImageButton imageButton = new ImageButton(this);
        imageButton.setTag("back");
        imageButton.setImageDrawable(SettingsIcons.icon(this, "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAAuUlEQVR42u3VSw7BYBhG4W+MNRrbRUWEVbnbV7UMxFhJ3+Y57wbOSf5LFQAAAAD8hqbW2fptt022fr9ttn6/XbZ+v322fr9Vtv69FvTp06dPnz59+vTp06dPnz59+gPp/2Ph+m26fpuuL2ACR2gCl3gCz+gEPjIJ4064SRhBwrXmEiR8n3CRIEHCc2cJI0g41UyCBAndjhIkDJFwyE9YViUnNBVGk63/mRCp/06I1X8lROsDAAAAGDMP5dIlT2gEqj8AAAAASUVORK5CYII=", this.ui.heading));
        imageButton.setScaleType(ImageView.ScaleType.CENTER);
        imageButton.setPadding(0, 0, 0, 0);
        SettingsUi settingsUi = this.ui;
        imageButton.setBackground(settingsUi.interactive(settingsUi.surface, 0, 22, this.ui.heading));
        imageButton.setContentDescription(this.text.get("back", new Object[0]));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m33lambda$12$apphushmessengerextensionSettingsActivity(view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.ui.dp(48), this.ui.dp(48));
        layoutParams.setMarginEnd(this.ui.dp(8));
        linearLayoutRow.addView(imageButton, layoutParams);
        LinearLayout linearLayoutColumn2 = this.ui.column();
        SettingsUi settingsUi2 = this.ui;
        TextView textViewText = settingsUi2.text("MessengerLM Studio", 22, settingsUi2.text, true);
        textViewText.setTag("wordmark");
        textViewText.setAccessibilityHeading(true);
        textViewText.setMaxLines(1);
        int i3 = 2;
        textViewText.setAutoSizeTextTypeUniformWithConfiguration(14, 23, 1, 2);
        this.ui.add(linearLayoutColumn2, textViewText, 0);
        SettingsUi settingsUi3 = this.ui;
        settingsUi3.add(linearLayoutColumn2, settingsUi3.text("v1.0.0 by LoveMeizu", 12, settingsUi3.muted, false), 2);
        if (Settings.preview) {
            TextView textViewText2 = this.ui.text(this.text.get("preview_notice", new Object[0]), 13, this.ui.warning, false);
            textViewText2.setTag("preview_notice");
            this.ui.add(linearLayoutColumn2, textViewText2, 4);
        } else if (MountedBuild.find(this) != null) {
            TextView textViewText3 = this.ui.text(MountedBuild.notice(this.text), 13, this.ui.warning, false);
            textViewText3.setTag("mounted_build_mismatch");
            this.ui.add(linearLayoutColumn2, textViewText3, 4);
        } else if (GmsCore.patchedIn(this)) {
            TextView textViewText4 = this.ui.text(this.text.get("gmscore_without_microg", new Object[0]), 13, this.ui.warning, false);
            this.gmsCoreNotice = textViewText4;
            textViewText4.setTag("gmscore_without_microg");
            this.ui.add(linearLayoutColumn2, this.gmsCoreNotice, 4);
            showGmsCoreNotice();
        }
        int i4 = -2;
        linearLayoutRow.addView(linearLayoutColumn2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        this.brand.addView(linearLayoutRow, new LinearLayout.LayoutParams(this.ui.largeText ? -1 : 0, -2, !this.ui.largeText ? 1 : 0));
        this.header.addView(this.brand, new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayoutRow2 = this.ui.row();
        int i5 = 3;
        linearLayoutRow2.setPadding(this.ui.dp(3), this.ui.dp(3), this.ui.dp(3), this.ui.dp(3));
        FrameLayout frameLayout = new FrameLayout(this);
        SettingsUi settingsUi4 = this.ui;
        frameLayout.setBackground(settingsUi4.shape(settingsUi4.light ? -1577221 : -15261128, 0, 23));
        View view = new View(this);
        this.studioIndicator = view;
        view.setImportantForAccessibility(2);
        View view2 = this.studioIndicator;
        SettingsUi settingsUi5 = this.ui;
        view2.setBackground(settingsUi5.shape(settingsUi5.accentFill, 0, 19));
        frameLayout.addView(this.studioIndicator, new FrameLayout.LayoutParams(1, 1));
        frameLayout.addView(linearLayoutRow2, new FrameLayout.LayoutParams(-1, -2));
        linearLayoutRow2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
                this.f$0.m34lambda$13$apphushmessengerextensionSettingsActivity(view3, i6, i7, i8, i9, i10, i11, i12, i13);
            }
        });
        linearLayoutRow2.setClipChildren(false);
        String[] strArr = {"controls", "style", "app"};
        int i6 = 0;
        while (i6 < i5) {
            final String str = strArr[i6];
            Button button = this.ui.button(studioTitle(str));
            button.setTag("tab_" + str);
            button.setTextSize(14.0f);
            button.setMinWidth(0);
            button.setMinimumWidth(0);
            button.setPadding(this.ui.dp(4), this.ui.dp(7), this.ui.dp(4), this.ui.dp(7));
            button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda19
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    this.f$0.m35lambda$14$apphushmessengerextensionSettingsActivity(str, view3);
                }
            });
            this.tabs.add(button);
            SettingsUi settingsUi6 = this.ui;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, settingsUi6.dp(settingsUi6.largeText ? 48 : 42), 1.0f);
            if (this.tabs.size() > 1) {
                layoutParams2.setMarginStart(this.ui.dp(4));
            }
            linearLayoutRow2.addView(button, layoutParams2);
            i6++;
            i = 16;
            i2 = 8;
            i5 = 3;
            i4 = -2;
            i3 = 2;
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, i4);
        layoutParams3.topMargin = this.ui.dp(i2);
        layoutParams3.setMarginStart(this.ui.dp(i3));
        layoutParams3.setMarginEnd(this.ui.dp(i3));
        this.header.addView(frameLayout, layoutParams3);
        LinearLayout linearLayoutRow3 = this.ui.row();
        this.restartRow = linearLayoutRow3;
        linearLayoutRow3.setTag("restart_row");
        this.restartRow.setGravity(i);
        if (this.ui.largeText) {
            this.restartRow.setOrientation(1);
        }
        LinearLayout linearLayout2 = this.restartRow;
        SettingsUi settingsUi7 = this.ui;
        linearLayout2.setBackground(settingsUi7.interactive(settingsUi7.card, this.ui.heading, 12, this.ui.heading));
        this.restartRow.setPaddingRelative(this.ui.dp(i), this.ui.dp(12), this.ui.dp(20), this.ui.dp(12));
        this.restartRow.setMinimumHeight(this.ui.dp(56));
        this.restartRow.setClickable(true);
        this.restartRow.setFocusable(true);
        this.restartRow.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.m36lambda$15$apphushmessengerextensionSettingsActivity(view3);
            }
        });
        this.restartRow.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: app.hushmessenger.extension.SettingsActivity.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
            }
        });
        SettingsUi settingsUi8 = this.ui;
        TextView textViewText5 = settingsUi8.text("", 15, settingsUi8.text, false);
        this.restartWaiting = textViewText5;
        textViewText5.setTag("restart_waiting");
        this.restartWaiting.setAccessibilityLiveRegion(1);
        this.restartWaiting.setGravity(i);
        this.restartWaiting.setCompoundDrawablesRelativeWithIntrinsicBounds(SettingsIcons.icon(this, "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAD1UlEQVR4Ae3dAWQcWRzH8YtuN9VNytmcO3sSKzj0uNA6YOu0BwDoOgjQNl1UncihFQyAVrMnBeBwAJANHG3AAUJ7LtIkRbEoaUm1lVSbtiP/fhFAvZ3Z7Ns3s/19+RAg/JeZ3Tczb75SGUkppZRSSimllFJKDeEMLuM2WthEG9uwQ9toYxMt3MZlnMEQUqQquIZlvIYd0Wss4xoq+ExqGNO4jxjmSYz7mAb/U5Uwh2ewPnuGOZTwxVXALF7AAnuBWRTwRVTDOixj1lHDwFbEIg5gGXWARRQxUE3iISwnHmISA9H5I36djLGKO7iKGqr4DkT8jSpquIo7WEV8xK+v55Hr6tiHpfQeS6hjFN02ijqW8B6W0j7qyGUziGEp7GAeZfS6MuaxA0shxgxyVT3l8N/gJk7CdydxE29Sfgh15KILKQ87LYyj342jlfJwdAGZbjLFCfctGghdA29TnJgnkcmKeABL4CmmkJWm8BSWwAMUkbkWYQk8xgSy1gQewxJYRKaqJfyFu4UxZLUxbCX8xVxDJipgPeFhZwJZbyLh4WgdBQRvFtbBO0whL03hHayDWQRtJOGScgN5q5FwKXsEwZpL9D0/v7VgHcwhSCewDXPYwzjy2jj2YA7bOIG+Nw3r4Aby3g2YG7MI0L0EC2sl5L1SggW8e+hrFcQwh3kMSvMwhxgV9K3rCdbzyxiUygmuJ1xH31qGOSxh0FqCOSyjLx3DK5jDRQxaF2EOr3AM3jsLc/iIU/DVaTSxid1Dm2jiNHx1Ch9hDmfhvUswh1X46Djudjj5x7iL4/DRKszhErx3C+aw4Gn4K7CEVjx9CAswh1tZ+Hl+JeC1Bt9r9leysOyyBnM45+GYH8NSij2cE87BHNbgvTbMoYpe1oR1qYleVoU5tOG9HZhDGb1sA9alDfSycoLlF+/twxyK6GW7sC7topcVYQ77SF0ECyTSB0AUhR++DkFR+OHrJByFH76+hkbhh68fYlH44WspIgo/fC3GReGHr+XoKPzwdUEmCj98XZKMwg9fF+Wj8MPXbSlR+OHrxqwo/PB1a2IUcvi6OZcoAtzp9nQV/gEN5ekRJaWH9FKnx1RVLx/UVtqqoPtGtFlHuL7FFv7Fj9qupr99gw3YoQ9YwKg2bPLfmGNviZf4Ez9oyzI/lbGW4sL6NCratK83fY3/YF14gr/QwK/4GVUMa9vK5P2tjVvDNoymti4O3y94pM27w1bA79jR9vVhK+EPPNcLHMJWxG9YwYFeYRK27zGDf7Cnl/iEbQg/YQZNtPA/2niZp9dYKaWUUkoppZRSSin1CXDVGLPSwNszAAAAAElFTkSuQmCC", this.ui.heading), (Drawable) null, (Drawable) null, (Drawable) null);
        this.restartWaiting.setCompoundDrawablePadding(this.ui.dp(14));
        this.restartRow.addView(this.restartWaiting, new LinearLayout.LayoutParams(this.ui.largeText ? -1 : 0, i4, !this.ui.largeText ? 1 : 0));
        TextView textViewText6 = this.ui.text(this.text.get("restart", new Object[0]), 15, this.ui.heading, true);
        textViewText6.setTag("restart_now");
        textViewText6.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.m37lambda$16$apphushmessengerextensionSettingsActivity(view3);
            }
        });
        textViewText6.setClickable(false);
        textViewText6.setFocusable(false);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i4, i4);
        SettingsUi settingsUi9 = this.ui;
        layoutParams4.setMarginStart(settingsUi9.dp(settingsUi9.largeText ? 38 : 12));
        SettingsUi settingsUi10 = this.ui;
        layoutParams4.topMargin = settingsUi10.dp(settingsUi10.largeText ? i2 : 0);
        this.restartRow.addView(textViewText6, layoutParams4);
        this.restartRow.setVisibility(i2);
        Button button2 = this.ui.button("");
        this.undoButton = button2;
        button2.setTag("undo");
        this.undoButton.setAccessibilityLiveRegion(1);
        this.undoButton.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                this.f$0.m38lambda$17$apphushmessengerextensionSettingsActivity(view3);
            }
        });
        this.undoButton.setVisibility(i2);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, i4);
        layoutParams5.topMargin = this.ui.dp(i2);
        layoutParams5.setMarginStart(this.ui.dp(i3));
        layoutParams5.setMarginEnd(this.ui.dp(i3));
        this.header.addView(this.undoButton, layoutParams5);
        this.header.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
                this.f$0.m39lambda$18$apphushmessengerextensionSettingsActivity(view3, i7, i8, i9, i10, i11, i12, i13, i14);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$12$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m33lambda$12$apphushmessengerextensionSettingsActivity(View view) {
        onBackPressed();
    }

    /* JADX INFO: renamed from: lambda$13$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m34lambda$13$apphushmessengerextensionSettingsActivity(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        moveStudioIndicator(false);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0031  */
    /* JADX INFO: renamed from: lambda$14$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m35lambda$14$apphushmessengerextensionSettingsActivity(String str, View view) {
        if (this.page.equals(str)) {
            return;
        }
        if (this.studioHistory.isEmpty()) {
            this.studioHistory.add(this.page);
        } else {
            ArrayList<String> arrayList = this.studioHistory;
            if (arrayList.get(arrayList.size() - 1).equals(str)) {
                ArrayList<String> arrayList2 = this.studioHistory;
                arrayList2.remove(arrayList2.size() - 1);
            } else {
                this.studioHistory.add(this.page);
            }
        }
        showPage(str);
    }

    /* JADX INFO: renamed from: lambda$15$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m36lambda$15$apphushmessengerextensionSettingsActivity(View view) {
        HostScreens.restartInto(this, this.page);
    }

    /* JADX INFO: renamed from: lambda$16$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m37lambda$16$apphushmessengerextensionSettingsActivity(View view) {
        HostScreens.restartInto(this, this.page);
    }

    /* JADX INFO: renamed from: lambda$17$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m38lambda$17$apphushmessengerextensionSettingsActivity(View view) {
        undo();
    }

    /* JADX INFO: renamed from: lambda$18$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m39lambda$18$apphushmessengerextensionSettingsActivity(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ScrollView scrollView;
        boolean z = this.undoButton.getVisibility() == 0;
        if (z == this.undoLaidOut) {
            return;
        }
        this.undoLaidOut = z;
        int i9 = (i4 - i2) - (i8 - i6);
        if ("app".equals(this.page)) {
            scrollView = this.appScroll;
        } else {
            scrollView = "style".equals(this.page) ? this.styleScroll : this.controlsScroll;
        }
        if (i8 == i6 || i9 == 0 || scrollView == null || !scrollView.isShown()) {
            return;
        }
        scrollView.scrollBy(0, i9);
    }

    void offerUndo(String str, Runnable runnable) {
        long recommendedTimeoutMillis;
        endUndo();
        this.undoAction = runnable;
        this.undoButton.setText(this.text.get("undo_action", new Object[]{str}));
        this.undoButton.setVisibility(0);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService(AccessibilityManager.class);
        if (Build.VERSION.SDK_INT >= 29 && accessibilityManager != null) {
            recommendedTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(UNDO_MILLIS, 6);
        } else {
            recommendedTimeoutMillis = 10000;
        }
        Runnable runnable2 = new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda53
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.endUndo();
            }
        };
        this.undoExpiry = runnable2;
        this.undoButton.postDelayed(runnable2, recommendedTimeoutMillis);
    }

    void undo() {
        Runnable runnable = this.undoAction;
        this.messageLog.undoTaken();
        endUndo();
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void endUndo() {
        Runnable runnable = this.undoExpiry;
        if (runnable != null) {
            this.undoButton.removeCallbacks(runnable);
        }
        this.undoExpiry = null;
        this.undoAction = null;
        Button button = this.undoButton;
        if (button != null) {
            button.setVisibility(8);
        }
        this.messageLog.undoEnded();
    }

    private Map<String, Object> readAtStart() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SharedPreferences sharedPreferences = Settings.preferences;
        if (Settings.installed.contains("bubbles")) {
            linkedHashMap.put("bubbles", (Settings.available("bubbles") && Settings.wouldUse("bubbles")) ? Settings.selectedBubbleMode() : "stock");
        }
        if (Settings.installed.contains("custom_font") && Settings.wouldUse("custom_font")) {
            File file = FontFile.file(this);
            linkedHashMap.put("custom_font_name", sharedPreferences.getString("custom_font_name", "") + "\n" + file.length() + "\n" + file.lastModified());
            linkedHashMap.put("custom_font_scale", Integer.valueOf(OwnFont.scale(sharedPreferences)));
            linkedHashMap.put("custom_font_shift", Integer.valueOf(OwnFont.shift(sharedPreferences)));
        }
        if (Settings.installed.contains("home_header")) {
            linkedHashMap.put("home_header", HomeHeader.inUse(this));
        }
        if (Settings.installed.contains("tab_icons")) {
            linkedHashMap.put("tab_icons", TabIcons.inUse(this));
        }
        if (Settings.installed.contains("message_log")) {
            linkedHashMap.put("mute_query", Boolean.valueOf(QuietChats.wanted()));
        }
        return linkedHashMap;
    }

    void updateRestartRow() {
        if (this.restartRow == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String[]> it = this.installedControls.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            } else {
                arrayList.add(it.next()[0]);
            }
        }
        int iCount = RestartWaiting.count(Settings.preferences, arrayList, readAtStart());
        this.restartRow.setVisibility(iCount <= 0 ? 8 : 0);
        if (iCount > 0) {
            String str = this.text.isVietnamese() ? "Cần khởi động lại" : "Restart needed";
            if (!str.contentEquals(this.restartWaiting.getText())) {
                this.restartWaiting.setText(str);
            }
        }
    }

    void keepInPlace(final View view) {
        View view2 = view;
        while (view2 != null && !(view2 instanceof ScrollView)) {
            view2 = view2.getParent() instanceof View ? (View) view2.getParent() : null;
        }
        if (view2 == null || !view.isLaidOut() || !view.isShown()) {
            return;
        }
        final ScrollView scrollView = (ScrollView) view2;
        final int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        final int i = iArr[1];
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: app.hushmessenger.extension.SettingsActivity.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                if (!view.isShown()) {
                    return true;
                }
                view.getLocationInWindow(iArr);
                scrollView.scrollBy(0, iArr[1] - i);
                return true;
            }
        });
    }

    private ScrollView scrollPage(LinearLayout linearLayout) {
        final ScrollView scrollView = new ScrollView(this);
        scrollView.setFillViewport(true);
        scrollView.setVerticalScrollBarEnabled(false);
        scrollView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda54
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.f$0.m41lambda$20$apphushmessengerextensionSettingsActivity(scrollView, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        linearLayout.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        return scrollView;
    }

    /* JADX INFO: renamed from: lambda$20$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m41lambda$20$apphushmessengerextensionSettingsActivity(ScrollView scrollView, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        int i11;
        if (!scrollView.isShown() || scrollView.getHeight() == 0) {
            return;
        }
        if (scrollView == this.controlsScroll && (i11 = this.restoreControlsScroll) >= 0) {
            scrollView.scrollTo(0, i11);
            this.restoreControlsScroll = -1;
        } else if (scrollView == this.appScroll && (i10 = this.restoreAppScroll) >= 0) {
            scrollView.scrollTo(0, i10);
            this.restoreAppScroll = -1;
        } else if (scrollView == this.styleScroll && (i9 = this.restoreStyleScroll) >= 0) {
            scrollView.scrollTo(0, i9);
            this.restoreStyleScroll = -1;
        }
    }

    private LinearLayout pageContent(ScrollView scrollView) {
        LinearLayout linearLayoutColumn = this.ui.column();
        linearLayoutColumn.setPadding(this.ui.dp(16), this.ui.dp(10), this.ui.dp(16), this.ui.dp(20));
        linearLayoutColumn.setClipToPadding(false);
        scrollView.addView(linearLayoutColumn);
        return linearLayoutColumn;
    }

    private void buildControls(LinearLayout linearLayout) {
        EditText editTextField = this.ui.field(this.text.isVietnamese() ? "Tìm cài đặt" : "Search settings", 100, true);
        this.search = editTextField;
        editTextField.setTextSize(15.0f);
        EditText editText = this.search;
        SettingsUi settingsUi = this.ui;
        editText.setBackground(settingsUi.interactive(settingsUi.surface, 0, 17));
        int i = 14;
        this.search.setPadding(this.ui.dp(14), this.ui.dp(7), this.ui.dp(14), this.ui.dp(7));
        this.search.setMinHeight(this.ui.dp(48));
        int i2 = 10;
        this.search.setCompoundDrawablePadding(this.ui.dp(10));
        this.search.setCompoundDrawablesRelativeWithIntrinsicBounds(SettingsIcons.icon(this, "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACuklEQVR4AezcAUTdQRgA8B+hYQMAMNjbNvDQkMAjmBqAgIgoBADYVgC0IMoGEIACAC0oIigAoEUI6gGiVfoPAmbuevXevf/r+/EBxXf3cfd/d3cn9EgIIYQQQgghhBBCaGAea9jGCc5Q3ccZTrCNNcyjITxKEys4RdVhnGIFTdnCJPZRPXHsY9J/hREcoOpyHGAEgDCMVdyi6lHcYhXDxOR6hKpQHKHhmRpDG1XhaGPMM/MJl6j6JC7xyTMx1mHnt7GBGbTwBi/v4w1amMEG2h0WYcyAa3TQOZtoYUi+IbSw2UGRGwbU8AMn3F2MerxR7D5wYh42gFYzO+AGC57eAm4yc1g1YEZwmzkEjOue8cwh8BYjBshBZue/033vMotwYEBMZA4743pnPHM4mlB3mQtrC3pvIXMBr9aaWV87hWR+HTXV2EqicXcYVc4o7hI5rqit9GbKlvK20ps69dRAlYiW8loZeTbU0FyiURcYUt4QLhK5zqmh9USjNvSPjUSu62poJ9Goaf1jOpHrjho6rsH4nzsPHKuh80Sj3uofbxO5nquhq0SjXukfrxK5XikqCvBHUTEEtWMSjkk4PkPLiR9iPxUVSxGziorFuPeKieXok9iQiQ2Z2JIsIzbldxUVx1I+KyYOZu0pKo4mflRMHM5dVkwcTz/EC8XEBY3XiogrShWuMQVxSa9/YknXxTXV68TfLOqKuKh9iNeYQtW7IsRTBTdYxguAzP/75tHisY49fPSvqrtFiOdqdhPP1VTy46ss8WDTCb6jKW2p8yLEk2Xn+I1f+IFZfPBwi6jywxd/26MDEwBhGACCWdq2qu7uDBEhEu5G+Cfv/xO4kxOO6MgEruSEPTChozM5YQUmdHQkJ8zAhI725IQRHZnASk7Y4nOs+gHM+vjM+viM+viM+vhsb+IDAAAAAPAAAZhSG5SrhtMAAAAASUVORK5CYII=", this.ui.muted), (Drawable) null, (Drawable) null, (Drawable) null);
        this.search.setTag("find_control");
        this.search.setImeOptions(3);
        this.search.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda40
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                return this.f$0.m42lambda$21$apphushmessengerextensionSettingsActivity(textView, i3, keyEvent);
            }
        });
        LinearLayout linearLayoutRow = this.ui.row();
        this.searchRow = linearLayoutRow;
        linearLayoutRow.addView(this.search, new LinearLayout.LayoutParams(0, -2, 1.0f));
        Button button = this.ui.button(this.text.get("search_clear", new Object[0]));
        this.clearQuery = button;
        button.setTag("clear_query");
        this.clearQuery.setContentDescription(this.text.get("search_clear_description", new Object[0]));
        this.clearQuery.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda41
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m43lambda$22$apphushmessengerextensionSettingsActivity(view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i3 = 8;
        layoutParams.setMarginStart(this.ui.dp(8));
        this.searchRow.addView(this.clearQuery, layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = this.ui.dp(10);
        this.header.addView(this.searchRow, layoutParams2);
        LinearLayout linearLayoutColumn = this.ui.column();
        this.categoryList = linearLayoutColumn;
        linearLayoutColumn.setTag("studio_categories");
        int i4 = 18;
        TextView textViewText = this.ui.text(this.text.isVietnamese() ? "Nhóm tính năng" : "Feature groups", 18, this.ui.text, true);
        textViewText.setAccessibilityHeading(true);
        this.ui.add(this.categoryList, textViewText, 2);
        this.ui.add(linearLayout, this.categoryList, 0);
        SettingsUi settingsUi2 = this.ui;
        String str = "";
        TextView textViewText2 = settingsUi2.text("", 12, settingsUi2.muted, false);
        this.searchStatus = textViewText2;
        textViewText2.setTag("search_status");
        this.searchStatus.setAccessibilityLiveRegion(1);
        this.ui.add(linearLayout, this.searchStatus, 6);
        Button button2 = this.ui.button(this.text.get("drawer_search", new Object[0]));
        this.drawerSearchLink = button2;
        button2.setTag("find_drawer_icon");
        this.drawerSearchLink.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda42
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m44lambda$23$apphushmessengerextensionSettingsActivity(view);
            }
        });
        this.ui.add(linearLayout, this.drawerSearchLink, 8);
        Button button3 = this.ui.button(this.text.get("reset_search", new Object[0]));
        this.resetSearchLink = button3;
        button3.setTag("find_reset");
        this.resetSearchLink.setVisibility(8);
        this.resetSearchLink.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m45lambda$24$apphushmessengerextensionSettingsActivity(view);
            }
        });
        this.ui.add(linearLayout, this.resetSearchLink, 8);
        LinearLayout linearLayoutPanel = this.ui.panel();
        linearLayoutPanel.setPadding(this.ui.dp(12), this.ui.dp(10), this.ui.dp(12), this.ui.dp(2));
        SettingsUi settingsUi3 = this.ui;
        TextView textViewText3 = settingsUi3.text("", 15, settingsUi3.text, true);
        this.enabledCount = textViewText3;
        textViewText3.setTag("enabled_count");
        this.ui.add(linearLayoutPanel, this.enabledCount, 0);
        SettingsUi settingsUi4 = this.ui;
        TextView textViewText4 = settingsUi4.text("", 12, settingsUi4.muted, false);
        this.setupNote = textViewText4;
        this.ui.add(linearLayoutPanel, textViewText4, 4);
        Button button4 = this.ui.button("");
        this.safeModeAction = button4;
        button4.setTag("resume_safe_mode");
        this.safeModeAction.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda44
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m46lambda$25$apphushmessengerextensionSettingsActivity(view);
            }
        });
        this.ui.add(linearLayoutPanel, this.safeModeAction, 8);
        this.ui.rule(linearLayoutPanel, 8);
        this.ui.add(linearLayoutPanel, controlRow("paused", this.text.format("paused", new Object[0]), "", false), 0);
        this.setupCard = linearLayoutPanel;
        String[][] strArr = CONTROLS;
        int length = strArr.length;
        int i5 = 0;
        while (i5 < length) {
            String[] strArr2 = strArr[i5];
            if (Settings.installed.contains(strArr2[0])) {
                if (!str.equals(strArr2[3])) {
                    str = strArr2[3];
                    LinearLayout linearLayoutColumn2 = this.ui.column();
                    linearLayoutColumn2.setPadding(this.ui.dp(1), this.ui.dp(4), this.ui.dp(1), this.ui.dp(4));
                    SettingsUi settingsUi5 = this.ui;
                    GradientDrawable gradientDrawableShape = settingsUi5.shape(settingsUi5.line, 0, 0);
                    gradientDrawableShape.setSize(1, this.ui.dp(1));
                    linearLayoutColumn2.setDividerDrawable(gradientDrawableShape);
                    linearLayoutColumn2.setShowDividers(2);
                    this.groups.add(section(linearLayout, str, linearLayoutColumn2));
                }
                this.installedControls.add(strArr2);
                this.controlRows.add(null);
            }
            i5++;
            i = 14;
            i2 = 10;
            i3 = 8;
            i4 = 18;
        }
        Iterator<LinearLayout> it = this.groups.iterator();
        while (it.hasNext()) {
            addCategoryEntry((String) it.next().getTag());
        }
        if (!this.ui.largeText && this.categoryTiles % 2 != 0) {
            this.categoryGridRow.addView(new View(this), categorySlot(true));
        }
        if (this.installedControls.isEmpty()) {
            this.search.setVisibility(i3);
        }
        LinearLayout linearLayoutPanel2 = this.ui.panel();
        this.emptyState = linearLayoutPanel2;
        linearLayoutPanel2.setTag("empty_state");
        TextView textViewTitle = this.ui.title(this.text.get("empty_title", new Object[0]), i4);
        this.emptyTitle = textViewTitle;
        textViewTitle.setTag("empty_title");
        this.ui.add(this.emptyState, this.emptyTitle, 0);
        TextView textViewText5 = this.ui.text(this.text.get("empty_help", new Object[0]), i, this.ui.muted, false);
        this.emptyHelp = textViewText5;
        this.ui.add(this.emptyState, textViewText5, i2);
        Button button5 = this.ui.button(this.text.get("clear", new Object[0]));
        this.clearFilters = button5;
        button5.setTag("clear_filters");
        this.clearFilters.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m47lambda$26$apphushmessengerextensionSettingsActivity(view);
            }
        });
        this.ui.add(this.emptyState, this.clearFilters, 16);
        this.ui.add(linearLayout, this.emptyState, 20);
        this.search.addTextChangedListener(new TextWatcher() { // from class: app.hushmessenger.extension.SettingsActivity.3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
                SettingsActivity.this.search.removeCallbacks(SettingsActivity.this.filterSearch);
                SettingsActivity.this.search.postDelayed(SettingsActivity.this.filterSearch, 65L);
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }
        });
    }

    /* JADX INFO: renamed from: lambda$21$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ boolean m42lambda$21$apphushmessengerextensionSettingsActivity(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.search.getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: renamed from: lambda$22$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m43lambda$22$apphushmessengerextensionSettingsActivity(View view) {
        this.search.setText("");
        this.search.requestFocus();
    }

    /* JADX INFO: renamed from: lambda$23$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m44lambda$23$apphushmessengerextensionSettingsActivity(View view) {
        if (this.openSections.add("quick_access")) {
            saveSections();
            bindSection("quick_access");
        }
        showPage("app");
    }

    /* JADX INFO: renamed from: lambda$24$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m45lambda$24$apphushmessengerextensionSettingsActivity(View view) {
        openReset();
    }

    /* JADX INFO: renamed from: lambda$25$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m46lambda$25$apphushmessengerextensionSettingsActivity(View view) {
        boolean z = Settings.preferences.getBoolean("paused", false);
        if (!CrashGuard.clearSafeMode()) {
            refreshChoices();
            feedback(this.text.get("safe_mode_save_failed", new Object[0]), 1);
        } else {
            refreshChoices();
            feedback(this.text.get(z ? "safe_mode_cleared" : "changes_resumed", new Object[0]), 0);
            Settings.syncStoryShareTarget(this);
        }
    }

    /* JADX INFO: renamed from: lambda$26$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m47lambda$26$apphushmessengerextensionSettingsActivity(View view) {
        this.search.setText("");
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0618  */
    /* JADX WARN: Code duplicated, block: B:167:0x061a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private View materializeControl(int i) {
        String str;
        LinearLayout linearLayoutColumn;
        int i2;
        int i3;
        int i4;
        int i5;
        View view = this.controlRows.get(i);
        if (view != null) {
            return view;
        }
        String[] strArr = this.installedControls.get(i);
        LinearLayout linearLayout = (LinearLayout) this.sections.get(strArr[3])[0].getChildAt(1);
        LinearLayout linearLayoutControlRow = controlRow(strArr[0], this.text.control(strArr, 1), this.text.control(strArr, 2), true);
        if ("bubbles".equals(strArr[0]) || "facebook".equals(strArr[0]) || "tab_badges".equals(strArr[0]) || "custom_font".equals(strArr[0])) {
            str = "custom_font";
        } else {
            str = "custom_font";
            if (!"message_log".equals(strArr[0]) && !"auto_reply".equals(strArr[0]) && !"avatar_shape".equals(strArr[0]) && !"quiet_calls".equals(strArr[0]) && !"home_header".equals(strArr[0]) && !"hidden_chats".equals(strArr[0]) && !"hidden_words".equals(strArr[0]) && !"tab_icons".equals(strArr[0]) && !"message_actions".equals(strArr[0]) && !"chat_menu_items".equals(strArr[0]) && !"profile_menu_items".equals(strArr[0]) && !"system_camera".equals(strArr[0]) && !"invisible_buttons".equals(strArr[0]) && !"quiet_mode".equals(strArr[0]) && !"anonymous_stories".equals(strArr[0]) && !"special_contacts".equals(strArr[0]) && !"call_captions".equals(strArr[0]) && !"menu_blur".equals(strArr[0]) && !"hide_read_receipts".equals(strArr[0]) && !"call_recording".equals(strArr[0]) && !"refresh_rate".equals(strArr[0]) && (!"allow_screenshot".equals(strArr[0]) || Build.VERSION.SDK_INT < 29)) {
                linearLayoutColumn = linearLayoutControlRow;
                i4 = 0;
            }
            linearLayoutColumn.setTag(strArr[3]);
            for (i5 = i - 1; i5 >= 0 && strArr[3].equals(this.installedControls.get(i5)[3]); i5--) {
                if (this.controlRows.get(i5) != null) {
                    i4++;
                }
            }
            linearLayout.addView(linearLayoutColumn, i4, new LinearLayout.LayoutParams(-1, -2));
            this.controlRows.set(i, linearLayoutColumn);
            return linearLayoutColumn;
        }
        linearLayoutColumn = this.ui.column();
        this.ui.add(linearLayoutColumn, linearLayoutControlRow, 0);
        if ("bubbles".equals(strArr[0])) {
            addBubbleModes(linearLayoutColumn);
            i2 = 0;
        } else if ("facebook".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("facebook_keep_profile", this.text.format("facebook_keep_profile", new Object[0]), this.text.format("facebook_keep_profile_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("avatar_shape".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("avatar_shape_rounded", this.text.format("avatar_shape_rounded", new Object[0]), this.text.format("avatar_shape_rounded_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("system_camera".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("system_camera_ask", this.text.format("system_camera_ask", new Object[0]), this.text.format("system_camera_ask_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("anonymous_stories".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("story_seen_button", this.text.format("story_seen_button", new Object[0]), this.text.format("story_seen_button_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("allow_screenshot".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("save_view_once", this.text.format("save_view_once", new Object[0]), this.text.format("save_view_once_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("menu_blur".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("floating_menu", this.text.format("floating_menu", new Object[0]), this.text.format("floating_menu_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("hide_read_receipts".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("hide_delivered", this.text.format("hide_delivered", new Object[0]), this.text.format("hide_delivered_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("chat_jump".equals(strArr[0])) {
            this.ui.add(linearLayoutColumn, controlRow("chat_page_buttons", this.text.format("chat_page_buttons", new Object[0]), this.text.format("chat_page_buttons_help", new Object[0]), false), 8);
            i2 = 0;
        } else if ("tab_badges".equals(strArr[0])) {
            for (String str2 : Settings.KEEP_BADGES.values()) {
                this.ui.add(linearLayoutColumn, controlRow(str2, this.text.format(str2, new Object[0]), "", false), 8);
            }
            i2 = 0;
        } else if ("quiet_calls".equals(strArr[0])) {
            addQuietCallChats(linearLayoutColumn);
            i2 = 0;
        } else if ("quiet_mode".equals(strArr[0])) {
            this.quietMode.addTo(linearLayoutColumn, controlRow("quiet_mode_daily", this.text.format("quiet_mode_daily", new Object[0]), this.text.format("quiet_mode_daily_help", new Object[0]), false));
            i2 = 0;
        } else if ("hidden_chats".equals(strArr[0])) {
            addHiddenChats(linearLayoutColumn);
            i2 = 0;
        } else if ("special_contacts".equals(strArr[0])) {
            this.specialContacts.addTo(linearLayoutColumn);
            i2 = 0;
        } else {
            if (str.equals(strArr[0])) {
                this.fontFile.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("home_header".equals(strArr[0])) {
                this.homeHeader.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("hidden_words".equals(strArr[0])) {
                this.hiddenWords.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("tab_icons".equals(strArr[0])) {
                this.tabIcons.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("message_actions".equals(strArr[0])) {
                this.messageActions.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("chat_menu_items".equals(strArr[0])) {
                this.chatMenuItems.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("profile_menu_items".equals(strArr[0])) {
                this.profileMenuItems.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("invisible_buttons".equals(strArr[0])) {
                this.invisibleButtons.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("refresh_rate".equals(strArr[0])) {
                this.refreshRates.addTo(linearLayoutColumn);
                i2 = 0;
            } else if ("call_recording".equals(strArr[0])) {
                this.callRecording.addScopeTo(linearLayoutColumn);
                addRecordCallChats(linearLayoutColumn);
                this.callRecording.addFolderTo(linearLayoutColumn);
                this.callRecording.addFormatTo(linearLayoutColumn);
                this.callRecording.addTracksTo(linearLayoutColumn);
                this.callRecording.addKeepTo(linearLayoutColumn);
                i2 = 0;
                this.ui.add(linearLayoutColumn, controlRow("call_recording_notify", this.text.format("call_recording_notify", new Object[0]), this.text.format("call_recording_notify_help", new Object[0]), false), 8);
            } else {
                i2 = 0;
                if ("call_captions".equals(strArr[0])) {
                    this.callCaptions.addTo(linearLayoutColumn);
                    this.ui.add(linearLayoutColumn, controlRow("call_captions_speak", this.text.format("call_captions_speak", new Object[0]), this.text.format("call_captions_speak_help", new Object[0]), false), 8);
                    this.ui.add(linearLayoutColumn, controlRow("call_captions_duck", this.text.format("call_captions_duck", new Object[0]), this.text.format("call_captions_duck_help", new Object[0]), false), 8);
                } else if ("auto_reply".equals(strArr[0])) {
                    this.autoReplies.addAutoReplyActions(linearLayoutColumn);
                    i2 = 0;
                } else {
                    this.messageLog.addMessageLogActions(linearLayoutColumn);
                    this.ui.add(linearLayoutColumn, controlRow("message_log_button", this.text.format("message_log_button", new Object[0]), this.text.format("message_log_button_help", new Object[0]), false), 8);
                    if (Settings.installed.contains("menu_row")) {
                        i3 = 0;
                        this.ui.add(linearLayoutColumn, controlRow("message_log_menu_row", this.text.format("message_log_menu_row", new Object[0]), this.text.format("message_log_menu_row_help", new Object[0]), false), 8);
                    } else {
                        i3 = 0;
                    }
                    this.ui.add(linearLayoutColumn, controlRow("message_log_chat_row", this.text.format("message_log_chat_row", new Object[i3]), this.text.format("message_log_chat_row_help", new Object[i3]), i3), 8);
                    this.ui.add(linearLayoutColumn, controlRow("message_log_quiet_chats", this.text.format("message_log_quiet_chats", new Object[i3]), this.text.format("message_log_quiet_chats_help", new Object[i3]), i3), 8);
                    this.ui.add(linearLayoutColumn, controlRow("message_log_keep_photos", this.text.format("message_log_keep_photos", new Object[i3]), this.text.format("message_log_keep_photos_help", new Object[i3]), i3), 8);
                    this.ui.add(linearLayoutColumn, controlRow("message_log_keep_videos", this.text.format("message_log_keep_videos", new Object[i3]), this.text.format("message_log_keep_videos_help", new Object[i3]), i3), 8);
                    this.ui.add(linearLayoutColumn, controlRow("message_log_keep_voice", this.text.format("message_log_keep_voice", new Object[i3]), this.text.format("message_log_keep_voice_help", new Object[i3]), i3), 8);
                    if (Build.VERSION.SDK_INT >= 29) {
                        i2 = 0;
                        this.ui.add(linearLayoutColumn, controlRow("message_log_save_expiring", this.text.format("message_log_save_expiring", new Object[0]), this.text.format("message_log_save_expiring_help", new Object[0]), false), 8);
                    } else {
                        i2 = 0;
                    }
                }
            }
        }
        linearLayoutControlRow.setPadding(i2, linearLayoutControlRow.getPaddingTop(), i2, linearLayoutControlRow.getPaddingBottom());
        ((LayerDrawable) linearLayoutControlRow.getBackground()).setLayerInsetRelative(1, 0, 0, 0, 0);
        i4 = 0;
        linearLayoutColumn.setPadding(this.ui.dp(11), 0, this.ui.dp(11), this.ui.dp(12));
        linearLayoutColumn.setTag(strArr[3]);
        while (i5 >= 0) {
            if (this.controlRows.get(i5) != null) {
                i4++;
            }
        }
        linearLayout.addView(linearLayoutColumn, i4, new LinearLayout.LayoutParams(-1, -2));
        this.controlRows.set(i, linearLayoutColumn);
        return linearLayoutColumn;
    }

    private void addQuietCallChats(LinearLayout linearLayout) {
        this.ui.add(linearLayout, controlRow("quiet_calls_chosen", this.text.format("quiet_calls_chosen", new Object[0]), this.text.format("quiet_calls_chosen_help", new Object[0]), false), 8);
        LinearLayout linearLayoutColumn = this.ui.column();
        this.quietCallers = linearLayoutColumn;
        linearLayoutColumn.setTag("quiet_calls_recent_list");
        this.ui.add(linearLayout, this.quietCallers, 0);
        fillQuietCallers();
    }

    private void fillQuietCallers() {
        this.switches.removeAll(this.quietCallerSwitches);
        this.quietCallerSwitches.clear();
        this.quietCallers.removeAllViews();
        List<String[]> listRecent = QuietCalls.recent();
        if (listRecent.isEmpty()) {
            TextView textViewText = this.ui.text(this.text.get("quiet_calls_recent_empty", new Object[0]), 13, this.ui.muted, false);
            textViewText.setTag("quiet_calls_recent_empty");
            this.ui.add(this.quietCallers, textViewText, 8);
        }
        for (String[] strArr : listRecent) {
            int size = this.switches.size();
            this.ui.add(this.quietCallers, controlRow("quiet_call_chat_" + strArr[0], strArr[1], "", false), 8);
            List<Switch> list = this.quietCallerSwitches;
            List<Switch> list2 = this.switches;
            list.addAll(list2.subList(size, list2.size()));
        }
    }

    private void addRecordCallChats(LinearLayout linearLayout) {
        LinearLayout linearLayoutColumn = this.ui.column();
        this.recordCallers = linearLayoutColumn;
        linearLayoutColumn.setTag("call_recording_recent_list");
        this.ui.add(linearLayout, this.recordCallers, 0);
        fillRecordCallers();
    }

    void fillRecordCallers() {
        if (this.recordCallers == null) {
            return;
        }
        this.switches.removeAll(this.recordCallerSwitches);
        this.recordCallerSwitches.clear();
        this.recordCallers.removeAllViews();
        if (!"chosen".equals(CallRecordings.scope())) {
            this.recordCallers.setVisibility(8);
            return;
        }
        this.recordCallers.setVisibility(0);
        List<String[]> listRecent = QuietCalls.recent();
        if (listRecent.isEmpty()) {
            TextView textViewText = this.ui.text(this.text.get("call_recording_recent_empty", new Object[0]), 13, this.ui.muted, false);
            textViewText.setTag("call_recording_recent_empty");
            this.ui.add(this.recordCallers, textViewText, 8);
        }
        for (String[] strArr : listRecent) {
            int size = this.switches.size();
            this.ui.add(this.recordCallers, controlRow("call_recording_chat_" + strArr[0], strArr[1], "", false), 8);
            List<Switch> list = this.recordCallerSwitches;
            List<Switch> list2 = this.switches;
            list.addAll(list2.subList(size, list2.size()));
        }
    }

    private void addHiddenChats(LinearLayout linearLayout) {
        LinearLayout linearLayoutColumn = this.ui.column();
        this.hiddenChats = linearLayoutColumn;
        linearLayoutColumn.setTag("hidden_chats_list");
        this.ui.add(linearLayout, this.hiddenChats, 0);
        fillHiddenChats();
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void fillHiddenChats() {
        final LinearLayout linearLayout = this.hiddenChats;
        linearLayout.removeAllViews();
        int i = 0;
        final TextView textViewText = this.ui.text(this.text.get("hidden_chats_empty", new Object[0]), 13, this.ui.muted, false);
        textViewText.setTag("hidden_chats_empty");
        this.ui.add(linearLayout, textViewText, 8);
        List<String[]> listChosen = ChatHiding.chosen();
        textViewText.setVisibility(listChosen.isEmpty() ? 0 : 8);
        for (final String[] strArr : listChosen) {
            final LinearLayout linearLayoutRow = this.ui.row();
            if (this.ui.largeText) {
                linearLayoutRow.setOrientation(1);
            }
            String str = strArr[1].isEmpty() ? this.text.get("hidden_chats_unnamed", new Object[i]) : strArr[1];
            SettingsUi settingsUi = this.ui;
            int i2 = -1;
            linearLayoutRow.addView(settingsUi.text(str, 15, settingsUi.text, i), new LinearLayout.LayoutParams(this.ui.largeText ? -1 : i, -2, 1 ^ (this.ui.largeText ? 1 : 0)));
            Button button = this.ui.button(this.text.get("hidden_chats_unhide", new Object[i]));
            button.setTag("hidden_chats_unhide_" + strArr[i]);
            button.setContentDescription(this.text.get("hidden_chats_unhide", new Object[i]) + ", " + str);
            button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m48lambda$27$apphushmessengerextensionSettingsActivity(strArr, linearLayout, linearLayoutRow, textViewText, view);
                }
            });
            if (!this.ui.largeText) {
                i2 = -2;
            }
            linearLayoutRow.addView(button, new LinearLayout.LayoutParams(i2, -2));
            this.ui.add(linearLayout, linearLayoutRow, 8);
            i = 0;
        }
    }

    /* JADX INFO: renamed from: lambda$27$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m48lambda$27$apphushmessengerextensionSettingsActivity(String[] strArr, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, View view) {
        ChatHiding.unhide(strArr[0]);
        linearLayout.removeView(linearLayout2);
        if (ChatHiding.chosen().isEmpty()) {
            textView.setVisibility(0);
        }
        feedback(this.text.get("hidden_chats_shown", new Object[0]), 0);
    }

    void turnOn(String str) {
        Switch r2 = (Switch) getWindow().getDecorView().findViewWithTag(str);
        if (r2 == null || r2.isChecked()) {
            return;
        }
        r2.performClick();
    }

    RadioButton radio(String str, String str2) {
        RadioButton radioButton = new RadioButton(this);
        radioButton.setId(View.generateViewId());
        radioButton.setTag(str);
        radioButton.setText(str2);
        radioButton.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{this.ui.muted, this.ui.text}));
        radioButton.setTextSize(16.0f);
        radioButton.setMinHeight(this.ui.dp(48));
        radioButton.setPadding(this.ui.dp(8), this.ui.dp(8), this.ui.dp(8), this.ui.dp(8));
        radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_checked}, new int[0]}, new int[]{this.ui.outline, this.ui.accent, this.ui.muted}));
        radioButton.setBackground(this.ui.choice(8));
        return radioButton;
    }

    private void addBubbleModes(LinearLayout linearLayout) {
        RadioGroup radioGroup = new RadioGroup(this);
        radioGroup.setOrientation(1);
        String[] strArr = {"stock", "chat_heads", "native"};
        for (int i = 0; i < 3; i++) {
            final String str = strArr[i];
            RadioButton radioButtonRadio = radio("bubble_" + str, this.text.get("bubble_" + str, new Object[0]));
            radioButtonRadio.setChecked(str.equals(Settings.selectedBubbleMode()));
            radioButtonRadio.setEnabled(Settings.available("bubbles") || "stock".equals(str));
            radioButtonRadio.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda46
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m49lambda$28$apphushmessengerextensionSettingsActivity(str, view);
                }
            });
            radioGroup.addView(radioButtonRadio, new RadioGroup.LayoutParams(-1, -2));
            this.bubbleModes.add(radioButtonRadio);
        }
        this.ui.add(linearLayout, radioGroup, 8);
        if (Settings.available("bubbles")) {
            SettingsUi settingsUi = this.ui;
            settingsUi.add(linearLayout, settingsUi.text(this.text.get("bubble_help", new Object[0]), 13, this.ui.muted, false), 8);
        }
        Button button = this.ui.button(batteryLabel());
        this.batteryUse = button;
        button.setTag("bubble_battery");
        this.batteryUse.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda47
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m50lambda$29$apphushmessengerextensionSettingsActivity(view);
            }
        });
        this.ui.add(linearLayout, this.batteryUse, 8);
        if (Build.VERSION.SDK_INT >= 30) {
            Button button2 = this.ui.button(this.text.get("bubble_permissions", new Object[0]));
            button2.setTag("bubble_permissions");
            button2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda48
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m51lambda$30$apphushmessengerextensionSettingsActivity(view);
                }
            });
            this.ui.add(linearLayout, button2, 8);
        }
        Button button3 = this.ui.button(this.text.get("bubble_notifications", new Object[0]));
        button3.setTag("bubble_notifications");
        button3.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda49
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m52lambda$31$apphushmessengerextensionSettingsActivity(view);
            }
        });
        this.ui.add(linearLayout, button3, 8);
        if (Build.VERSION.SDK_INT >= 30) {
            Button button4 = this.ui.button(this.text.get("bubble_conversations", new Object[0]));
            button4.setTag("bubble_conversations");
            button4.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m53lambda$32$apphushmessengerextensionSettingsActivity(view);
                }
            });
            this.ui.add(linearLayout, button4, 8);
        }
    }

    /* JADX INFO: renamed from: lambda$28$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m49lambda$28$apphushmessengerextensionSettingsActivity(String str, View view) {
        Settings.preferences.edit().putBoolean("bubbles", !"stock".equals(str)).putBoolean("bubble_chat_heads", "chat_heads".equals(str)).apply();
        refreshChoices();
        SettingsText settingsText = this.text;
        feedback(settingsText.get("bubble_changed", new Object[]{settingsText.base("bubble_" + str)}), 0);
    }

    /* JADX INFO: renamed from: lambda$29$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m50lambda$29$apphushmessengerextensionSettingsActivity(View view) {
        openBatterySettings();
    }

    /* JADX INFO: renamed from: lambda$30$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m51lambda$30$apphushmessengerextensionSettingsActivity(View view) {
        openNotificationSettings("android.settings.APP_NOTIFICATION_BUBBLE_SETTINGS");
    }

    /* JADX INFO: renamed from: lambda$31$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m52lambda$31$apphushmessengerextensionSettingsActivity(View view) {
        openNotificationSettings("android.settings.APP_NOTIFICATION_SETTINGS");
    }

    /* JADX INFO: renamed from: lambda$32$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m53lambda$32$apphushmessengerextensionSettingsActivity(View view) {
        openNotificationSettings("android.settings.CONVERSATION_SETTINGS");
    }

    private void openNotificationSettings(String str) {
        Intent intent = new Intent(str);
        if (!"android.settings.CONVERSATION_SETTINGS".equals(str)) {
            intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        }
        intent.addFlags(268468224);
        try {
            if (getPackageManager().resolveActivity(intent, 0) == null) {
                throw new ActivityNotFoundException();
            }
            startActivity(intent);
        } catch (RuntimeException e) {
            feedback(this.text.get("bubble_settings_missing", new Object[0]), 1);
        }
    }

    private boolean unrestrictedBattery() {
        PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
        return powerManager != null && powerManager.isIgnoringBatteryOptimizations(getPackageName());
    }

    private String batteryLabel() {
        return this.text.get(unrestrictedBattery() ? "bubble_battery_on" : "bubble_battery_off", new Object[0]);
    }

    private void openBatterySettings() {
        String[] strArr;
        if (!unrestrictedBattery() && checkSelfPermission("android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS") == 0) {
            strArr = new String[]{"android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "android.settings.APPLICATION_DETAILS_SETTINGS"};
        } else {
            strArr = new String[]{"android.settings.APPLICATION_DETAILS_SETTINGS"};
        }
        for (String str : strArr) {
            Intent intent = new Intent(str, Uri.parse("package:" + getPackageName()));
            intent.addFlags(268468224);
            try {
                if (getPackageManager().resolveActivity(intent, 0) != null) {
                    startActivity(intent);
                    return;
                }
            } catch (RuntimeException e) {
            }
        }
        feedback(this.text.get("bubble_battery_missing", new Object[0]), 1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private LinearLayout controlRow(final String str, final String str2, String str3, boolean z) {
        String strWayReason;
        String str4;
        int i;
        int i2;
        final String str5;
        String str6 = str3;
        boolean zAvailable = Settings.available(str);
        if (!zAvailable) {
            SettingsText settingsText = this.text;
            if ("system_camera".equals(str)) {
                strWayReason = "camera_unsupported";
            } else if ("external_gallery".equals(str)) {
                strWayReason = "gallery_unsupported";
            } else if ("local_chat_search".equals(str)) {
                strWayReason = "local_search_unsupported";
            } else if ("call_recording".equals(str)) {
                strWayReason = "call_recording_unsupported";
            } else if ("call_captions".equals(str)) {
                strWayReason = "call_captions_unsupported";
            } else if (WAYS_IN.contains(str)) {
                strWayReason = wayReason(str);
            } else {
                strWayReason = (!"bubbles".equals(str) || Build.VERSION.SDK_INT < 30) ? "unavailable" : "bubble_unsupported";
            }
            str4 = settingsText.format(strWayReason, new Object[0]);
        } else {
            str4 = "";
        }
        LinearLayout linearLayoutRow = this.ui.row();
        LinearLayout linearLayoutColumn = this.ui.column();
        linearLayoutColumn.setImportantForAccessibility(4);
        SettingsUi.TitleLine titleLine = this.ui.titleLine();
        titleLine.setTag("title_line_" + str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        TextView textViewText = this.ui.text(this.text.display(str2), 15, this.ui.text, true);
        textViewText.setLineSpacing(0.0f, 1.0f);
        if (!zAvailable) {
            textViewText.setAlpha(0.38f);
        }
        NewRowDots newRowDots = this.dots;
        if (newRowDots != null && newRowDots.fresh(str)) {
            this.dots.mark(textViewText, str, this.ui.accent);
        }
        titleLine.addView(textViewText, new LinearLayout.LayoutParams(-2, -2));
        linearLayoutColumn.addView(titleLine, layoutParams);
        String strStudioSummary = this.text.studioSummary(str);
        if ("facebook_keep_profile".equals(str)) {
            strStudioSummary = this.text.isVietnamese() ? "Vẫn mở được trang cá nhân Facebook." : "Keep profile links available.";
        }
        if (strStudioSummary != null && !SettingsActivity$$ExternalSyntheticBackport2.m(strStudioSummary) && strStudioSummary.length() <= 90) {
            TextView textViewText2 = this.ui.text(this.text.display(strStudioSummary), 12, this.ui.muted, false);
            textViewText2.setMaxLines(2);
            textViewText2.setEllipsize(TextUtils.TruncateAt.END);
            this.ui.add(linearLayoutColumn, textViewText2, 3);
        }
        if (!SettingsActivity$$ExternalSyntheticBackport2.m(str3) && zAvailable) {
            if (EXPERIMENTAL.contains(str)) {
                str5 = this.text.get("experimental", new Object[0]) + "\n\n" + str6;
            } else {
                str5 = str6;
            }
            linearLayoutRow.setOnLongClickListener(new View.OnLongClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda30
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return this.f$0.m54lambda$33$apphushmessengerextensionSettingsActivity(str2, str5, view);
                }
            });
        }
        if (!zAvailable) {
            TextView textViewText3 = this.ui.text(this.text.display(str4), 13, this.ui.muted, false);
            textViewText3.setTag("unavailable_" + str);
            textViewText3.setLineSpacing(0.0f, 1.0f);
            this.ui.add(linearLayoutColumn, textViewText3, 4);
            str6 = str3.isEmpty() ? str4 : str6 + " " + str4;
        }
        if (z) {
            SettingsUi settingsUi = this.ui;
            TextView textViewText4 = settingsUi.text("", 12, settingsUi.muted, false);
            textViewText4.setTag("active_" + str);
            this.activityLabels.put(str, textViewText4);
            this.ui.add(linearLayoutColumn, textViewText4, 4);
        }
        linearLayoutRow.addView(linearLayoutColumn, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Switch r3 = this.ui.toggle(str, this.text.display(str2), this.text.display(str6), studioChoice(str));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.ui.dp(48), -2);
        layoutParams2.setMarginStart(this.ui.dp(10));
        linearLayoutRow.addView(r3, layoutParams2);
        this.switches.add(r3);
        if (z) {
            this.switchDescriptions.put(r3, r3.getContentDescription());
            refreshStatus(r3);
        }
        r3.setEnabled(zAvailable);
        r3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda31
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                this.f$0.m55lambda$34$apphushmessengerextensionSettingsActivity(r3, str, str2, compoundButton, z2);
            }
        });
        linearLayoutRow.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda32
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.lambda$37(r3, view);
            }
        });
        linearLayoutRow.setEnabled(zAvailable);
        linearLayoutRow.setFocusable(false);
        r3.setImportantForAccessibility(2);
        linearLayoutRow.setImportantForAccessibility(1);
        linearLayoutRow.setScreenReaderFocusable(true);
        linearLayoutRow.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: app.hushmessenger.extension.SettingsActivity.4
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Switch.class.getName());
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(r3.isChecked());
                accessibilityNodeInfo.setEnabled(r3.isEnabled());
                accessibilityNodeInfo.setContentDescription(r3.getContentDescription());
                if (Build.VERSION.SDK_INT >= 30) {
                    AccessibilityNodeInfo accessibilityNodeInfoCreateAccessibilityNodeInfo = r3.createAccessibilityNodeInfo();
                    accessibilityNodeInfo.setStateDescription(accessibilityNodeInfoCreateAccessibilityNodeInfo.getStateDescription());
                    accessibilityNodeInfoCreateAccessibilityNodeInfo.recycle();
                }
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName(Switch.class.getName());
                accessibilityEvent.setChecked(r3.isChecked());
                accessibilityEvent.setContentDescription(r3.getContentDescription());
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
                if (i3 != 16 || r3.isEnabled()) {
                    return super.performAccessibilityAction(view, i3, bundle);
                }
                return false;
            }
        });
        SettingsUi settingsUi2 = this.ui;
        LayerDrawable layerDrawableRowParts = settingsUi2.rowParts(settingsUi2.interactive(0, 0, 8), rowIcon(str), 0, false, 0);
        layerDrawableRowParts.setLayerSize(1, 0, 0);
        linearLayoutRow.setBackground(layerDrawableRowParts);
        SettingsUi settingsUi3 = this.ui;
        if (z) {
            i = 13;
        } else {
            i = 0;
        }
        int iDp = settingsUi3.dp(i);
        int iDp2 = this.ui.dp(4);
        SettingsUi settingsUi4 = this.ui;
        if (z) {
            i2 = 13;
        } else {
            i2 = 0;
        }
        linearLayoutRow.setPadding(iDp, iDp2, settingsUi4.dp(i2), this.ui.dp(4));
        linearLayoutRow.setMinimumHeight(this.ui.dp(52));
        return linearLayoutRow;
    }

    /* JADX INFO: renamed from: lambda$33$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ boolean m54lambda$33$apphushmessengerextensionSettingsActivity(String str, String str2, View view) {
        new AlertDialog.Builder(this).setTitle(this.text.display(str)).setMessage(this.text.display(str2)).setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).show();
        return true;
    }

    /* JADX INFO: renamed from: lambda$34$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m55lambda$34$apphushmessengerextensionSettingsActivity(Switch r3, String str, String str2, CompoundButton compoundButton, boolean z) {
        String str3;
        refreshStatus(r3);
        if (this.binding) {
            return;
        }
        if ("paused".equals(str) && !z && CrashGuard.isSafeMode() && !CrashGuard.clearSafeMode()) {
            refreshChoices();
            feedback(this.text.get("safe_mode_save_failed", new Object[0]), 1);
            return;
        }
        Settings.preferences.edit().putBoolean(str, z).apply();
        refreshChoices();
        if ("paused".equals(str)) {
            str3 = this.text.get(z ? "changes_paused" : "changes_resumed", new Object[0]);
        } else {
            str3 = this.text.get(z ? "choice_on" : "choice_off", new Object[]{str2});
        }
        feedback(str3, 0);
        if ("hide_drawer_icon".equals(str)) {
            applyDrawerIcon(this, z);
        }
        if ("share_story".equals(str) || "paused".equals(str)) {
            Settings.syncStoryShareTarget(this);
        }
        if ("hide_icon_shortcuts".equals(str) || (("hide_logo_press".equals(str) || "hide_drawer_icon".equals(str)) && Settings.preferences.getBoolean("hide_icon_shortcuts", false))) {
            HostScreens.refreshShortcuts(this, new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda52
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m56lambda$35$apphushmessengerextensionSettingsActivity();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$35$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m56lambda$35$apphushmessengerextensionSettingsActivity() {
        runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m57lambda$36$apphushmessengerextensionSettingsActivity();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$36$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m57lambda$36$apphushmessengerextensionSettingsActivity() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        refreshChoices();
    }

    static /* synthetic */ void lambda$37(Switch r0, View view) {
        if (r0.isEnabled()) {
            r0.toggle();
        }
    }

    private static String rowIcon(String str) {
        String str2;
        String str3;
        if (WAYS_IN.contains(str) || "hide_drawer_icon".equals(str) || "menu_log_out".equals(str)) {
            return SettingsIcons.forKey(str, sectionIcon("quick_access"));
        }
        if ("light".equals(str) || "material_you_black".equals(str) || "material_you_light".equals(str) || "material_you_light_grays".equals(str)) {
            return SettingsIcons.forKey(str, sectionIcon("appearance"));
        }
        if ("check_updates".equals(str)) {
            return SettingsIcons.forKey(str, sectionIcon("about"));
        }
        if ("facebook_keep_profile".equals(str)) {
            str2 = "facebook";
        } else if ("avatar_shape_rounded".equals(str)) {
            str2 = "avatar_shape";
        } else if ("system_camera_ask".equals(str)) {
            str2 = "system_camera";
        } else if ("story_seen_button".equals(str)) {
            str2 = "anonymous_stories";
        } else if ("call_captions_speak".equals(str) || "call_captions_duck".equals(str)) {
            str2 = "call_captions";
        } else if ("call_recording_notify".equals(str) || str.startsWith("call_recording_chat_")) {
            str2 = "call_recording";
        } else if ("save_view_once".equals(str)) {
            str2 = "allow_screenshot";
        } else if ("floating_menu".equals(str)) {
            str2 = "menu_blur";
        } else if ("hide_delivered".equals(str)) {
            str2 = "hide_read_receipts";
        } else if (Settings.KEEP_BADGES.containsValue(str)) {
            str2 = "tab_badges";
        } else if ("message_log_button".equals(str) || "message_log_menu_row".equals(str) || "message_log_chat_row".equals(str) || "message_log_save_expiring".equals(str) || "message_log_quiet_chats".equals(str)) {
            str2 = "message_log";
        } else if ("quiet_calls_chosen".equals(str) || str.startsWith("quiet_call_chat_")) {
            str2 = "quiet_calls";
        } else {
            str2 = "quiet_mode_daily".equals(str) ? "quiet_mode" : str;
        }
        for (String[] strArr : CONTROLS) {
            if (strArr[0].equals(str2)) {
                str3 = strArr[3];
                return SettingsIcons.forKey(str, sectionIcon(str3));
            }
        }
        str3 = "";
        return SettingsIcons.forKey(str, sectionIcon(str3));
    }

    private static String sectionIcon(String str) {
        switch (str.hashCode()) {
            case -1553295255:
                return !str.equals("tab_bar") ? "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAF8UlEQVR4AezcA3BkSRyA8dtgbQZnrs62bdvWWoWzzbVts7S2bQdnJovwf9/5bipd3T158zoz1V/Vr7wbP7QO8VWgfD6fz+fz+Xw+3w3IhpRTNm6AZb4sSECy4LOoISRgDeEz7BxIwM6Bz7AHIQF7ED7DXoME7DX4DBsGCdgw+AxbCgnYUvgM+wkClSMRWQuIGv+nz6hGEKgcQBIiq4YSiBr/t0/buRCorIOqvRA1/m+ftocgKhgHVbMgavzfCdoJmIeNeAtHIJrOwiIIVN6Fqt4QqCzC2YimI/AWNmIuTkGFqDK2Qv6jBNNwC1Kg62xMgxh4DKo6QwzMwHnQlYJbMK2M+8tWVIbzOkKgkoM3cBgiq4uBEAsXQdVtEAtDUQ+RHYY3kAOBSkc4rQl+gRgoxhTchGRcjxyIpQyoOgliKQc3IBk3YQqKIQZ+QRM4qy8kCt9DopCPSlBVA6Uhf0594aTTUQIJ0WroyoaEqASnI9QqYT4kJBvQCnUNX+Q6YjskJPNRCaF1LyTGijESFyLarsJESAjuRShVx94Y/0kPQ1ME1ckYC4mhvaheUcbq12IPxNJ2XIxYdVWUn9d6rIbzOYcjsB+igkI0RRKuwwQUQTS6ogZiXS30h2gcwGCcj99rYfB17McRiFkjIRofI7JMvIwsxbP0HQi7xxS/TBvRBvUR2ecQjZGISRcaPGN/izpQlYwbMQUlWIVjLYY8rkJXzMI25P1lG2ahK66yGCI4BdtRgBEGl7/6Bu8LpbgQgZaElRCNp2DaYagKXWnoil8hhn5FV6RBVx00hmnPQTRWIgmB9SREoxAtEVRV8DryIVHKx+uogqA6x/AF9EkE1lqIgTzcjfKWhkWQgCxCWkD3jQMQAysRWEsgFj5BCqLpJGRBApaFkxBNqegOsbAQgXUKciAW5iEdNqUhCxIjWUiDTelYALGQg5MRaGmYC7GQiwssrvmLIDG2yOKecAFyIRbmIg0xKQUfQywUohV0vQ4JyevQ1QqFEAsfIwUx7x7kQSx8qPkzz7cYGW2L5qj5l+Zoiw0QA/may+OHEAt5uAeh1gJbIIaGQFU3w7+kF5GsedF70fA3txtUDYEY2oIWcFJtjIMYeFP1houfISoowJUw7UoUQFTwM1RvzG9CDIxDbTivi8E86hMoq6shGq1gWyuIxtUoqycM5iq6oEI1G6Kk/g3uanDNT4ZtyQb3hK6qvyCICmajwrUGooJmUa5ma4NoawNRwSyUVVOICtbE46a6BiirzRA1+xucxYrpzaoBuvjb9KefqElFGWlHOWsh2mrpR03LLFk/8RLL/A8gVf9IHH+XoPpxdAlq4H6zR/A34aZxdBNuBlHBDlB8PYZenkCPofNgn+MXscf9i5jboYg3/FCE28G4QX4wzu1w9Od+ONrNhEwxuvgJGTdTkt/hCj8lWf5ORg7EwjIcniCT8vNcT8ovhFjohSoJtCwlBZ+4XJayEmJgPx5N4IVZdyPPxcKsJyEaRTgNib40saXhzflJF4tzH7H8La8F14tzq+IwmPaU6eJcF8vTcw2+qVdgNAqxCS0cLk8/FqtQgim4UfOiVwffmi9Pd7NB413FKYgdsFVxmbgfYXeHYpN5Fl5GJiL72HyDhrstSgdxDH7vEgzHQYhG95C2KNVAV8N72gRchyQ0RaH5FiW3m/SWYzPE0g5cglh1cZT7h/dgrZNNeg62qZZiRMADXE0xDCVxu03VwUbtUozFZeV8cBiJYqcbtRPgqIItaIcG0FUXrbDB/VEFiXdYx1boWu3+sI7EPa6mECmav8z8xD+uJpgDm25ADsSGZl9xBsRSDq53c2CT+yPL6mEoxMI1UHURxMJA1HV/ZJn7Q/vOwwyIgRc020jFwDScHZ+H9ql3Uc4N4NjKsw2GoT+FqncNhqXPCuDYynk4AQ5yf3DrFKga5/7g1sQ/ungzVK2L/dHF/vDuAsWQcRIO+MO7wzm+/ihEdqQ/vv639u6ABgAAAGFQ/9bm8IMiCBzuKUwkPmisRG6oDJOZJzpbAACAAbYY7yMCwyTgAAAAAElFTkSuQmCC" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAA0ElEQVR42u3bQQqCQBSA4bfxMh12wI7TOewisxZKF1Kk1iZinn3/27p4HygEzURIkiTp0SlKXKPGrbGp01Zl2u5tXZxjbG715xmnDbv99S9NL7/MZY/Qp1h/nn773R/TAMatb6GkWX+esgYMqQDDGlBTAeoa8PpIa33cDwAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAADgq4Bf/5UNAAAAAAAAANASwK9RgKMD0h98TX/0OP3h7/TH79NfgDjAFZT0l4CWbyHxNSxJkqT/6g503lzSonWPvAAAAABJRU5ErkJggg==";
            case -1304725514:
                return !str.equals("quick_access") ? "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAF8UlEQVR4AezcA3BkSRyA8dtgbQZnrs62bdvWWoWzzbVts7S2bQdnJovwf9/5bipd3T158zoz1V/Vr7wbP7QO8VWgfD6fz+fz+Xw+3w3IhpRTNm6AZb4sSECy4LOoISRgDeEz7BxIwM6Bz7AHIQF7ED7DXoME7DX4DBsGCdgw+AxbCgnYUvgM+wkClSMRWQuIGv+nz6hGEKgcQBIiq4YSiBr/t0/buRCorIOqvRA1/m+ftocgKhgHVbMgavzfCdoJmIeNeAtHIJrOwiIIVN6Fqt4QqCzC2YimI/AWNmIuTkGFqDK2Qv6jBNNwC1Kg62xMgxh4DKo6QwzMwHnQlYJbMK2M+8tWVIbzOkKgkoM3cBgiq4uBEAsXQdVtEAtDUQ+RHYY3kAOBSkc4rQl+gRgoxhTchGRcjxyIpQyoOgliKQc3IBk3YQqKIQZ+QRM4qy8kCt9DopCPSlBVA6Uhf0594aTTUQIJ0WroyoaEqASnI9QqYT4kJBvQCnUNX+Q6YjskJPNRCaF1LyTGijESFyLarsJESAjuRShVx94Y/0kPQ1ME1ckYC4mhvaheUcbq12IPxNJ2XIxYdVWUn9d6rIbzOYcjsB+igkI0RRKuwwQUQTS6ogZiXS30h2gcwGCcj99rYfB17McRiFkjIRofI7JMvIwsxbP0HQi7xxS/TBvRBvUR2ecQjZGISRcaPGN/izpQlYwbMQUlWIVjLYY8rkJXzMI25P1lG2ahK66yGCI4BdtRgBEGl7/6Bu8LpbgQgZaElRCNp2DaYagKXWnoil8hhn5FV6RBVx00hmnPQTRWIgmB9SREoxAtEVRV8DryIVHKx+uogqA6x/AF9EkE1lqIgTzcjfKWhkWQgCxCWkD3jQMQAysRWEsgFj5BCqLpJGRBApaFkxBNqegOsbAQgXUKciAW5iEdNqUhCxIjWUiDTelYALGQg5MRaGmYC7GQiwssrvmLIDG2yOKecAFyIRbmIg0xKQUfQywUohV0vQ4JyevQ1QqFEAsfIwUx7x7kQSx8qPkzz7cYGW2L5qj5l+Zoiw0QA/may+OHEAt5uAeh1gJbIIaGQFU3w7+kF5GsedF70fA3txtUDYEY2oIWcFJtjIMYeFP1houfISoowJUw7UoUQFTwM1RvzG9CDIxDbTivi8E86hMoq6shGq1gWyuIxtUoqycM5iq6oEI1G6Kk/g3uanDNT4ZtyQb3hK6qvyCICmajwrUGooJmUa5ma4NoawNRwSyUVVOICtbE46a6BiirzRA1+xucxYrpzaoBuvjb9KefqElFGWlHOWsh2mrpR03LLFk/8RLL/A8gVf9IHH+XoPpxdAlq4H6zR/A34aZxdBNuBlHBDlB8PYZenkCPofNgn+MXscf9i5jboYg3/FCE28G4QX4wzu1w9Od+ONrNhEwxuvgJGTdTkt/hCj8lWf5ORg7EwjIcniCT8vNcT8ovhFjohSoJtCwlBZ+4XJayEmJgPx5N4IVZdyPPxcKsJyEaRTgNib40saXhzflJF4tzH7H8La8F14tzq+IwmPaU6eJcF8vTcw2+qVdgNAqxCS0cLk8/FqtQgim4UfOiVwffmi9Pd7NB413FKYgdsFVxmbgfYXeHYpN5Fl5GJiL72HyDhrstSgdxDH7vEgzHQYhG95C2KNVAV8N72gRchyQ0RaH5FiW3m/SWYzPE0g5cglh1cZT7h/dgrZNNeg62qZZiRMADXE0xDCVxu03VwUbtUozFZeV8cBiJYqcbtRPgqIItaIcG0FUXrbDB/VEFiXdYx1boWu3+sI7EPa6mECmav8z8xD+uJpgDm25ADsSGZl9xBsRSDq53c2CT+yPL6mEoxMI1UHURxMJA1HV/ZJn7Q/vOwwyIgRc020jFwDScHZ+H9ql3Uc4N4NjKsw2GoT+FqncNhqXPCuDYynk4AQ5yf3DrFKga5/7g1sQ/ungzVK2L/dHF/vDuAsWQcRIO+MO7wzm+/ihEdqQ/vv639u6ABgAAAGFQ/9bm8IMiCBzuKUwkPmisRG6oDJOZJzpbAACAAbYY7yMCwyTgAAAAAElFTkSuQmCC" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAABZUlEQVR4Ae3dAWZDURQG4UKDLqUByDoTrWyjXUDJLpJtBClAaA/wABXIqHzDD8DLDJfAvU8AAAAAAADADaxnu9lp9j37ufP+ovmeO7Ca7WfX+/9IAVazQyddgH0nXIB1e+wIsGuFC3BshQtwCWULEHxAwWZ2FuAfyBcgkC9AIV+AXr4AvfyzAK38jQCl/EGAUL4AoXwBQvkChPIFCOULEMoXIJQvQChfgFC+AKF8AUL5AoTyBajkB3QByO8DkN8HIL8P0MsXoJcvQC9fgF6+AL18f8QC+QIk8gXo5QvQyxegly9AL1+AXr4AvXwBevkC9PIF+GzlC/AyO2TyBVgiZPIFWCJk8gVYIlTyBVgifATyBWgRoEcAAQQQQAABBBBAAAEEEEAAAW6/uNUu7dXFdmwv77Ztd329XWev3QMO9jYbiidM7Gv2PBuCR3we/Nh5L+T3z1h1u8xOs+0tZz4AAAAAAADwC/GfGG4UuEtlAAAAAElFTkSuQmCC";
            case -314498168:
                return !str.equals("privacy") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAEJklEQVR42u2bOyx0QRiGX9fErksiIqwIidhQKESjEYkICQVx6RZZQWULhYLaFkuoXBKhUKyGUi8KJAohROISCgWJ7IYo3J2/8PP7Z8bunHNmZlcy77S+d+ZZ33fO3A6gpaUlS0nowDa20YGk3zf4TAzhAsbfdoEhZP6ewRdhCndfg/9sd5hCUfwPvhoreKEG/9lesILq+M54g6PFYVX8n/E8LY6qgp3xPC0OqiJyxvO0mFUFb8aHEY6/quDN+DP44IQTPpzFT1XwZvwGWpH4FZWIVmzEvir4Mv4Zy6hixldhGc+xqQr+jB9HQUSnAoyrrgrejD+FD04uRyd8OFVTFdYynkcKqoI344M/ZDyPqhCUVxU8GR+IkvE8KkCAqyoEA5xikDPj+apiMGpVCATYQIvJjOeripaIVSEEwF7G26sK2wBhBOBSMlVxMavCNoBD6WTRIR5AtTSAXYNYx2sADaABNIAG0C8yDaABNIAG0ADW+38iDFKUDiCFiH4yD0Auq7OUAmRRWwqmdUlYuJQCuIjoS/MAx4RFmVKAMiL62DzAFmHRoBSggYjeMg8QJCz6lQL0E9FB8wBjhIVfKYCfiB4zD9BHWKwpBVgjovvMA9QQFtdKAa6J6BrzAE7qfKZQGUAhdUZj6Sxij7DxKAPwELF71mYj87aeBHYAyCfgvDWALsLmxtS5jHWARNwQsV3WAHLwShjVKgGoJSJfkWN1SrtJWC0qAVgkIjetz8lHqGNnh3QAB3W0PmIdoBTvhFmvdIBeIu4dpXbWReTB5yESpAIk4JA61LWlbmogzVIBmqm4bnsADtxSF2FkApCXem7tn45OUEPplAbQSUVN2N8dyMcDdRcuVQpAKnW37gH5IjY4ZqjBjEoBGKViZsTs0BThkTB+RLlwgHJGL8IuAAao4WwJvueZRK3BDQTE2WfgirL3CwXwU/5XyBDZgZfq4A1Nwtyb8Eb5e8XuVCZgneoiBLcQbzdClPc69xufW8WM+4vnyLPtm4dzxl3FYhn7xV7GPapdmzc7M7HLcPVCklYZne0g27JfNnYYjquQpnQcMDrcR64lt1zsM9wOkA6JKmEUnIFzVJh2qmDkvoEQSiBZ9dTRhwED92gz5dKGe4bLE+qhQO3UYv9j5TTNOfV1YJpa6X0s3tuhSN2MF8/HLn70O87V1MnD54uxGwo1wPwvGHjHUoSzHBeWmL+9gVcMQLHaqHXCv3rwM55LufAz8/5j3t+GGKgmwq3zB8x+ezJVYPZHXANhK3vPYuRmPsm/vyGGMRz1b9yIodKwYOtDuAWkIebyMF9u0VvI5Ia9ROVSG+LRW9DiBESaGnHEPfgjNCIOlQgPx+dVp/BI+P5DmJLRw5wif069e5CMX6BKzBHrtzvMoRK/SimowyROcIJJ1Jm+rKOlpcWpP4rhHG+MsY+fAAAAAElFTkSuQmCC";
            case 92611469:
                return !str.equals("about") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAADYklEQVR42u2bPUgrQRSFPwujr4usqCBIKquQQqxNJRYGtBSblGkUUiikNfZBtE1lraQVW2tFVKyUWKiFgj/YCKJ5xSIvzM66u7Ozu07enqnvnXPm987MHUiRIkWKFCn0wWKOVbY54JI293TocE+bSw7YZpU5rN9JfJASDU7p+CinNCgx+HvIF2ny6ot6d3mlSTFp6hkqXAWm3l2uqJBJatBUuQtF/rvcUY1/QM1zrYX8d7lmPj7yE7S0kv8uLSbioL/AcyT0O3R4ZiFa8v1seZJ4ZJ86S0yRYwyAMXJMsUSdfR497bfoj4r+EEc/Vn3MOgVPLwXWOf7RzxFDUdAf58K1yjca5AN5y9PgzdXfBeO66U9y41LZC5uK4YHFJi8uXm+Y1Nv6bvR3GQnleYRdVwnaemGIc2kVbU2hQJG21P+5nrmQcZm6LbLaejjrsrMc6QgzZAvnFzXti0SNL+miGhKLErcflCNZpst8SJpqMYzLCZ4k9KPbLRckEp7CBBgtSYuUiRJlSY+3VJ3NS8ZkjahRk9SqFKn+kQTMQdpCtA3T79f8CS6gKln3s7EIyEr2hWpQ+gPcOkZ/sG1LXQAUHTPhloFgAiqSoIHYBCAJMCpBzPscR/UXRmMVMOoI867o828+46i+HngOhRMAdYeHGf/GTUe8b8UuwHKcF5r+F1Cx+xoKy3BYAdBwDGOfi2nJUXmeJJB38CipKT8hKZyojQTxinYtMQFrjmthHxjmUzArJCagIDD5ZNjbaFYwegiy/mpGHw8Cm1lvoxXBZI8ksSewWfE22RFMNhIVsCGw2fE2ORRMlhMVsCywOfQ2ORNMphWrDr+RAUwLXs68TcRYPJeogJzjTOIJ8f7YSlSA5bj79sS7YJJJVEBG8PL+HwgwfggZP4mNX0Z1bWR6BChsZLpCCT0CFEIJXcGcHgEKwZyucFqHAKVwWteBRocApQONriOlDgFKR0pdh3odAhQP9XquVcILUL5WMf5iy/irxR643DX+et34B44eeGIy/pGvB55ZjX/olreFUakGPZDsYXy6DRif8NQDKWfGJ/2B8WmXYHziq90LRqce23PB6ORvMD793obRHyBsGP4FxYbRn4BsGP4Ny4bRH+H+weCviN0DyuDPoN0w9jtuihQpUqQwE38BFLIIFedPsw0AAAAASUVORK5CYII=";
            case 94425557:
                return !str.equals("calls") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAA80lEQVR42u3cMQ6CQBCF4VfITWjknFYWa+AwFtzBDq7gAbbETdaKxFYzM3H1f9PD+5KlY1YihLyXQUmrsqrx3HXTSb1v+U6Tinn119l01sGv/uxafp+rF2EMqV9VdfE5+yUM8NDRHpDC6ldVJXvAEgpY7AE5FJDtATV4AAAAAADAdwNaez4AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAACAz17An7sAAAAA8F+A5hfhml9FbH4ZNHIdt2iQQ+IWoke5JGolfVYneRG8LwUomvzq79+Cz7UMWauSz9kn5JfzBBu5Pau/JVJ2AAAAAElFTkSuQmCC";
            case 100344454:
                return !str.equals("inbox") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgBAMAAAAQtmoLAAAAHlBMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAC3KG9qAAAACnRSTlMAG6Xm/+zlDMR/UZ8JmgAAAMhJREFUeAHt07ENg1AMRdFHhdLRMAFMwAjIQnLJDgzBAAzgIgOnpPj5lm5HlH/7o1dY1nNqdZNVWwaVjZa0q2zOwKqyIwObyiztd4C+9izQwP0ZANhOwUrBRoH9DWiggf6ysgycxkB/QXAaBNWBrQKqrRTsECxDHbhqVUBA4IIgIHBBEBC4IAgIPD9gCQICFwQBgQuCgMAFQTBwd1AwUzBS0E0EJL0peN2ATYhOiE6ITohOiE6ITohOiE6ITohOiE6ITohO6DG1PpbhgjVDME0HAAAAAElFTkSuQmCC";
            case 110327241:
                return !str.equals("theme") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAE7ElEQVR4Ae3dA5TtSBCA4Yex1rZt27Zt27Zt27Zt27aebdf+a2915nZSPZP6z/kOZ5KrE3TUwfM8z/M8z/M8L7HGwYrYHefiYXyAr9AF8que+OpXz+JyHIINMSu8wGqxKk7Hm5BI+uAeHIjZ4P2txXEJ+kIK8BGOKfuXUY3t8AnE0FNYG51QimqwO76FJORLbI/OaLetiE8hCfsAq6NdNSluhbQhj2BKtPlWRS9IG9QP26FNVoVTMAZSgZ64A8diY8yLqTExfms8TI05sBb2wfl4E6MhFboLzWgzteApSCu9gQMwJyqtCcvjAnwPaaX3MR2Sb2K8BcloIM7E7MizJXAThkMy6oUlkWzT4otWLGePw3gGP5QTMRiSwSAsk+YvP/uHfy0mTOB1X4iRkECDsRySqSXjYucrLIWUWgDvZfwS5od5VXgy4xbF2AkPj5ycYcvte0wK006BBBiDg9EWWg8DIAFeRT1MWi3w1zISWwWMEe2BlzDwVy9hD9RAL+705kA3SICzrYYXegV++Gsp05pMWYe8hcmgF3d6M+E7iGK0xTrt1sDFjvrLD1yBv4UaUKHTmx49A0dTm4oc1RRN4DJ/d0ig3fOantLiGApRHIPcq8WnQVs7Yb0MCfRyntNT2iZwb34i5Nrugdv5YyOkAZBAA/KentIdEMV5eW8nfxOw3F8K1O6+gPEDtoyGYnzk0nZBwwtKqS+ClHaGKA5A9DoGHEDvpy8D018JK1XhQ2W6n6EjorY4RHEs9NLfDNXaDKJYClG7JGALYDzopb4jplcTsC44BdGqCzhp6kxopT8UEd4JyufxbuwxH1HMjjI1X8DW4OSI0unKzN5E2eqILsrnshYipJ8ouz/K2LXK53IYKm68gFM75kQZ20/5XG5ExS2vzKQHOmZfCdoX4fWupHw2r6HidlNmcrvBZmCUIrzeGdQdsgidpw3BRtgRMinC651Q+Z/uqLhHlJlsGmEowKQIr7dWHZiL0DvKTOaPMBhmUoTX26z8/TBU3JfKTKaOMBxsUoTXO6N6YnGEtOOh45X4C1i6iJXwMGUmNSVeBO2q/P2DFl9AmVbCDyl/f5bBIqg0m6EtAT/ODS1WwmXZEds5YDR0QovN0DIMRTSiS1HrN31HrHwdDlHsCip4KKIELRRwltxAjAsqcDCuBE2OLhDF6dCLPxzdrpsM7wTurE2CWPkBGVoIXSAB9kOk/JBkI47AUEiA11GFCvOD8k3YBV0yXm47HTLmp6U0YXosjV3wCIZBMhiFNaBkcGKWQXXYHDfjCwyG5GgMtoOSwamJBm2J7yAFGal8+AYn59pUjcsgBeqvLHYMT08vvishBXpDX+FaXqBRbDtACjIA+6EKevaXKOVeE7pDcjYIZ2Bi6KV/kV60doHk6CXsGnNgLb3LVCMMlUfQBZ/hAZyFjTAB7It/oXbUeivzvwETwj77WxVErw5jlG30RqSfxc06IlQXMN8WGJTq7Wri11e9ar0EWd6w6aGAea4Bm0pwy7JdIIpP0Rk55DftawjcEVsPOeW3rdwSorgGOeY3br1OXwzlmd+6eEp92nnmN++e3O46BL99/WS4X5nGxzDMH+BwPQzzR5hsAM/oIT6foRqe0WOs1oFn9CC3U+EZPcrwFJun4/nDPD/zxU6xj7MdiE9xHTZIfYXreZ7neZ7neZ73IymM+YmaEsR7AAAAAElFTkSuQmCC";
            case 281348833:
                return !str.equals("links_bubbles") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAABtElEQVR42u2Zsa3CMBCGfxANEqSAkhoxQnaAHjaAFTIBTJBMkQ5YBDYABAUMkM6veHp6ku1gJ7ES2fq/tDnf/U58d7YBQgghhBBCCCGEEEIIId/oIUaCHBc8IYyPjNniiQtyJIjRcx/8DAfcLYJoIuD/ueOAmbvgJ0hRVAqgqQABgQIpJi7CX+NT2bkLAQICH6ybBT9AVsuxKwECAhkGdcMf4ljbrTsBAkcM683+qYFTlwIETnW+QtbIpVsBAlnV8DelCS7DCnOMnCfqEeZYIStN1psqg03x1gzxwrb+gqrw627x0nh/Y2o/SKoZ4IyotZof4ayJILWvuoXmH+y32rb0NWuwsK3Oe83stxv+rwT1K+ztDG9KkxWhCyKlabzZTGSs6N511v/ulFhis1EimTxayDzlGekhRZOYjfKKa184Lnjf82FuFnCVTJadClhKb1/NAuQStuhUwEIpZ0bkGjDuVMBYqQXhC/D+F/J+EXufRr0vZN63Et43c9630wFsaLzfUgawqff+WCWAg60Ajha9P9wN4Hg9gAuOIK6YArjk+8Pra1ZCCCGEEEIIIYQQQggJiR91HB+z9D1EwwAAAABJRU5ErkJggg==";
            case 512003286:
                return !str.equals("photos_videos") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAAB20lEQVR42u3aPU7DQBAF4NcE4nAD6CgQ5AgIWo6AhARpEaLnGJaSjp+QGo6QA4DoiHCuADQ0hibI0tIQlCxrOYrXO2PpzZTrbPaLPOuNPACDwWAwGMtEGzHGSGEqzhRjxGj7XXwDPWSVL302M/TQ8Lf8YdDFT3Poi9AVWb6BQdfPvZ+JATIftRCLLd/AIC4PSEQBSXlAKgpIywPsKasO799HAAEEEEBAqQ8QQAABBBBAAAEEEEAAAQQQQIACwCGadQYcIMOgvoBNfMDA4FwvIEKUO7aG0e/nv7GvFdDHTe7Y3cwM79jQCDiBgcGxc+zCmuMJq9oAO/iCgcEntp3Fa8/S1wWI8PI3PrK2ymnx2nmmCdCfu+LKWbx2TrCnBdD5d82Rs3jtfHMWc3DA9O6ff7e45SxeOx8dxRwY0Mp5j/yMprN47byWBtzmLu0+p3jtPJUEdDy8yp5gVwrQdtz9y+Qr1iUALY9dFA9YCQ8YeO2JuOQ/MgIIqAqgvuGpCKC+5awIoL7prwigvu2yuGiUN74WA5S3Hi+ybalu/l5031Xbfh/6QSX/5COAAAIIIEDPed/DD5bUHRDXHSB53vdUc926A6TO+x53vfDn/Qq27VDn/do/dxgMBoMhGT+c28Nh2E5H9AAAAABJRU5ErkJggg==";
            case 1270488759:
                return !str.equals("tracking") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAADdklEQVR42u2aOUhcURiFPwUFiYOC4IyKVhpJGitNQrAUFSHRchqNg40oWigJWKQSl5CAlZVbksrWlSxopyEhNhJcZlKJgguiDimU0ZfCde6b60wGYf5L3rnl/4pzZu499/z/e+DAgQMHDhwkHvm0MIWfIEH8TNFCvjnk8xgihKWsEEPkmUC/lqCN/OUKUiudfjunWvoWFqe0y/71b6d/LqFW7t4/ikrfwuJI6lkYiom+hcWQTOMMxSwgJNFUW200N/DiwYOXDVutVZ6AGRv9rKtalk3CjDwBqwpFb1jVq1RX5QlQHSg3rJprcyJx2DddwJLpW8joQ1zIRAS3N8RG0+nlOOYrTNxFVs/mP5IXFCVKWYiDvJAw52Y4hugsNE6n0MGBht6u/IamyhYaLtcx/bioZE9uS1nIpJbcNEUXT+UwGMGXEt7Uu+jT2uUa1bburJkJAlLGKkk0sKUhf0gnKbInDWUsao/kCG7Z5N2MaH1lkTLZ5FPo5FBDfosGkqTMLgNM0GxziGrWtHbZh0ve7PKYQXIunihiWmuXkxTKnV3uUYmLfq1drlIlf3a5q6kc0JF4u6yNO4ANS7DLWGeX6lqg1LTZ5fXapN7E2eWlL/WSburs0mIi0Xb5n88ul0yfXe6bLuCP6Vvot+mzy8/yBBhvo/FcZAnO/XcRJRLeed1FmPsmp/eNN06fMYpHhoT4G5pDXpIq41+I1lK+0baU69TIOAvRmvr7tlvjes1SLMNUo41ValjXSDjhLRkYgFReaX1rGx/JJojI4T1nGhE/eIIReMx3rb1+UFKtUCThY1v71qVLhr1GQwbvONGICPDc9nw2L+hhlFG6aZIyhC/mk9Zev/Dg6rlHzCon54w5ymWIeEZAa68DZJJ2S2gcl5FuU+nS3ua7/Lo1qixTICXZfowrFlosy+kxnvIzLgnjcpwpmSZ24pBQLsleMxnQ2qtuzUu7Ix7yNQLNfdoooYQ22/d0p1Lao5voVkju3Hg3n2/baI3yBLxWKPrCqj6l2iNPwLBCMdzvC5TqmDwBYwrFbCUZiRfQo1CsC6vWyd9CjQpFP/euavfwyz/EHtvAZoUK0kijghUTbBTmI34hGjLhIjtHuZlR4ibGTQtzKlwsmxSnI6EgigQxDc1t/8K49JYyluM8J7epjxVumuiWNlZx4MCBAwfS8ReIFk/qEooZkAAAAABJRU5ErkJggg==";
            case 1272354024:
                return !str.equals("notifications") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAACiklEQVR42u2bP2sUQRyGnxBzRTrRJoRYJCqSgJCz8QOogXQW4bS6QiyTFGojyjZGsfAg+QJnLxIUJBAtFJGksAhyhxIbQYJEC8lGU8jFsZCDODu73P6b3ZHfO/W88zx3O3d7yxxIJBKJRCL5H1NhjjV22WWNOSqu4Q+zgTowNhh269X/F/+vgkPvwmwAX6GYdUdg3Siw7o6AbxTw3RFQIUME7GQ0VGC07OhjLLAZiq9QbHKXsXLCV3kSiX5wPOVMueCP0OwZvjsecrQs+OfYjo2vUHzlfBnwr9FJhK9Q7HOjaPx7ieG7436R+DdT4ysUt4rCnwlF2qZJnSpDAAxRpU4zYqfUisA/zo4Rpk0t5Ma5Qo22cc4OJ2zj9/HSALLHPP2R8/qZZ88wc8W2QN0A8a3Hr6fTfDbMnrb7i+tTAOALEz3PP2aY/54BewJXA8v/ZDxWwynDDrpiT+BdBj8XLwc63tjCPxtY+gV9CXqeaS2/OWlH4EFAoJqoZ4J9reeOHYGP2rKvEjcta00fbOCPBF7/i4m7pgMX0eH8BS5pi/5I8fF3iO9a24X8BRa0JZ+nantk/8ZOv25vp2q7rrU9zl/grbbkVKq2Ka3tdf4CW9qSk6naJrW2lv3HhiOZfqZt5S/wS1tyMFXbYOCG3Ppjw7L1iYAIiIAIiIAIiIAIiIAIiIAIiIAI5BMvdwHPLn72AjkqeLkcYlK2FLycTmEpOwpeJocK4gzPbfxMFYrBz0yhOPyMFFTBQwREoGgBiUQSL37klnTgTxCtSIFW+QUakQKN8guMR5yl7sQ8WVdQFkMFFt3YxgOsGvFXbR6sTKuwpF1IHZbcwe/uhQZtfHzaNNy49iUSiUTiXv4AyhdKnD9iI5AAAAAASUVORK5CYII=";
            case 1469953104:
                return !str.equals("conversations") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAQAAABIkb+zAAABJklEQVR42u3ZsU3DUBhF4dMgUVjZgEkyQHagzwh0KG6ZKxgmoKBgjJQI0yFE4vjFDf9Vzn0LfKew5SeDc84555z7/2144cAbT9wm8neMP+eZLo3f/+KPjAxZCX/5YQmn+EEJU/yQhHP8gIQ5fvGEdQO/eMLD9STsuUlPeKxDXi1KeK/z5vngbkHCoQp/ZFyU8FqHvyThi00l/uUJu2r8yxL6ivz2hLL8toTS/PmE8vzzCRH86YQY/umEdVX+wJbPpoSi/A64r5/Qz1xMiifM8QG2E8/CKoPfMWR9NMiXL1++fPny5cuXL1++fPny5cuXL19+Bp90Pul80vnHAWH844Aw/nRACH8qIIZP80/qonzS+aTzSeeTziedTzqfdL5zzjnn3DXsGy14sPZOWXqBAAAAAElFTkSuQmCC";
            case 1531715286:
                return !str.equals("stickers") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAAFFUlEQVR4Ae3bA5DlShSA4bdj1dpW4dm2bdu2bdu2zbVt27Yx5nl/Va2RnEw6uUj/VV95PLdzupO7i6FsNpvNZrPZbDabzWaz2Wy2mjgTb6IDpmIpZIP5mIZ/8ArORC6CKhdn4hX8g2mYD9lgKaaiA97EmaiJhCoNF6IDyiAelaA7LkIG/JaBi9AdJRCPytABFyINcVsKbsQsiCFL8SCy4LUsPIilEENm4UakIK46AKMgAVmAi6HtYiyABGQUDkBcdD/KICH4HfWws+rhd0gIynB/rNf6byEhm4PdsW27Yw4kZN8iLRa//P8gMbIOx2Bjx2AdJEb+C/OPUAPfQmKsAIduUACJsW9RI5w13/ta2QcP4Bi0Rg4y0BqH4UF0RjnEgzUbiAfl6IIHcRhaIwM5aI1j8AD6VOPadn8Y006ph3n+LdSHtiZ4Aqshhq3BE2gCbfXxlof9Q2mQ01GKh1GzL1qgutXDR6iCGPAx6qG6tUBfDyNqCox3o4cfNg0mOgdrfV6szzU4eHwMUbgxiKlnluqXb749sQLi0SrsDdNp/gizTE9FFyqXnXQE0b5YD1EqCHAtTlcuRxfCWB0gDorRAkF2NUTpRgRZCxRDHHSAkWopxrG3EEb/Qlx0RRi9pRi/a8F3Zyq+UAOE0d6KyehghFEDxT/mmfDdaxAHfRBmN+PpnbgDYdYH4uA1+K6jYvcXrfSnAh3hu2kQB0cgqh0BcTANvlsJcdAeUa09xMFK+K4U4iAPUS3P9WzIQG7zbhaiWpbr/shAyyAOmiCqNYE4WAbfTYc4OAhR7SCIg+nwXVeIg1sQ1W4JY1f+JsTBd4hq30EcvBnGIdhqpCNqpSvu3F0N3zVXnL+chqh1GsRBFZrDSOMhDjojanWGOBgPYz2v+Gvvhqi0m2JVeB7GaoNKiIO/EJX+gjioRBsYrQfExeFI9g6HuOgB450CcTEW6Uk++YyFuDgZgTQU4uIJJGtPQFwMRWCdDHFRgn2QbO2DksD/+xX9B3ExDXlJduw8TfmUdOC1QRHExY9Iln6EuChCG4TSYxCFB5DoPQBReBShlYrBEBcVOAWJ2imogLgYhNRY3A/NVz4guzcSrb2V77rJRzvEpCsgCovQColSKyyCKFyOmPYBRGEy6iPeq4/JEIX3EfMyMBiiMBK1EK/VwkiIwiBkIC5qhDkQhQHIQbyVgwEQhTloiLhqD6yFKPRCNuKlbPSCKKzF7ojLTkQpRKEnsuPkl98TolCKExDXXYpKiEIP5MR42ekBUajExUiIboco9UVejM53+kKUbkVC9SREaRBqhTztDIIoPY6E7AWI0gjUD2nOHwFRehYJ3esQpUloiqBqikkQpVeQFL0FUZqFtjBdW8yCKL2OpOo1iNIiw7P27lgEUXoJSdmLEKVVOBR+OxSrIrPmK3oKolSAk33ewy6AKD2KSHQvqjzsPi+F1y71sCuvwh2IVDd62DFX4i5ou8vD567ANYhkl6AMovSi4etMKS5ApDsNhRClz5GKbUvF5x6vLyeCbEdgLUTpn21OUrPxj8cJ6xDYtmgfLIUo9UftDfqb2WPY2nncrY7dQJSmoRVsDjXGOIhhI9AANkW10B9iSE/kweahLPwD8ekXZMBWjVLxBaSa3kcKfGZ7CQLE6i6WTXu8UIEbEEC2i10O2IpxDgLMdhzW7+SBqaNgC6F9sQSywWLsBVuItcMMTEcb2GJQQyAxstlsNpvNZrPZbDabzfY/eZ7SAqnSkNcAAAAASUVORK5CYII=";
            case 1619890662:
                return !str.equals("chat_menu") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgBAMAAAAQtmoLAAAAHlBMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAC3KG9qAAAACnRSTlMAG6Xm/+zlDMR/UZ8JmgAAAMhJREFUeAHt07ENg1AMRdFHhdLRMAFMwAjIQnLJDgzBAAzgIgOnpPj5lm5HlH/7o1dY1nNqdZNVWwaVjZa0q2zOwKqyIwObyiztd4C+9izQwP0ZANhOwUrBRoH9DWiggf6ysgycxkB/QXAaBNWBrQKqrRTsECxDHbhqVUBA4IIgIHBBEBC4IAgIPD9gCQICFwQBgQuCgMAFQTBwd1AwUzBS0E0EJL0peN2ATYhOiE6ITohOiE6ITohOiE6ITohOiE6ITohO6DG1PpbhgjVDME0HAAAAAElFTkSuQmCC";
            case 1796717668:
                return !str.equals("appearance") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACyElEQVR4AezYA6wdARBG4dq2bYS1bbsNarsNyri2giKobSMo4qS2bZvT06h699+9ydtwTvLFWs9OEs/zPM/zPM/zvIjLisYYi2XYjwu4ibcwGB7gJi5gPxZiOJoiO+LIa4BFuARLJKcwF62QBp4oI3rhEL7DEtlrLEddBOSVxBJ8gEXgGgYiFTxRdszGJ1gE7mMU0sATFcE6WESuoyUC8lriLiwi21AInigzVsEi8hJtEZA3CJ9gEZmPlPBEVfEEFpFjyAqRVwo3YBE5h/wQeXlxERbCV7yFxeEWSkHkFcBNWAiTsQXxXoT8EHnF8TDkpFMAzXEdFtJZZIXIq4nPsAD7/hhr98b5YU4FkdcfFkIb/CoZpsU1ogbmrYIFuPzPrN8DX2EBfqAdRF6WkGuLkfizHiHX4S9QCCKvMSzAY6TFnw0MvTsKzNsICzAY/zYeFkJLeKIi+AATriM5/m1XyFV2Wnii6bAAHfFvOUP+V4yCJ8qF9zBhFxKqCX7AhHtIDU+0ECZ8RR4k1ApYgIHwREVDjJdjkFAF8REmXENSeKLDMOE4YjUHFqAOPFEPmPBVLNty4DVMWA5PlC7ESNoFsVoEE14hLTzRbpiwArGqDAvQCp5oSPDOX3YRJsyFJyoJE74hHWI1ASacgidKiucwoSZiVQEmfEcOeKKDMGEQYpUsxDTUGJ5oOkyYDtURmDAMnmggTFgL1VSYsAieqClMOAFVZ5hwEJ6oLEy4ClVdmHAGnigfTLgPVUWYcBOeKHPwSkGWHyY8hSdKCRO+QJUWJnzyU+wXwF9Bnn+EfQz1/EfsZ3t3QAMAAIIArH9rYrDBH0MVjCIwjDOOxkLGShJLeWcpDxxmOU3Eca7zdDxoeFHCk543VTxqiyrYJKxDXA0Cm0SWIbRPbCWCW0UXTxLeLb4eBQ4qTE4o8VFjhSI3VYZ9yjxRZwsAABBHUwe1B8voIQAAAABJRU5ErkJggg==";
            case 1862666772:
                return !str.equals("navigation") ? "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" : "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgAQMAAADYVuV7AAAABlBMVEUAAAAAAAClZ7nPAAAAAXRSTlMAQObYZgAAABxJREFUeAFjIBOMAv7/UPCBlhzywWgYjIbBKAAANijXKaI5RRgAAAAASUVORK5CYII=";
            default:
                return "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";
        }
    }

    private void refreshStatus(Switch r15) {
        String since;
        int i;
        String str;
        String str2 = (String) r15.getTag();
        TextView textView = this.activityLabels.get(str2);
        if (textView == null) {
            return;
        }
        long jLastActive = Settings.lastActive(str2);
        long jHookErrorAt = Settings.hookErrorAt(str2);
        boolean z = true;
        boolean z2 = Settings.preferences.getBoolean("paused", false) || CrashGuard.isSafeMode();
        boolean z3 = jHookErrorAt > 0 && jHookErrorAt >= jLastActive;
        Boolean boolHeldUntilRestart = Settings.heldUntilRestart(str2);
        if (boolHeldUntilRestart != null) {
            SettingsText settingsText = this.text;
            if ("meta_ai".equals(str2)) {
                str = "meta_ai_tab_pending_";
            } else {
                str = Settings.BOTTOM_TABS.contains(str2) ? str2 + "_pending_" : "restart_pending_";
            }
            since = settingsText.get(str + (boolHeldUntilRestart.booleanValue() ? "off" : "on"), new Object[0]);
        } else if (z2) {
            since = this.text.get("changes_paused", new Object[0]);
        } else if (z3) {
            since = formatSince(jHookErrorAt, "error_now", "error_ago");
        } else if (jLastActive == 0) {
            since = this.text.get("keep_unsent".equals(str2) ? "unsent_not_active" : "not_active", new Object[0]);
        } else {
            since = formatSince(jLastActive, "active_now", "active_ago");
        }
        if (!since.contentEquals(textView.getText())) {
            textView.setText(since);
        }
        if (boolHeldUntilRestart != null || (!z2 && z3)) {
            i = this.ui.warning;
        } else {
            i = (z2 || jLastActive <= 0) ? this.ui.muted : this.ui.accent;
        }
        textView.setTextColor(i);
        if (boolHeldUntilRestart == null && (!r15.isChecked() || !z3 || z2)) {
            z = false;
        }
        textView.setVisibility(z ? 0 : 8);
        String str3 = this.switchDescriptions.get(r15).toString() + (z ? " " + since : "");
        if (!str3.contentEquals(r15.getContentDescription())) {
            r15.setContentDescription(str3);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void buildApp(LinearLayout linearLayout) {
        boolean z;
        int i;
        LinearLayout linearLayoutPanel = this.ui.panel();
        LinearLayout linearLayoutRow = this.ui.row();
        ImageView imageView = new ImageView(this);
        imageView.setImageDrawable(getApplicationInfo().loadIcon(getPackageManager()));
        imageView.setImportantForAccessibility(2);
        linearLayoutRow.addView(imageView, new LinearLayout.LayoutParams(this.ui.dp(42), this.ui.dp(42)));
        LinearLayout linearLayoutColumn = this.ui.column();
        SettingsUi settingsUi = this.ui;
        settingsUi.add(linearLayoutColumn, settingsUi.text("MessengerLM", 18, settingsUi.text, true), 0);
        SettingsUi settingsUi2 = this.ui;
        settingsUi2.add(linearLayoutColumn, settingsUi2.text("LoveMeizu · @meizulovers", 13, settingsUi2.muted, false), 2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.setMarginStart(this.ui.dp(12));
        linearLayoutRow.addView(linearLayoutColumn, layoutParams);
        this.ui.add(linearLayoutPanel, linearLayoutRow, 0);
        this.ui.add(linearLayout, linearLayoutPanel, 0);
        Button button = this.ui.button(this.text.get("restart", new Object[0]));
        button.setTag("restart_messenger");
        button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m58lambda$38$apphushmessengerextensionSettingsActivity(view);
            }
        });
        LinearLayout linearLayoutPanel2 = this.ui.panel();
        linearLayoutPanel2.setPadding(this.ui.dp(12), this.ui.dp(14), this.ui.dp(12), this.ui.dp(14));
        boolean zContains = Settings.installed.contains("menu_row");
        boolean zHosted = HostScreens.hosted(this);
        if (!zHosted) {
            try {
                getPackageManager().getActivityInfo(new ComponentName(getPackageName(), DRAWER_ALIAS), 512);
                z = true;
            } catch (PackageManager.NameNotFoundException e) {
                z = false;
            } catch (SecurityException e2) {
                z = false;
            }
        } else {
            z = false;
        }
        this.accessHelpId = zHosted ? "access_help_hosted" : z ? "access_help" : "access_help_missing";
        this.accessHelpMenuRow = zContains;
        TextView textViewText = this.ui.text(accessHelpText(), 13, this.ui.muted, false);
        this.accessHelp = textViewText;
        textViewText.setTag("access_help");
        this.ui.add(linearLayoutPanel2, this.accessHelp, 0);
        if (!zContains || !z || zHosted) {
            TextView textViewText2 = this.ui.text(this.text.get(zHosted ? "drawer_root" : !z ? "drawer_missing" : "drawer_requires_menu", new Object[0]), 14, this.ui.muted, false);
            textViewText2.setTag("drawer_help");
            this.ui.add(linearLayoutPanel2, textViewText2, 14);
        } else {
            this.ui.rule(linearLayoutPanel2, 12);
            this.ui.add(linearLayoutPanel2, controlRow("hide_drawer_icon", this.text.format("hide_drawer_icon", new Object[0]), this.text.format("hide_drawer_icon_help", new Object[0]), false), 10);
        }
        this.wayControls.clear();
        this.wayBuilt.clear();
        if (!zContains) {
            i = 12;
        } else {
            i = 12;
            this.ui.rule(linearLayoutPanel2, 12);
            this.ui.add(linearLayoutPanel2, wayControl("hide_menu_row"), 10);
        }
        this.ui.rule(linearLayoutPanel2, i);
        this.ui.add(linearLayoutPanel2, wayControl("hide_icon_shortcuts"), 10);
        if (Settings.logoOpensSettings()) {
            this.ui.rule(linearLayoutPanel2, i);
            this.ui.add(linearLayoutPanel2, wayControl("hide_logo_press"), 10);
        }
        if (z && !zHosted) {
            TextView textViewNotice = this.ui.notice(this.text.get("shared_install_help", new Object[0]), true);
            textViewNotice.setTag("shared_install_help");
            this.ui.add(linearLayoutPanel2, textViewNotice, 12);
        }
        section(linearLayout, "quick_access", linearLayoutPanel2);
        if (zContains) {
            LinearLayout linearLayoutPanel3 = this.ui.panel();
            linearLayoutPanel3.setPadding(this.ui.dp(12), this.ui.dp(14), this.ui.dp(12), this.ui.dp(14));
            SettingsUi settingsUi3 = this.ui;
            settingsUi3.add(linearLayoutPanel3, settingsUi3.text(this.text.get("menu_rows_help", new Object[0]), 13, this.ui.muted, false), 0);
            this.menuRows.addTo(linearLayoutPanel3);
            this.ui.rule(linearLayoutPanel3, 12);
            if (!LogOut.available()) {
                TextView textViewText3 = this.ui.text(this.text.get("log_out_unavailable", new Object[0]), 13, this.ui.muted, false);
                textViewText3.setTag("menu_log_out_unavailable");
                this.ui.add(linearLayoutPanel3, textViewText3, 10);
            } else {
                this.ui.add(linearLayoutPanel3, controlRow("menu_log_out", this.text.format("menu_log_out", new Object[0]), this.text.format("menu_log_out_help", new Object[0]), false), 10);
            }
            section(linearLayout, "menu_tab", linearLayoutPanel3);
        }
        if (!this.installedControls.isEmpty()) {
            LinearLayout linearLayoutPanel4 = this.ui.panel();
            this.quickPanel = linearLayoutPanel4;
            linearLayoutPanel4.setPadding(this.ui.dp(12), this.ui.dp(14), this.ui.dp(12), this.ui.dp(14));
            SettingsUi settingsUi4 = this.ui;
            settingsUi4.add(linearLayoutPanel4, settingsUi4.text(this.text.get("quick_setups_help", new Object[0]), 13, this.ui.muted, false), 0);
            for (final String str : QuickSetups.CHOICES) {
                this.ui.rule(linearLayoutPanel4, 12);
                Button button2 = this.ui.button(this.text.get("quick_" + str, new Object[0]));
                button2.setTag("quick_" + str);
                button2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f$0.m59lambda$39$apphushmessengerextensionSettingsActivity(str, view);
                    }
                });
                this.ui.add(linearLayoutPanel4, button2, 8);
                SettingsUi settingsUi5 = this.ui;
                settingsUi5.add(linearLayoutPanel4, settingsUi5.text(this.text.get("quick_" + str + "_help", new Object[0]), 13, this.ui.muted, false), 8);
            }
            LinearLayout linearLayoutSection = section(linearLayout, "quick_setups", linearLayoutPanel4);
            this.quickSection = linearLayoutSection;
            holdToHide(linearLayoutSection.getChildAt(0));
            holdToHide(linearLayoutPanel4);
            for (int i2 = 0; i2 < linearLayoutPanel4.getChildCount(); i2++) {
                if (linearLayoutPanel4.getChildAt(i2).isClickable()) {
                    holdToHide(linearLayoutPanel4.getChildAt(i2));
                }
            }
            showQuickSetups();
        }
        LinearLayout linearLayoutPanel5 = this.ui.panel();
        linearLayoutPanel5.setPadding(this.ui.dp(12), this.ui.dp(14), this.ui.dp(12), this.ui.dp(14));
        this.ui.add(linearLayoutPanel5, controlRow("light", this.text.format("light", new Object[0]), this.text.format("light_help", new Object[0]), false), 0);
        if (Settings.installed.contains("material_you")) {
            this.ui.rule(linearLayoutPanel5, 10);
            this.ui.add(linearLayoutPanel5, controlRow("material_you_black", this.text.format("material_you_black", new Object[0]), this.text.format("material_you_black_help", new Object[0]), false), 12);
            this.ui.rule(linearLayoutPanel5, 10);
            this.ui.add(linearLayoutPanel5, controlRow("material_you_light", this.text.format("material_you_light", new Object[0]), this.text.format("material_you_light_help", new Object[0]), false), 12);
            this.ui.rule(linearLayoutPanel5, 10);
            this.ui.add(linearLayoutPanel5, controlRow("material_you_light_grays", this.text.format("material_you_light_grays", new Object[0]), this.text.format("material_you_light_grays_help", new Object[0]), false), 12);
            this.ui.rule(linearLayoutPanel5, 10);
            this.themeColors.addTo(linearLayoutPanel5);
        }
        this.ui.rule(linearLayoutPanel5, 10);
        SettingsUi settingsUi6 = this.ui;
        settingsUi6.add(linearLayoutPanel5, settingsUi6.text(this.text.get("theme_help", new Object[0]), 13, this.ui.muted, false), 12);
        section(this.styleContent, "appearance", linearLayoutPanel5);
        LinearLayout linearLayoutPanel6 = this.ui.panel();
        linearLayoutPanel6.setPadding(this.ui.dp(12), this.ui.dp(14), this.ui.dp(12), this.ui.dp(14));
        infoRow(linearLayoutPanel6, this.text.get("version", new Object[0]), "v1.0.0 by LoveMeizu");
        infoRow(linearLayoutPanel6, "Tác giả", "LoveMeizu · @meizulovers");
        int iApplyAsInt = ScreenArt.artDpi.applyAsInt(this);
        int i3 = getResources().getDisplayMetrics().densityDpi;
        if (ScreenArt.blurry(iApplyAsInt, i3)) {
            SettingsUi settingsUi7 = this.ui;
            SettingsText settingsText = this.text;
            TextView textViewText4 = settingsUi7.text(settingsText.get("screen_art_blurry", new Object[]{settingsText.number(iApplyAsInt), this.text.number(i3)}), 13, this.ui.warning, false);
            textViewText4.setTag("screen_art_blurry");
            this.ui.add(linearLayoutPanel6, textViewText4, 8);
        }
        this.ui.rule(linearLayoutPanel6, 10);
        infoRow(linearLayoutPanel6, this.text.get("installed", new Object[0]), this.text.number(this.installedControls.size()));
        section(linearLayout, "about", linearLayoutPanel6);
        LinearLayout linearLayoutPanel7 = this.ui.panel();
        linearLayoutPanel7.setPadding(this.ui.dp(12), this.ui.dp(14), this.ui.dp(12), this.ui.dp(14));
        Button button3 = this.ui.button(this.text.get("copy", new Object[0]));
        button3.setTag("copy_setup");
        button3.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m60lambda$40$apphushmessengerextensionSettingsActivity(view);
            }
        });
        this.ui.add(linearLayoutPanel7, button3, 0);
        SettingsUi settingsUi8 = this.ui;
        settingsUi8.add(linearLayoutPanel7, settingsUi8.text(this.text.get("copy_help", new Object[0]), 13, this.ui.muted, false), 8);
        this.backup.addTo(linearLayoutPanel7);
        if (this.quickPanel != null) {
            this.ui.rule(linearLayoutPanel7, 12);
            Button button4 = this.ui.button(this.text.get("quick_setups_home", new Object[0]));
            button4.setTag("quick_setups_home");
            button4.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m61lambda$41$apphushmessengerextensionSettingsActivity(view);
                }
            });
            this.ui.add(linearLayoutPanel7, button4, 8);
            SettingsUi settingsUi9 = this.ui;
            TextView textViewText5 = settingsUi9.text("", 13, settingsUi9.muted, false);
            this.quickHomeStatus = textViewText5;
            textViewText5.setTag("quick_setups_home_status");
            this.ui.add(linearLayoutPanel7, this.quickHomeStatus, 8);
            showQuickSetups();
        }
        section(linearLayout, "choices", linearLayoutPanel7);
        LinearLayout linearLayoutPanel8 = this.ui.panel();
        linearLayoutPanel8.setPadding(this.ui.dp(12), this.ui.dp(14), this.ui.dp(12), this.ui.dp(14));
        SettingsUi settingsUi10 = this.ui;
        settingsUi10.add(linearLayoutPanel8, settingsUi10.text(this.text.get("save_help", new Object[0]), 13, this.ui.muted, false), 0);
        SettingsUi settingsUi11 = this.ui;
        settingsUi11.add(linearLayoutPanel8, settingsUi11.text(this.text.get("pause_help", new Object[0]), 13, this.ui.muted, false), 10);
        SettingsUi settingsUi12 = this.ui;
        settingsUi12.add(linearLayoutPanel8, settingsUi12.text(this.text.get("account_help", new Object[0]), 13, this.ui.muted, false), 10);
        LinearLayout linearLayoutColumn2 = this.ui.column();
        linearLayoutColumn2.setPadding(this.ui.dp(12), this.ui.dp(12), this.ui.dp(12), this.ui.dp(12));
        SettingsUi settingsUi13 = this.ui;
        linearLayoutColumn2.setBackground(settingsUi13.shape(settingsUi13.infoSurface, this.ui.infoBorder, 8));
        SettingsUi settingsUi14 = this.ui;
        settingsUi14.add(linearLayoutColumn2, settingsUi14.text(this.text.get("missing", new Object[0]), 15, this.ui.accent, true), 0);
        SettingsUi settingsUi15 = this.ui;
        settingsUi15.add(linearLayoutColumn2, settingsUi15.text(this.text.get("missing_help", new Object[0]), 13, this.ui.muted, false), 6);
        this.ui.add(linearLayoutPanel8, linearLayoutColumn2, 12);
        section(linearLayout, "usage", linearLayoutPanel8);
        LinearLayout linearLayoutLinkPanel = linkPanel("log_out", "log_out", "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAACj0lEQVR4Ae3aAUScYRzH8elyh5bA5k1DQFu1IFCMQY2bGRxAgA0oFwAxDqkNHO5A2IYZAACciDpAk5pRQbcBUrua20X+++LGZD13793b3ft2vy8fAI/86XnueZ87SimllFJKKaWUUkoppZRSISqOWeSwjn2c1exjHTnMIg4VUB5yKMMaVEYOHppMJZDBOaxJ58ggAR8pD0VYQIrw0EBqAiVYwEqYgCPloQS7ISV4+E8qgSLshhWRwJVUBtYmGfyTGvRx2tnDIkZxt2YUi9jzcToahKqVh9VxgXnEcF0xzOMCVkcepOI4hTlUMYNGm0EV5nAK1lbPYHUswG8LsDpYW+VgDnuIwW+xBvYE1lbrMIc0mi0Nc2Bt9Q3mMIZmG4M5sLYqwxz60Wz9dW9NlQagf0FdnDZhHUOVfojpKkLpMk7X0UofZPRJUumjvJ6lKD3M0tNEpce5ep6ulFJKKaWUUt1XDONIYQlrKGAXR7ArjrCLAtawhBTGEYOq0wCSWMYGKrCAVLCBZSQxAFLjyGAb1mZfsIxpdFUP8QZfYSHxA2/xGLeyXqSwBQu5LaTQi8jXgzkcwiLmEHPoQSSbwg4s4nYwhcgURxaXsFviElnEEeo8bMICcowC8kgjiUkMYwh/e4BhTCKJNPIo4BgWkE14CGUeDgI4jXzEa4wiqB7hFT7gO6wFB2EcQh92WviDVjHd5v1pBfst7At9CE1ZmA9VfMZTdLon+ITfMB+yCEUjPjbcCt7hPsLWPazgl4+NeQQdbxXWgPcYQtgbxBqsAavoeNswhzO8RNR6jp8wh210vBOYwwtEtSTM4QQdz7qcBqABdDcNQAPobhqABhBWGoAGoJRSSimllFJKKaWUUkop9QcatVJQGN5GKwAAAABJRU5ErkJggg==", false, new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.logOut();
            }
        });
        if (!LogOut.available()) {
            linearLayoutLinkPanel.setOnClickListener(null);
            linearLayoutLinkPanel.setEnabled(false);
            linearLayoutLinkPanel.setClickable(false);
            linearLayoutLinkPanel.getChildAt(0).setAlpha(0.38f);
            ((TextView) linearLayoutLinkPanel.getChildAt(1)).setText(this.text.get("log_out_unavailable", new Object[0]));
            linearLayoutLinkPanel.setContentDescription(this.text.get("log_out", new Object[0]) + ". " + this.text.get("log_out_unavailable", new Object[0]));
        }
        addOverview(linearLayout, linearLayoutLinkPanel, 16, false);
        this.ui.add(linearLayout, button, 16);
    }

    /* JADX INFO: renamed from: lambda$38$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m58lambda$38$apphushmessengerextensionSettingsActivity(View view) {
        HostScreens.restartInto(this, this.page);
    }

    /* JADX INFO: renamed from: lambda$39$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m59lambda$39$apphushmessengerextensionSettingsActivity(String str, View view) {
        applyQuickSetup(str);
    }

    /* JADX INFO: renamed from: lambda$40$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m60lambda$40$apphushmessengerextensionSettingsActivity(View view) {
        copySetup();
    }

    /* JADX INFO: renamed from: lambda$41$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m61lambda$41$apphushmessengerextensionSettingsActivity(View view) {
        Settings.preferences.edit().putBoolean(HIDE_QUICK_SETUPS, !quickSetupsHidden()).apply();
        showQuickSetups();
    }

    private LinearLayout linkPanel(String str, String str2, String str3, boolean z, final Runnable runnable) {
        String str4;
        boolean zContainsKey = SettingsText.ENGLISH.containsKey(str2 + "_help");
        LinearLayout linearLayoutColumn = this.ui.column();
        linearLayoutColumn.setTag(str);
        linearLayoutColumn.setClickable(true);
        linearLayoutColumn.setFocusable(true);
        SettingsUi settingsUi = this.ui;
        LayerDrawable layerDrawableRowParts = settingsUi.rowParts(settingsUi.interactive(settingsUi.card, this.ui.line, 0), str3, 20, z, 20);
        layerDrawableRowParts.setLayerInsetRelative(0, -this.ui.dp(1), 0, -this.ui.dp(1), 0);
        linearLayoutColumn.setBackground(layerDrawableRowParts);
        linearLayoutColumn.setPadding(this.ui.dp(20), this.ui.dp(6), this.ui.dp(20), this.ui.dp(6));
        linearLayoutColumn.setMinimumHeight(this.ui.dp(52));
        linearLayoutColumn.setGravity(16);
        SettingsText settingsText = this.text;
        Object[] objArr = new Object[0];
        if (zContainsKey) {
            str4 = settingsText.get(str2, objArr) + ". " + this.text.get(str2 + "_help", new Object[0]);
        } else {
            str4 = settingsText.get(str2, objArr);
        }
        linearLayoutColumn.setContentDescription(str4);
        linearLayoutColumn.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: app.hushmessenger.extension.SettingsActivity.5
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setClassName(Button.class.getName());
            }
        });
        linearLayoutColumn.addView(this.ui.text(this.text.get(str2, new Object[0]), 15, this.ui.text, true), overviewText(z, 0));
        if (zContainsKey) {
            linearLayoutColumn.addView(this.ui.text(this.text.get(str2 + "_help", new Object[0]), 12, this.ui.muted, false), overviewText(z, 2));
        }
        linearLayoutColumn.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                runnable.run();
            }
        });
        return linearLayoutColumn;
    }

    private LinearLayout.LayoutParams overviewText(boolean z, int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.ui.dp(i);
        layoutParams.setMarginStart(this.ui.dp(38));
        layoutParams.setMarginEnd(this.ui.dp(z ? 28 : 0));
        return layoutParams;
    }

    private void addOverview(LinearLayout linearLayout, LinearLayout linearLayout2, int i, boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.ui.dp(i);
        layoutParams.setMarginStart(-this.ui.dp(18));
        layoutParams.setMarginEnd(-this.ui.dp(18));
        if (z) {
            ((LayerDrawable) linearLayout2.getBackground()).setLayerInset(0, -this.ui.dp(1), -this.ui.dp(1), -this.ui.dp(1), 0);
        }
        linearLayout.addView(linearLayout2, layoutParams);
    }

    private ProblemReport.Facts reportFacts() {
        String str;
        long longVersionCode;
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            str = packageInfo.versionName;
            try {
                longVersionCode = packageInfo.getLongVersionCode();
            } catch (PackageManager.NameNotFoundException e) {
                longVersionCode = 0;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            str = "";
        }
        String str2 = str;
        long j = longVersionCode;
        ArrayList arrayList = new ArrayList();
        for (String[] strArr : this.installedControls) {
            if (Settings.preferences.getBoolean(strArr[0], false)) {
                arrayList.add(strArr[1]);
            }
        }
        return new ProblemReport.Facts("v0.31.0", str2, j, ProblemReport.patchedFrom(HostScreens.originalBuild(), Settings.preview), Build.MANUFACTURER, Build.MODEL, Build.VERSION.RELEASE, Build.VERSION.SDK_INT, Settings.preferences.getBoolean("paused", false), CrashGuard.isSafeMode(), arrayList, GalleryPicker.reportLine(), LastCrash.read(getFilesDir(), System.currentTimeMillis()), reportNotifications());
    }

    private String reportNotifications() {
        String strNotificationsLine = "";
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager == null) {
                return "";
            }
            ArrayList arrayList = new ArrayList();
            for (NotificationChannel notificationChannel : notificationManager.getNotificationChannels()) {
                arrayList.add(new String[]{(Build.VERSION.SDK_INT < 30 || notificationChannel.getConversationId() == null) ? notificationChannel.getId() : "", Integer.toString(notificationChannel.getImportance())});
            }
            strNotificationsLine = ProblemReport.notificationsLine(notificationManager.areNotificationsEnabled(), Settings.selectedBubbleMode(), Boolean.valueOf(Settings.canDrawOverlays(this)), Build.VERSION.SDK_INT >= 34 ? Boolean.valueOf(notificationManager.canUseFullScreenIntent()) : null, arrayList);
            return strNotificationsLine;
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately("report_problem", "Couldn't read the notification settings for the report", e);
            return strNotificationsLine;
        }
    }

    private void applyQuickSetup(String str) {
        Predicate predicate;
        final String str2;
        String strCount;
        this.homeHeader.saveWords();
        this.hiddenWords.saveWords();
        Map mapValues = QuickSetups.values(str);
        if ("defaults".equals(str)) {
            final Set set = Settings.installed;
            set.getClass();
            predicate = new Predicate() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda24
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return set.contains((String) obj);
                }
            };
        } else {
            predicate = new Predicate() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda25
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return SettingsActivity.lambda$45((String) obj);
                }
            };
        }
        final Map mapChanges = QuickSetups.changes(mapValues, Settings.preferences, predicate);
        final HashMap map = new HashMap();
        Iterator it = mapChanges.keySet().iterator();
        while (true) {
            str2 = null;
            Boolean boolValueOf = null;
            str2 = null;
            str2 = null;
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            if (Settings.preferences.contains(str3)) {
                boolValueOf = Boolean.valueOf(Settings.preferences.getBoolean(str3, false));
            }
            map.put(str3, boolValueOf);
        }
        if ("iphone".equals(str) && predicate.test("home_header") && !HomeHeader.file(this).isFile() && HomeHeader.clean(Settings.preferences.getString("home_header_text", "")).isEmpty()) {
            str2 = this.text.get("quick_iphone_words", new Object[0]);
        }
        int size = mapChanges.size() + (str2 != null ? 1 : 0);
        if (size > 0) {
            SharedPreferences.Editor editorEdit = Settings.preferences.edit();
            for (Map.Entry entry : mapChanges.entrySet()) {
                editorEdit.putBoolean((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
            }
            if (str2 != null) {
                editorEdit.putString("home_header_text", str2);
            }
            editorEdit.apply();
        }
        if (str2 != null) {
            this.homeHeader.reload();
        }
        refreshChoices();
        if (size > 0) {
            strCount = this.text.count("quick_changed", size);
        } else {
            strCount = this.text.get(QuickSetups.anySettable(mapValues, predicate) ? "quick_unchanged" : "quick_missing", new Object[0]);
        }
        feedback(strCount, 0);
        if (size > 0) {
            offerUndo(this.text.format("quick_" + str, new Object[0]), new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda26
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m62lambda$46$apphushmessengerextensionSettingsActivity(mapChanges, map, str2);
                }
            });
        }
    }

    static /* synthetic */ boolean lambda$45(String str) {
        return Settings.installed.contains(str) && Settings.available(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: undoQuickSetup, reason: merged with bridge method [inline-methods] */
    public void m62lambda$46$apphushmessengerextensionSettingsActivity(Map<String, Boolean> map, Map<String, Boolean> map2, String str) {
        int i;
        this.homeHeader.saveWords();
        this.hiddenWords.saveWords();
        SharedPreferences.Editor editorEdit = Settings.preferences.edit();
        if (str != null && str.equals(Settings.preferences.getString("home_header_text", ""))) {
            editorEdit.remove("home_header_text");
            i = 1;
        } else {
            i = 0;
        }
        for (Map.Entry<String, Boolean> entry : map.entrySet()) {
            String key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            if (Settings.preferences.getBoolean(key, !zBooleanValue) == zBooleanValue) {
                Boolean bool = map2.get(key);
                if (bool == null) {
                    editorEdit.remove(key);
                } else {
                    editorEdit.putBoolean(key, bool.booleanValue());
                }
                i++;
            }
        }
        editorEdit.apply();
        if (str != null) {
            this.homeHeader.reload();
        }
        refreshChoices();
        feedback(this.text.count("quick_undone", i), 0);
    }

    private void copySetup() {
        try {
            ClipData clipDataNewPlainText = ClipData.newPlainText(this.text.get("clipboard", new Object[0]), SetupSummary.build(this, this.text));
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
            clipDataNewPlainText.getDescription().setExtras(persistableBundle);
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService(ClipboardManager.class);
            if (clipboardManager == null) {
                throw new IllegalStateException("Clipboard service unavailable");
            }
            clipboardManager.setPrimaryClip(clipDataNewPlainText);
            if (Build.VERSION.SDK_INT < 33) {
                feedback(this.text.get("copied", new Object[0]), 0);
            }
        } catch (PackageManager.NameNotFoundException | IllegalStateException | SecurityException e) {
            Log.e("HushMessenger", "Can't copy setup", e);
            feedback(this.text.get("copy_failed", new Object[0]), 1);
        }
    }

    String formatSince(long j, String str, String str2) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - j) / 1000;
        if (jCurrentTimeMillis < 10) {
            return this.text.get(str, new Object[0]);
        }
        if (jCurrentTimeMillis < 60) {
            SettingsText settingsText = this.text;
            return settingsText.get(str2, new Object[]{settingsText.format("seconds_short", new Object[]{Long.valueOf(jCurrentTimeMillis)})});
        }
        long j2 = jCurrentTimeMillis / 60;
        if (j2 < 60) {
            SettingsText settingsText2 = this.text;
            return settingsText2.get(str2, new Object[]{settingsText2.format("minutes_short", new Object[]{Long.valueOf(j2)})});
        }
        long j3 = j2 / 60;
        if (j3 < 48) {
            SettingsText settingsText3 = this.text;
            return settingsText3.get(str2, new Object[]{settingsText3.format("hours_short", new Object[]{Long.valueOf(j3)})});
        }
        SettingsText settingsText4 = this.text;
        return settingsText4.get(str2, new Object[]{settingsText4.format("days_short", new Object[]{Long.valueOf(j3 / 24)})});
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (InboxLook.pictureResult(this, i, i2, intent)) {
            return;
        }
        if (i == SAVE_MESSAGE_LOG) {
            this.messageLog.saveResult(i2, intent);
            return;
        }
        if (i == PICK_AUTO_REPLY_PICTURE) {
            this.autoReplies.pictureResult(i2, intent);
            return;
        }
        if (i == PICK_HOME_HEADER) {
            this.homeHeader.pictureResult(i2, intent);
            return;
        }
        if (i == PICK_TAB_ICON) {
            this.tabIcons.pictureResult(i2, intent);
            return;
        }
        if (i == PICK_FONT) {
            if (i2 != -1 || intent == null || intent.getData() == null) {
                return;
            }
            if (!"content".equals(intent.getData().getScheme())) {
                feedback(this.text.get("font_file_unreadable", new Object[0]), 1);
                return;
            } else {
                this.fontFile.copyFontFile(intent.getData());
                return;
            }
        }
        if (i == SAVE_THEME || i == READ_THEME) {
            this.themeColors.documentResult(i, i2, intent);
            return;
        }
        if (i == PICK_RECORDING_FOLDER) {
            if (i2 != -1 || intent == null || intent.getData() == null) {
                return;
            }
            this.callRecording.folderChosen(intent.getData());
            return;
        }
        if (i == SAVE_CHOICES || i == READ_CHOICES) {
            this.backup.documentResult(i, i2, intent);
        }
    }

    private void infoRow(LinearLayout linearLayout, String str, String str2) {
        LinearLayout linearLayoutRow = this.ui.row();
        linearLayoutRow.setPadding(0, this.ui.dp(3), 0, this.ui.dp(3));
        SettingsUi settingsUi = this.ui;
        linearLayoutRow.addView(settingsUi.text(str, 14, settingsUi.text, false), new LinearLayout.LayoutParams(0, -2, 1.0f));
        SettingsUi settingsUi2 = this.ui;
        linearLayoutRow.addView(settingsUi2.text(str2, 14, settingsUi2.muted, false));
        this.ui.add(linearLayout, linearLayoutRow, 0);
    }

    private SharedPreferences sectionStore() {
        return getSharedPreferences(SECTIONS_STORE, 0);
    }

    private void saveSections() {
        sectionStore().edit().putString(OPEN_SECTIONS, String.join(",", this.openSections)).apply();
    }

    private LinearLayout section(LinearLayout linearLayout, final String str, View view) {
        final TextView textViewHeading;
        LinearLayout linearLayoutColumn = this.ui.column();
        linearLayoutColumn.setTag(str);
        LinearLayout linearLayoutRow = this.ui.row();
        linearLayoutRow.setTag("section_" + str);
        linearLayoutRow.setMinimumHeight(this.ui.dp(48));
        linearLayoutRow.setBackground(this.ui.interactive(0, 0, 8));
        linearLayoutRow.setPadding(this.ui.dp(4), this.ui.dp(20), this.ui.dp(4), this.ui.dp(8));
        linearLayoutRow.setClickable(true);
        linearLayoutRow.setFocusable(true);
        if (linearLayout == this.controlsContent) {
            textViewHeading = this.ui.text(this.text.get(str, new Object[0]), 18, this.ui.text, true);
        } else {
            textViewHeading = this.ui.heading(this.text.heading(str));
        }
        linearLayoutRow.addView(textViewHeading, new LinearLayout.LayoutParams(0, -2, 1.0f));
        SettingsUi settingsUi = this.ui;
        final TextView textViewText = settingsUi.text("", 12, settingsUi.muted, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(this.ui.dp(8));
        linearLayoutRow.addView(textViewText, layoutParams);
        TextView textViewText2 = this.ui.text(String.valueOf((char) 8250), 20, this.ui.muted, true);
        textViewText2.setGravity(17);
        textViewText2.setImportantForAccessibility(2);
        textViewText2.setTextDirection(3);
        int iMax = Math.max(this.ui.dp(24), (int) Math.ceil(Math.max(textViewText2.getPaint().getFontSpacing(), textViewText2.getPaint().measureText(textViewText2.getText().toString()))));
        linearLayoutRow.addView(textViewText2, new LinearLayout.LayoutParams(iMax, iMax));
        linearLayoutRow.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m63lambda$47$apphushmessengerextensionSettingsActivity(str, view2);
            }
        });
        linearLayoutRow.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: app.hushmessenger.extension.SettingsActivity.6
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfo accessibilityNodeInfo) {
                String str2;
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfo);
                if (!SettingsActivity.this.isFeatureCategory(str)) {
                    accessibilityNodeInfo.setClassName(Button.class.getName());
                }
                accessibilityNodeInfo.setHeading(true);
                CharSequence contentDescription = textViewText.getContentDescription();
                if (NewRowDots.dotted(textViewHeading)) {
                    str2 = SettingsActivity.this.text.get(str, new Object[0]) + ". " + SettingsActivity.this.text.get("new_setting", new Object[0]);
                } else {
                    str2 = SettingsActivity.this.text.get(str, new Object[0]);
                }
                if (contentDescription != null) {
                    str2 = str2 + ". " + String.valueOf(contentDescription);
                }
                accessibilityNodeInfo.setContentDescription(str2);
                if (!SettingsActivity.this.isFeatureCategory(str)) {
                    accessibilityNodeInfo.addAction(SettingsActivity.this.sectionShown(str) ? AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE : AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
                }
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                boolean zSectionShown = SettingsActivity.this.sectionShown(str);
                if ((i == 262144 && !zSectionShown) || (i == 524288 && zSectionShown)) {
                    SettingsActivity.this.toggleSection(str);
                    return true;
                }
                return super.performAccessibilityAction(view2, i, bundle);
            }
        });
        this.ui.add(linearLayoutColumn, linearLayoutRow, 0);
        view.setBackground(this.ui.cardShape());
        this.ui.add(linearLayoutColumn, view, 0);
        this.ui.add(linearLayout, linearLayoutColumn, 0);
        this.sections.put(str, new LinearLayout[]{linearLayoutColumn, linearLayoutRow});
        bindSection(str);
        return linearLayoutColumn;
    }

    /* JADX INFO: renamed from: lambda$47$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m63lambda$47$apphushmessengerextensionSettingsActivity(String str, View view) {
        toggleSection(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFeatureCategory(String str) {
        LinearLayout[] linearLayoutArr = this.sections.get(str);
        return linearLayoutArr != null && this.groups.contains(linearLayoutArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sectionShown(String str) {
        if (isFeatureCategory(str)) {
            return this.searching || str.equals(this.activeCategory);
        }
        return this.openSections.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleSection(String str) {
        NewRowDots newRowDots = this.dots;
        if (newRowDots != null) {
            newRowDots.markShown();
        }
        if (isFeatureCategory(str)) {
            if (!this.searching) {
                closeCategory();
            }
        } else {
            if (!this.openSections.remove(str)) {
                this.openSections.add(str);
            }
            saveSections();
            bindSection(str);
        }
    }

    private LinearLayout.LayoutParams categorySlot(boolean z) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (z) {
            layoutParams.setMarginStart(this.ui.dp(10));
        }
        return layoutParams;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0091  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:21:0x009b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void addCategoryEntry(final String str) {
        int i;
        LinearLayout linearLayoutColumn = this.ui.column();
        linearLayoutColumn.setGravity(16);
        linearLayoutColumn.setTag("category_" + str);
        linearLayoutColumn.setMinimumHeight(this.ui.dp(92));
        linearLayoutColumn.setPaddingRelative(this.ui.dp(13), this.ui.dp(10), this.ui.dp(12), this.ui.dp(10));
        SettingsUi settingsUi = this.ui;
        linearLayoutColumn.setBackground(settingsUi.interactive(settingsUi.card, this.ui.light ? -1840392 : -14141616, 19));
        int i2 = this.categoryTiles;
        this.categoryTiles = i2 + 1;
        switch (str.hashCode()) {
            case -314498168:
                if (!str.equals("privacy")) {
                    i = this.ui.accent;
                } else if (!this.ui.light) {
                    i = -4085505;
                } else {
                    i = -9416767;
                }
                break;
            case 94425557:
                if (!str.equals("calls")) {
                    i = this.ui.accent;
                } else if (!this.ui.light) {
                    i = -8332849;
                } else {
                    i = -14648715;
                }
                break;
            case 281348833:
                if (!str.equals("links_bubbles")) {
                    i = this.ui.accent;
                } else if (!this.ui.light) {
                    i = -8332849;
                } else {
                    i = -14648715;
                }
                break;
            case 512003286:
                if (!str.equals("photos_videos")) {
                    i = this.ui.accent;
                } else if (!this.ui.light) {
                    i = -8332849;
                } else {
                    i = -14648715;
                }
                break;
            case 1270488759:
                if (!str.equals("tracking")) {
                    i = this.ui.accent;
                } else if (!this.ui.light) {
                    i = -4085505;
                } else {
                    i = -9416767;
                }
                break;
            case 1272354024:
                if (!str.equals("notifications")) {
                    i = this.ui.accent;
                } else if (this.ui.light) {
                    i = -18777;
                } else {
                    i = -6663870;
                }
                break;
            case 1531715286:
                if (!str.equals("stickers")) {
                    i = this.ui.accent;
                } else if (this.ui.light) {
                    i = -18777;
                } else {
                    i = -6663870;
                }
                break;
            case 1619890662:
                if (!str.equals("chat_menu")) {
                    i = this.ui.accent;
                } else if (!this.ui.light) {
                    i = -4085505;
                } else {
                    i = -9416767;
                }
                break;
            default:
                i = this.ui.accent;
                break;
        }
        LinearLayout linearLayoutRow = this.ui.row();
        ImageView imageView = new ImageView(this);
        imageView.setImageDrawable(SettingsIcons.icon(this, sectionIcon(str), i));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setPadding(this.ui.dp(6), this.ui.dp(6), this.ui.dp(6), this.ui.dp(6));
        SettingsUi settingsUi2 = this.ui;
        boolean z = false;
        imageView.setBackground(settingsUi2.shape((i & 16777215) | (settingsUi2.light ? 385875968 : 687865856), 0, 10));
        linearLayoutRow.addView(imageView, new LinearLayout.LayoutParams(this.ui.dp(31), this.ui.dp(31)));
        linearLayoutRow.addView(new View(this), new LinearLayout.LayoutParams(0, 0, 1.0f));
        SettingsUi settingsUi3 = this.ui;
        TextView textViewText = settingsUi3.text("›", 18, settingsUi3.muted, false);
        if (this.text.layoutDirection() == 1) {
            textViewText.setScaleX(-1.0f);
        }
        linearLayoutRow.addView(textViewText, new LinearLayout.LayoutParams(-2, -2));
        this.ui.add(linearLayoutColumn, linearLayoutRow, 0);
        this.ui.add(linearLayoutColumn, this.ui.text(this.text.get(str, new Object[0]), 14, this.ui.text, true), 7);
        linearLayoutColumn.setFocusable(true);
        linearLayoutColumn.setScreenReaderFocusable(true);
        linearLayoutColumn.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m64lambda$48$apphushmessengerextensionSettingsActivity(str, view);
            }
        });
        if (this.ui.largeText || i2 % 2 == 0) {
            LinearLayout linearLayoutRow2 = this.ui.row();
            this.categoryGridRow = linearLayoutRow2;
            linearLayoutRow2.setGravity(48);
            this.ui.add(this.categoryList, this.categoryGridRow, 10);
        }
        LinearLayout linearLayout = this.categoryGridRow;
        if (!this.ui.largeText && i2 % 2 != 0) {
            z = true;
        }
        linearLayout.addView(linearLayoutColumn, categorySlot(z));
    }

    /* JADX INFO: renamed from: lambda$48$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m64lambda$48$apphushmessengerextensionSettingsActivity(String str, View view) {
        openCategory(str);
    }

    private void openCategory(String str) {
        if (isFeatureCategory(str)) {
            if (str.equals(this.activeCategory) && !this.searching) {
                return;
            }
            if (this.activeCategory == null) {
                this.categoryScroll = this.controlsScroll.getScrollY();
            }
            this.activeCategory = str;
            if (this.search.length() > 0 || this.searching) {
                this.search.setText("");
                this.search.removeCallbacks(this.filterSearch);
                filterControls("");
            }
            this.search.clearFocus();
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.search.getWindowToken(), 0);
            renderFeatureNavigation();
            this.controlsScroll.post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda33
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m65lambda$49$apphushmessengerextensionSettingsActivity();
                }
            });
            animateIn(this.sections.get(str)[0], 8);
        }
    }

    /* JADX INFO: renamed from: lambda$49$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m65lambda$49$apphushmessengerextensionSettingsActivity() {
        this.controlsScroll.scrollTo(0, 0);
    }

    private void closeCategory() {
        this.activeCategory = null;
        renderFeatureNavigation();
        this.controlsScroll.post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m67lambda$50$apphushmessengerextensionSettingsActivity();
            }
        });
        animateIn(this.categoryList, -5);
    }

    /* JADX INFO: renamed from: lambda$50$app-hushmessenger-extension-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m67lambda$50$apphushmessengerextensionSettingsActivity() {
        this.controlsScroll.scrollTo(0, this.categoryScroll);
    }

    private void renderFeatureNavigation() {
        if (!this.searching && this.activeCategory != null) {
            for (int i = 0; i < this.installedControls.size(); i++) {
                if (this.activeCategory.equals(this.installedControls.get(i)[3])) {
                    materializeControl(i).setVisibility(0);
                }
            }
        }
        this.categoryList.setVisibility((this.searching || this.activeCategory != null || this.groups.isEmpty()) ? 8 : 0);
        for (LinearLayout linearLayout : this.groups) {
            String str = (String) linearLayout.getTag();
            linearLayout.setVisibility((!this.searching ? str.equals(this.activeCategory) : this.matchedGroups.contains(str)) ? 8 : 0);
            bindSection(str);
        }
        updateTallies();
    }

    private void animateIn(View view, int i) {
        view.animate().cancel();
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
        if (ValueAnimator.areAnimatorsEnabled()) {
            if (!view.isLaidOut() && !view.isAttachedToWindow()) {
                return;
            }
            view.setAlpha(0.82f);
            view.setTranslationY(this.ui.dp(i));
            view.animate().alpha(1.0f).translationY(0.0f).setDuration(190L).setInterpolator(new DecelerateInterpolator()).start();
        }
    }

    private void paintNewSections() {
        NewRowDots newRowDots = this.dots;
        if (newRowDots == null) {
            return;
        }
        newRowDots.save();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.ui.accent);
        for (LinearLayout[] linearLayoutArr : this.sections.values()) {
            if (NewRowDots.anyDot(linearLayoutArr[0].getChildAt(1))) {
                NewRowDots.paint((TextView) linearLayoutArr[1].getChildAt(0), colorStateListValueOf);
            }
        }
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{this.ui.selectedText, this.ui.accent});
        for (Button button : this.tabs) {
            if (NewRowDots.anyDot("tab_app".equals(button.getTag()) ? this.appPage : this.controlsPage)) {
                NewRowDots.paint(button, colorStateList);
                button.setContentDescription(String.valueOf(button.getText()) + ". " + this.text.get("new_setting", new Object[0]));
            }
        }
    }

    private void bindSection(String str) {
        LinearLayout[] linearLayoutArr = this.sections.get(str);
        if (linearLayoutArr == null) {
            return;
        }
        boolean zSectionShown = sectionShown(str);
        LinearLayout linearLayout = linearLayoutArr[1];
        linearLayoutArr[0].getChildAt(1).setVisibility(zSectionShown ? 0 : 8);
        if (isFeatureCategory(str)) {
            linearLayout.getChildAt(2).setVisibility(8);
            linearLayout.setClickable(false);
            linearLayout.setFocusable(false);
            linearLayout.setPadding(this.ui.dp(9), this.ui.dp(2), this.ui.dp(9), this.ui.dp(6));
            return;
        }
        linearLayout.getChildAt(2).setRotation(zSectionShown ? -90 : 90);
    }

    private String studioTitle(String str) {
        if (this.text.isVietnamese()) {
            if ("style".equals(str)) {
                return "Giao diện";
            }
            return "app".equals(str) ? "Thông tin" : "Tính năng";
        }
        if ("style".equals(str)) {
            return "Appearance";
        }
        return "app".equals(str) ? "About" : "Features";
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if ("controls".equals(this.page)) {
            if (this.search.length() > 0) {
                this.search.setText("");
                return;
            } else if (this.activeCategory != null) {
                closeCategory();
                return;
            }
        }
        if (!this.studioHistory.isEmpty()) {
            ArrayList<String> arrayList = this.studioHistory;
            showPage(arrayList.remove(arrayList.size() - 1));
        } else {
            super.onBackPressed();
        }
    }

    private void showPage(String str) {
        NewRowDots newRowDots = this.dots;
        if (newRowDots != null) {
            newRowDots.markShown();
        }
        if (!"controls".equals(str) && this.search.hasFocus()) {
            this.search.clearFocus();
            ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.search.getWindowToken(), 0);
            this.tabs.get("style".equals(str) ? 1 : 2).requestFocus();
        }
        boolean z = !this.page.equals(str);
        this.page = str;
        if ("style".equals(str) && !this.styleBuilt) {
            StudioAppearance.build(this, this.styleContent);
            ChatVaultStudio.addSection(this, this.styleContent);
            InboxLook.addStudioSection(this, this.styleContent);
            this.styleBuilt = true;
        }
        int i = 8;
        this.controlsPage.setVisibility("controls".equals(this.page) ? 0 : 8);
        this.appPage.setVisibility("app".equals(this.page) ? 0 : 8);
        this.stylePage.setVisibility("style".equals(this.page) ? 0 : 8);
        LinearLayout linearLayout = this.searchRow;
        if ("controls".equals(this.page) && !this.groups.isEmpty()) {
            i = 0;
        }
        linearLayout.setVisibility(i);
        if (z) {
            animateIn("style".equals(this.page) ? this.stylePage : "app".equals(this.page) ? this.appPage : this.controlsPage, 6);
        }
        for (int i2 = 0; i2 < this.tabs.size(); i2++) {
            Button button = this.tabs.get(i2);
            boolean zEquals = button.getTag().equals("tab_" + this.page);
            button.setSelected(zEquals);
            button.setTextColor(zEquals ? this.ui.onAccent : this.ui.muted);
            button.setBackground(this.ui.interactive(0, 0, 19));
        }
        moveStudioIndicator(z);
    }

    private void moveStudioIndicator(boolean z) {
        int i;
        if ("style".equals(this.page)) {
            i = 1;
        } else {
            i = "app".equals(this.page) ? 2 : 0;
        }
        Button button = this.tabs.get(i);
        if (button.getWidth() == 0) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.studioIndicator.getLayoutParams();
        if (layoutParams.width != button.getWidth() || layoutParams.height != button.getHeight()) {
            layoutParams.width = button.getWidth();
            layoutParams.height = button.getHeight();
            this.studioIndicator.setLayoutParams(layoutParams);
        }
        this.studioIndicator.animate().cancel();
        this.studioIndicator.setTranslationY(button.getTop());
        if (z && ValueAnimator.areAnimatorsEnabled()) {
            this.studioIndicator.animate().translationX(button.getLeft()).setDuration(220L).setInterpolator(new DecelerateInterpolator()).start();
        } else {
            this.studioIndicator.setTranslationX(button.getLeft());
        }
    }

    private void updateTallies() {
        for (LinearLayout linearLayout : this.groups) {
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < this.controlRows.size(); i3++) {
                View view = this.controlRows.get(i3);
                if (view != null && view.getTag().equals(linearLayout.getTag()) && view.getVisibility() == 0) {
                    i2++;
                    if (Settings.preferences.getBoolean(this.installedControls.get(i3)[0], false)) {
                        i++;
                    }
                }
            }
            TextView textView = (TextView) ((LinearLayout) linearLayout.getChildAt(0)).getChildAt(1);
            String str = this.text.get("group_on", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
            if (!str.contentEquals(textView.getText())) {
                textView.setText(str);
            }
            textView.setContentDescription(this.text.get("group_on_help", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
        }
    }

    private void openReset() {
        if (quickSetupsHidden()) {
            Settings.preferences.edit().putBoolean(HIDE_QUICK_SETUPS, false).apply();
            showQuickSetups();
        }
        if (this.openSections.add("quick_setups")) {
            saveSections();
            bindSection("quick_setups");
        }
        showPage("app");
        final View viewFindViewWithTag = this.quickPanel.findViewWithTag("quick_defaults");
        viewFindViewWithTag.post(new Runnable() { // from class: app.hushmessenger.extension.SettingsActivity$$ExternalSyntheticLambda51
            @Override // java.lang.Runnable
            public final void run() {
                View view = viewFindViewWithTag;
                view.requestRectangleOnScreen(new Rect(0, 0, view.getWidth(), view.getHeight()), true);
            }
        });
    }

    private void updateSetup() {
        updateTallies();
        if (this.enabledCount == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (String[] strArr : this.installedControls) {
            if (Settings.preferences.getBoolean(strArr[0], false)) {
                i++;
                if (Settings.available(strArr[0])) {
                    i2++;
                }
            }
        }
        boolean zIsSafeMode = CrashGuard.isSafeMode();
        boolean z = Settings.preferences.getBoolean("paused", false);
        this.safeModeAction.setVisibility(zIsSafeMode ? 0 : 8);
        this.safeModeAction.setText(this.text.get(z ? "clear_safe_mode" : "resume", new Object[0]));
        if (zIsSafeMode) {
            this.enabledCount.setText(this.text.get("safe_mode", new Object[0]));
            this.setupNote.setText(this.text.get(z ? "safe_mode_help_paused" : "safe_mode_help", new Object[0]));
        } else if (z) {
            this.enabledCount.setText(this.text.get("changes_paused", new Object[0]));
            this.setupNote.setText(this.text.count("saved", i));
        } else {
            this.enabledCount.setText(this.text.count("enabled", i2));
            this.setupNote.setText(this.text.get("saved", new Object[0]));
        }
        updateRestartRow();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00fc  */
    private void filterControls(String str) {
        int i;
        NewRowDots newRowDots = this.dots;
        if (newRowDots != null) {
            newRowDots.markShown();
        }
        List listTerms = SettingsSearch.terms(str);
        int i2 = 8;
        this.clearQuery.setVisibility(str.isEmpty() ? 8 : 0);
        int i3 = 2;
        this.drawerSearchLink.setVisibility((this.controlRows.isEmpty() || (str.trim().length() >= 2 && SettingsSearch.matches(listTerms, new CharSequence[]{new StringBuilder().append("hide app drawer icon launcher settings menu row shortcuts ").append(this.text.get("hide_drawer_icon", new Object[0])).append(" ").append(this.text.get("hide_menu_row", new Object[0])).append(" ").append(this.text.get("hide_icon_shortcuts", new Object[0])).append(" ").append(this.text.get("hide_logo_press", new Object[0])).toString()}))) ? 0 : 8);
        this.searching = !listTerms.isEmpty();
        this.matchedGroups.clear();
        int i4 = 0;
        for (int i5 = 0; i5 < this.controlRows.size(); i5++) {
            String[] strArr = this.installedControls.get(i5);
            if (!this.searching) {
                View view = this.controlRows.get(i5);
                if (view != null) {
                    view.setVisibility(0);
                }
                i4++;
            } else {
                String str2 = "facebook".equals(strArr[0]) ? this.text.get("facebook_keep_profile", new Object[0]) + " " + this.text.get("facebook_keep_profile_help", new Object[0]) : "";
                if ("tab_badges".equals(strArr[0])) {
                    Iterator it = Settings.KEEP_BADGES.values().iterator();
                    while (it.hasNext()) {
                        str2 = str2 + " " + this.text.get((String) it.next(), new Object[0]);
                    }
                }
                if ("avatar_shape".equals(strArr[0])) {
                    str2 = this.text.get("avatar_shape_rounded", new Object[0]) + " " + this.text.get("avatar_shape_rounded_help", new Object[0]);
                }
                if ("system_camera".equals(strArr[0])) {
                    str2 = this.text.get("system_camera_ask", new Object[0]) + " " + this.text.get("system_camera_ask_help", new Object[0]);
                }
                if ("anonymous_stories".equals(strArr[0])) {
                    str2 = this.text.get("story_seen_button", new Object[0]) + " " + this.text.get("story_seen_button_help", new Object[0]);
                }
                if ("allow_screenshot".equals(strArr[0])) {
                    str2 = this.text.get("save_view_once", new Object[0]) + " " + this.text.get("save_view_once_help", new Object[0]);
                }
                if ("menu_blur".equals(strArr[0])) {
                    str2 = this.text.get("floating_menu", new Object[0]) + " " + this.text.get("floating_menu_help", new Object[0]);
                }
                if ("hide_read_receipts".equals(strArr[0])) {
                    str2 = this.text.get("hide_delivered", new Object[0]) + " " + this.text.get("hide_delivered_help", new Object[0]);
                }
                if ("chat_jump".equals(strArr[0])) {
                    str2 = this.text.get("chat_page_buttons", new Object[0]) + " " + this.text.get("chat_page_buttons_help", new Object[0]);
                }
                if ("call_captions".equals(strArr[0])) {
                    str2 = this.text.get("call_captions_heard_title", new Object[0]) + " " + this.text.get("call_captions_shown_title", new Object[0]) + " " + this.text.get("call_captions_speak", new Object[0]) + " " + this.text.get("call_captions_speak_help", new Object[0]) + " " + this.text.get("call_captions_duck", new Object[0]) + " " + this.text.get("call_captions_duck_help", new Object[0]);
                }
                if ("home_header".equals(strArr[0])) {
                    str2 = this.text.get("home_header_words", new Object[0]) + " " + this.text.get("home_header_choose", new Object[0]) + " " + this.text.get("home_header_help", new Object[]{20});
                }
                if ("hidden_words".equals(strArr[0])) {
                    str2 = this.text.get("hidden_words_words", new Object[0]) + " " + this.text.get("hidden_words_help", new Object[0]);
                }
                if ("tab_icons".equals(strArr[0])) {
                    str2 = this.text.get("tab_icons_choose", new Object[0]) + " " + this.text.get("tab_icons_help", new Object[]{20});
                    for (String str3 : TabIcons.SHOWN) {
                        str2 = str2 + " " + this.text.get("tab_icons_tab_" + str3, new Object[0]);
                    }
                }
                if ("quiet_calls".equals(strArr[0])) {
                    String str4 = this.text.get("quiet_calls_chosen", new Object[0]) + " " + this.text.get("quiet_calls_chosen_help", new Object[0]);
                    Iterator it2 = QuietCalls.recent().iterator();
                    str2 = str4;
                    while (it2.hasNext()) {
                        str2 = str2 + " " + ((String[]) it2.next())[1];
                    }
                }
                if ("call_recording".equals(strArr[0])) {
                    String str5 = this.text.get("call_recording_scope", new Object[0]) + " " + this.text.get("call_recording_scope_help", new Object[0]);
                    Iterator it3 = CallRecordings.SCOPES.iterator();
                    while (it3.hasNext()) {
                        str5 = str5 + " " + this.text.get("call_recording_scope_" + ((String) it3.next()), new Object[0]);
                    }
                    if ("chosen".equals(CallRecordings.scope())) {
                        Iterator it4 = QuietCalls.recent().iterator();
                        while (it4.hasNext()) {
                            str5 = str5 + " " + ((String[]) it4.next())[1];
                        }
                    }
                    String str6 = (str5 + " " + this.text.get("call_recording_folder", new Object[0]) + " " + this.text.get("call_recording_folder_help", new Object[0]) + " " + this.text.get("call_recording_folder_choose", new Object[0]) + " " + this.text.get("call_recording_folder_reset", new Object[0])) + " " + this.text.get("call_recording_format", new Object[0]) + " " + this.text.get("call_recording_format_help", new Object[0]);
                    Iterator it5 = CallRecordings.FORMATS.iterator();
                    while (it5.hasNext()) {
                        str6 = str6 + " " + this.text.get("call_recording_format_" + ((String) it5.next()), new Object[0]);
                    }
                    String str7 = str6 + " " + this.text.get("call_recording_tracks", new Object[0]) + " " + this.text.get("call_recording_tracks_help", new Object[0]);
                    Iterator it6 = CallRecordings.TRACK_CHOICES.iterator();
                    while (it6.hasNext()) {
                        str7 = str7 + " " + this.text.get("call_recording_tracks_" + ((String) it6.next()), new Object[0]);
                    }
                    String str8 = str7 + " " + this.text.get("call_recording_keep", new Object[0]) + " " + this.text.get("call_recording_keep_help", new Object[0]);
                    for (String str9 : CallRecordings.KEEP_CHOICES) {
                        str8 = str8 + " " + this.text.get("0".equals(str9) ? "call_recording_keep_all" : "call_recording_keep_days", new Object[]{str9});
                    }
                    str2 = str8 + " " + this.text.get("call_recording_notify", new Object[0]) + " " + this.text.get("call_recording_notify_help", new Object[0]);
                }
                if ("quiet_mode".equals(strArr[0])) {
                    str2 = this.text.get("quiet_mode_break", new Object[0]) + " " + this.text.get("quiet_mode_daily", new Object[0]) + " " + this.text.get("quiet_mode_daily_help", new Object[0]);
                    for (int i6 : QuietMode.BREAKS) {
                        str2 = str2 + " " + QuietMode.breakChoice(this.text, i6);
                    }
                }
                if ("message_log".equals(strArr[0])) {
                    String str10 = this.text.get("message_log_keep", new Object[0]);
                    for (int i7 : MessageLog.KEEP_CHOICES) {
                        str10 = str10 + " " + this.text.get("message_log_keep_" + i7, new Object[0]);
                    }
                    String str11 = str10 + " " + this.text.get("message_log_button", new Object[0]) + " " + this.text.get("message_log_button_help", new Object[0]);
                    if (Settings.installed.contains("menu_row")) {
                        str11 = str11 + " " + this.text.get("message_log_menu_row", new Object[0]) + " " + this.text.get("message_log_menu_row_help", new Object[0]);
                    }
                    str2 = ((((str11 + " " + this.text.get("message_log_chat_row", new Object[0]) + " " + this.text.get("message_log_chat_row_help", new Object[0])) + " " + this.text.get("message_log_quiet_chats", new Object[0]) + " " + this.text.get("message_log_quiet_chats_help", new Object[0])) + " " + this.text.get("message_log_keep_voice", new Object[0]) + " " + this.text.get("message_log_keep_voice_help", new Object[0])) + " " + this.text.get("message_log_keep_photos", new Object[0]) + " " + this.text.get("message_log_keep_photos_help", new Object[0])) + " " + this.text.get("message_log_keep_videos", new Object[0]) + " " + this.text.get("message_log_keep_videos_help", new Object[0]);
                    if (Build.VERSION.SDK_INT >= 29) {
                        str2 = str2 + " " + this.text.get("message_log_save_expiring", new Object[0]) + " " + this.text.get("message_log_save_expiring_help", new Object[0]);
                    }
                }
                i3 = 2;
                SettingsText settingsText = this.text;
                SettingsText settingsText2 = this.text;
                boolean zMatches = SettingsSearch.matches(listTerms, new CharSequence[]{strArr[1], strArr[2], SettingsText.english(strArr[3]), settingsText.display(settingsText.control(strArr, 1)), settingsText2.display(settingsText2.control(strArr, 2)), this.text.get(strArr[3], new Object[0]), str2});
                View view2 = this.controlRows.get(i5);
                if (zMatches) {
                    materializeControl(i5).setVisibility(0);
                    this.matchedGroups.add(strArr[3]);
                    i4++;
                    i2 = 8;
                } else if (view2 != null) {
                    i2 = 8;
                    view2.setVisibility(8);
                } else {
                    i2 = 8;
                }
            }
        }
        Button button = this.resetSearchLink;
        if (this.quickPanel == null || str.trim().length() < i3) {
            i = i2;
        } else if (SettingsSearch.matches(listTerms, new CharSequence[]{"reset default defaults restore " + this.text.get("reset_search", new Object[0]) + " " + this.text.get("quick_defaults", new Object[0])})) {
            i = 0;
        } else {
            i = i2;
        }
        button.setVisibility(i);
        renderFeatureNavigation();
        this.searchStatus.setVisibility(this.controlRows.isEmpty() ? 0 : i2);
        this.searchStatus.setText(this.text.get("none_installed", new Object[0]));
        this.emptyTitle.setText(this.text.isVietnamese() ? "Không tìm thấy cài đặt" : "No settings found");
        this.emptyHelp.setVisibility(i2);
        this.clearFilters.setVisibility(!SettingsActivity$$ExternalSyntheticBackport2.m(str) ? 0 : i2);
        LinearLayout linearLayout = this.emptyState;
        if (i4 == 0 && !this.controlRows.isEmpty()) {
            i2 = 0;
        }
        linearLayout.setVisibility(i2);
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        Bundle bundleAutoReplyDraft = this.autoReplies.autoReplyDraft();
        if (bundleAutoReplyDraft != null) {
            bundle.putBundle("auto_reply_draft", bundleAutoReplyDraft);
        }
        this.messageLog.saveState(bundle);
        this.backup.saveState(bundle);
        bundle.putString("page", this.page);
        bundle.putString("query", this.search.getText().toString());
        bundle.putInt("selection_start", this.search.getSelectionStart());
        bundle.putInt("selection_end", this.search.getSelectionEnd());
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && (currentFocus.getTag() instanceof String)) {
            bundle.putString("focused_control", (String) currentFocus.getTag());
        }
        int scrollY = this.restoreControlsScroll;
        if (scrollY < 0) {
            scrollY = this.controlsScroll.getScrollY();
        }
        bundle.putInt("controls_scroll", scrollY);
        int scrollY2 = this.restoreAppScroll;
        if (scrollY2 < 0) {
            scrollY2 = this.appScroll.getScrollY();
        }
        bundle.putInt("app_scroll", scrollY2);
        int scrollY3 = this.restoreStyleScroll;
        if (scrollY3 < 0) {
            scrollY3 = this.styleScroll.getScrollY();
        }
        bundle.putInt("style_scroll", scrollY3);
        bundle.putStringArrayList("studio_history", new ArrayList<>(this.studioHistory));
        bundle.putString("studio_category", this.activeCategory);
        bundle.putBoolean("studio_sizing", this.studioSizing);
        bundle.putInt("studio_category_scroll", this.categoryScroll);
        super.onSaveInstanceState(bundle);
    }

    private void showLicenses() {
        SettingsDialog settingsDialog = this.licenses;
        if ((settingsDialog != null && settingsDialog.dialog.isShowing()) || isFinishing() || isDestroyed()) {
            return;
        }
        this.licenses = LicenseSheet.show(this);
    }

    SettingsDialog licensesSheet() {
        return this.licenses;
    }

    void openPage(String str) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)).addCategory("android.intent.category.BROWSABLE"));
        } catch (ActivityNotFoundException e) {
            feedback(this.text.get("no_browser", new Object[0]), 1);
        } catch (SecurityException e2) {
            Log.w("HushMessenger", "The phone refused to open a web page from settings");
            feedback(this.text.get("page_blocked", new Object[0]), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logOut() {
        if (!LogOut.start(this, HostScreens.logoutRoute())) {
            feedback(this.text.get("log_out_failed", new Object[0]), 1);
        } else {
            finish();
        }
    }

    void feedback(String str, int i) {
        Toast toast2 = toast;
        if (toast2 != null) {
            toast2.cancel();
        }
        Toast toastMakeText = Toast.makeText(getApplicationContext(), str, i);
        toast = toastMakeText;
        toastMakeText.show();
    }
}
