package app.hushmessenger.extension;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class LinkPlayerSheet {
    static final int ENDED = 0;
    static final int FADE_ANIMATION_MS = 220;
    static final long FADE_MS = 2000;
    static final int PAUSED = 2;
    static final int PLAYING = 1;
    static final long POLL_MS = 500;
    static volatile Jar cookies = new Jar() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda9
        @Override // app.hushmessenger.extension.LinkPlayerSheet.Jar
        public final void clear() throws PackageManager.NameNotFoundException {
            LinkPlayerSheet.clearBrowserState();
        }
    };
    static volatile LinkPlayerSheet showing;
    View buttons;
    ImageView centre;
    boolean closed;
    private final Context context;
    Dialog dialog;
    private final LinkPlayer.Embed embed;
    boolean fadeWaiting;
    WebView frame;
    boolean fullScreen;
    private final Uri link;
    int loads;
    boolean onFallback;
    View root;
    FrameLayout stage;
    private final SettingsText text;
    TextView title;
    private final Handler handler = new Handler(Looper.getMainLooper());
    int state = -1;
    String videoTitle = "";
    private final Runnable fade = new AnonymousClass1();

    interface Jar {
        void clear();
    }

    private LinkPlayerSheet(Context context, Uri uri, LinkPlayer.Embed embed) {
        this.context = context;
        this.link = uri;
        this.embed = embed;
        this.text = new SettingsText(context);
    }

    static boolean show(Context context, Uri uri, LinkPlayer.Embed embed) throws PackageManager.NameNotFoundException {
        if (context == null || uri == null || embed == null || Looper.myLooper() != Looper.getMainLooper()) {
            return false;
        }
        Activity activity = ChatJump.activity(context);
        if (activity != null && (activity.isFinishing() || activity.isDestroyed())) {
            return false;
        }
        LinkPlayerSheet linkPlayerSheet = showing;
        if (linkPlayerSheet != null) {
            linkPlayerSheet.close();
        }
        LinkPlayerSheet linkPlayerSheet2 = new LinkPlayerSheet(context, uri, embed);
        if (!linkPlayerSheet2.open()) {
            return false;
        }
        showing = linkPlayerSheet2;
        return true;
    }

    private boolean open() throws PackageManager.NameNotFoundException {
        try {
            cookies.clear();
            Dialog dialog = new Dialog(this.context, MaterialYouTheme.chatDialogTheme());
            dialog.setContentView(card());
            dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) throws PackageManager.NameNotFoundException {
                    this.f$0.m146lambda$1$apphushmessengerextensionLinkPlayerSheet(dialogInterface);
                }
            });
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return this.f$0.m147lambda$2$apphushmessengerextensionLinkPlayerSheet(dialogInterface, i, keyEvent);
                }
            });
            this.dialog = dialog;
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(-1, -2);
            }
            ChatJump.showOverChat(dialog, this.context);
            if (!dialog.isShowing()) {
                dialog.dismiss();
                return false;
            }
            load(this.embed.page);
            poll();
            showButtons();
            return true;
        } catch (LinkageError | RuntimeException e) {
            Settings.hookFailed("link_player", "Can't open the video link player", e);
            release();
            return false;
        }
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-LinkPlayerSheet, reason: not valid java name */
    /* synthetic */ void m146lambda$1$apphushmessengerextensionLinkPlayerSheet(DialogInterface dialogInterface) throws PackageManager.NameNotFoundException {
        release();
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-LinkPlayerSheet, reason: not valid java name */
    /* synthetic */ boolean m147lambda$2$apphushmessengerextensionLinkPlayerSheet(DialogInterface dialogInterface, int i, KeyEvent keyEvent) throws PackageManager.NameNotFoundException {
        if (i != 4 || keyEvent.getAction() != 1 || !this.fullScreen) {
            return false;
        }
        setFullScreen(false);
        return true;
    }

    private float density() {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        if (displayMetrics.density <= 0.0f) {
            return 1.0f;
        }
        return displayMetrics.density;
    }

    private int dp(int i) {
        return Math.round(i * density());
    }

    private View card() {
        LinearLayout linearLayout = new LinearLayout(this.context);
        this.root = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(16), dp(16), dp(16), dp(16));
        this.title = new TextView(this.context);
        this.title.setMaxLines(1);
        this.title.setEllipsize(TextUtils.TruncateAt.END);
        this.title.setTextSize(15.0f);
        this.title.setTextColor(MaterialYouTheme.chatIsLight() ? -14934495 : -1775893);
        this.title.setText(this.embed.platform);
        linearLayout.addView(this.title, new LinearLayout.LayoutParams(-1, -2));
        this.stage = new FrameLayout(this.context);
        this.stage.setBackgroundColor(-16777216);
        this.stage.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m148lambda$3$apphushmessengerextensionLinkPlayerSheet(view);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(10);
        linearLayout.addView(this.stage, layoutParams);
        this.frame = buildFrame();
        this.stage.addView(this.frame, new FrameLayout.LayoutParams(-1, -1));
        this.buttons = buildButtons();
        this.stage.addView(this.buttons, new FrameLayout.LayoutParams(-1, -1));
        return linearLayout;
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-LinkPlayerSheet, reason: not valid java name */
    /* synthetic */ void m148lambda$3$apphushmessengerextensionLinkPlayerSheet(View view) {
        showButtons();
    }

    private void sizeStage() {
        if (this.stage == null) {
            return;
        }
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        ViewGroup.LayoutParams layoutParams = this.stage.getLayoutParams();
        if (this.fullScreen) {
            layoutParams.height = displayMetrics.heightPixels;
        } else {
            int iDp = displayMetrics.widthPixels - dp(32);
            layoutParams.height = "TikTok".equals(this.embed.platform) || "Instagram".equals(this.embed.platform) ? Math.min(Math.round((iDp * 16.0f) / 9.0f), Math.round(displayMetrics.heightPixels * 0.7f)) : Math.round((iDp * 9.0f) / 16.0f);
        }
        this.stage.setLayoutParams(layoutParams);
    }

    private WebView buildFrame() throws PackageManager.NameNotFoundException {
        WebView webView = new WebView(this.context);
        webView.setBackgroundColor(-16777216);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setDomStorageEnabled(false);
        settings.setDatabaseEnabled(false);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setGeolocationEnabled(false);
        settings.setCacheMode(2);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        settings.setSaveFormData(false);
        if (Build.VERSION.SDK_INT >= 29) {
            settings.setForceDark(2);
        }
        try {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, false);
        } catch (LinkageError | RuntimeException e) {
            Settings.hookFailedPrivately("link_player", "No cookie jar for the video frame", e);
        }
        webView.setWebViewClient(new WebViewClient() { // from class: app.hushmessenger.extension.LinkPlayerSheet.2
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) throws PackageManager.NameNotFoundException {
                if (webResourceRequest == null || !webResourceRequest.isForMainFrame() || LinkPlayerSheet.this.onEmbedHost(webResourceRequest.getUrl())) {
                    return false;
                }
                LinkPlayerSheet.this.handOff(webResourceRequest.getUrl());
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, WebResourceRequest webResourceRequest, WebResourceError webResourceError) throws PackageManager.NameNotFoundException {
                if (webResourceRequest == null || webResourceRequest.isForMainFrame() || LinkPlayerSheet.this.onEmbedHost(webResourceRequest.getUrl())) {
                    LinkPlayerSheet.this.loadFailed();
                }
            }
        });
        return webView;
    }

    boolean onEmbedHost(Uri uri) {
        String strHost = LinkPlayer.host(uri);
        return !strHost.isEmpty() && strHost.equals(LinkPlayer.host(Uri.parse(currentHost())));
    }

    String currentHost() {
        return (!this.onFallback || this.embed.fallbackPage == null) ? this.embed.host : "https://www.youtube.com";
    }

    private View buildButtons() {
        FrameLayout frameLayout = new FrameLayout(this.context);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m149lambda$4$apphushmessengerextensionLinkPlayerSheet(view);
            }
        });
        if (this.embed.ownControls) {
            this.centre = new ImageView(this.context);
            this.centre.setImageDrawable(new PlayerIcon(0));
            this.centre.setBackground(pill());
            int iDp = dp(14);
            this.centre.setPadding(iDp, iDp, iDp, iDp);
            this.centre.setContentDescription(this.text.get("link_player_play", new Object[0]));
            this.centre.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m150lambda$5$apphushmessengerextensionLinkPlayerSheet(view);
                }
            });
            frameLayout.addView(this.centre, new FrameLayout.LayoutParams(dp(64), dp(64), 17));
        }
        TextView textView = new TextView(this.context);
        textView.setText(this.text.get("link_player_open", this.embed.platform));
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setBackground(pill());
        textView.setCompoundDrawablePadding(dp(6));
        Drawable drawableIcon = SettingsIcons.icon(this.context, "iVBORw0KGgoAAAANSUhEUgAAAGAAAABgCAYAAADimHc4AAABZUlEQVR4Ae3dAWZDURQG4UKDLqUByDoTrWyjXUDJLpJtBClAaA/wABXIqHzDD8DLDJfAvU8AAAAAAADADaxnu9lp9j37ufP+ovmeO7Ca7WfX+/9IAVazQyddgH0nXIB1e+wIsGuFC3BshQtwCWULEHxAwWZ2FuAfyBcgkC9AIV+AXr4AvfyzAK38jQCl/EGAUL4AoXwBQvkChPIFCOULEMoXIJQvQChfgFC+AKF8AUL5AoTyBajkB3QByO8DkN8HIL8P0MsXoJcvQC9fgF6+AL18f8QC+QIk8gXo5QvQyxegly9AL1+AXr4AvXwBevkC9PIF+GzlC/AyO2TyBVgiZPIFWCJk8gVYIlTyBVgifATyBWgRoEcAAQQQQAABBBBAAAEEEEAAAW6/uNUu7dXFdmwv77Ztd329XWev3QMO9jYbiidM7Gv2PBuCR3we/Nh5L+T3z1h1u8xOs+0tZz4AAAAAAADwC/GfGG4UuEtlAAAAAElFTkSuQmCC", -1);
        drawableIcon.setBounds(0, 0, dp(16), dp(16));
        textView.setCompoundDrawables(drawableIcon, null, null, null);
        textView.setPadding(dp(12), dp(8), dp(12), dp(8));
        textView.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException {
                this.f$0.m151lambda$6$apphushmessengerextensionLinkPlayerSheet(view);
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388691);
        layoutParams.leftMargin = dp(10);
        layoutParams.bottomMargin = dp(10);
        frameLayout.addView(textView, layoutParams);
        ImageView imageView = new ImageView(this.context);
        imageView.setImageDrawable(new PlayerIcon(3));
        imageView.setBackground(pill());
        int iDp2 = dp(9);
        imageView.setPadding(iDp2, iDp2, iDp2, iDp2);
        imageView.setContentDescription(this.text.get("link_player_full_screen", new Object[0]));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException {
                this.f$0.m152lambda$7$apphushmessengerextensionLinkPlayerSheet(view);
            }
        });
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dp(38), dp(38), 8388693);
        layoutParams2.rightMargin = dp(10);
        layoutParams2.bottomMargin = dp(10);
        frameLayout.addView(imageView, layoutParams2);
        return frameLayout;
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-LinkPlayerSheet, reason: not valid java name */
    /* synthetic */ void m149lambda$4$apphushmessengerextensionLinkPlayerSheet(View view) {
        showButtons();
    }

    /* JADX INFO: renamed from: lambda$5$app-hushmessenger-extension-LinkPlayerSheet, reason: not valid java name */
    /* synthetic */ void m150lambda$5$apphushmessengerextensionLinkPlayerSheet(View view) {
        toggle();
    }

    /* JADX INFO: renamed from: lambda$6$app-hushmessenger-extension-LinkPlayerSheet, reason: not valid java name */
    /* synthetic */ void m151lambda$6$apphushmessengerextensionLinkPlayerSheet(View view) throws PackageManager.NameNotFoundException {
        handOff(this.link);
    }

    /* JADX INFO: renamed from: lambda$7$app-hushmessenger-extension-LinkPlayerSheet, reason: not valid java name */
    /* synthetic */ void m152lambda$7$apphushmessengerextensionLinkPlayerSheet(View view) throws PackageManager.NameNotFoundException {
        setFullScreen(!this.fullScreen);
    }

    private Drawable pill() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dp(20));
        gradientDrawable.setColor(-1728053248);
        return gradientDrawable;
    }

    private void load(String str) {
        if (this.frame == null) {
            return;
        }
        this.loads++;
        sizeStage();
        if (!this.embed.ownControls) {
            this.frame.loadUrl(str);
        } else {
            this.frame.loadDataWithBaseURL(currentHost(), youtubeDocument(str), "text/html", "utf-8", null);
        }
    }

    static String youtubeDocument(String str) {
        return "<!doctype html><html><head><meta charset='utf-8'><meta name='viewport' content='width=device-width,initial-scale=1'><style>html,body{margin:0;padding:0;background:#000;height:100%;overflow:hidden}iframe{border:0;width:100%;height:100%;display:block}</style></head><body><iframe id='f' allow='autoplay; encrypted-media' allowfullscreen src='" + str + "'></iframe><script>var f=document.getElementById('f'),st=-1,ttl='';function send(n,a){try{f.contentWindow.postMessage(JSON.stringify({event:'command',func:n,args:a||[]}),'*');}catch(e){}}window.addEventListener('message',function(e){try{var d=JSON.parse(e.data);if(d.event==='onStateChange'){st=d.info;}else if(d.event==='infoDelivery'&&d.info){if(typeof d.info.playerState==='number'){st=d.info.playerState;}if(d.info.videoData&&d.info.videoData.title){ttl=d.info.videoData.title;}}}catch(x){}});f.addEventListener('load',function(){try{f.contentWindow.postMessage(JSON.stringify({event:'listening'}),'*');}catch(e){}});function hushPlay(){send('playVideo');}function hushPause(){send('pauseVideo');}function hushReplay(){send('seekTo',[0,true]);send('playVideo');}function hushStatus(){return st+'\\u0001'+ttl;}</script></body></html>";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void poll() {
        if (this.closed || this.frame == null || !this.embed.ownControls) {
            return;
        }
        this.frame.evaluateJavascript("hushStatus()", new ValueCallback() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                this.f$0.onStatus((String) obj);
            }
        });
        this.handler.postDelayed(new Runnable() { // from class: app.hushmessenger.extension.LinkPlayerSheet$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.poll();
            }
        }, POLL_MS);
    }

    void onStatus(String str) {
        if (str == null) {
            return;
        }
        if (str.length() >= 2 && str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"").replace("\\\\", "\\");
        }
        if ("null".equals(str)) {
            return;
        }
        String strReplace = str.replace("\\u0001", "\u0001");
        int iIndexOf = strReplace.indexOf(1);
        String strSubstring = iIndexOf < 0 ? strReplace : strReplace.substring(0, iIndexOf);
        String strSubstring2 = iIndexOf < 0 ? "" : strReplace.substring(iIndexOf + 1);
        int i = this.state;
        try {
            this.state = Integer.parseInt(strSubstring.trim());
            if (!strSubstring2.isEmpty() && !strSubstring2.equals(this.videoTitle)) {
                this.videoTitle = strSubstring2;
                if (this.title != null) {
                    this.title.setText(strSubstring2);
                }
            }
            if (this.state != i) {
                onStateChanged();
            }
        } catch (NumberFormatException e) {
        }
    }

    private void onStateChanged() {
        int i;
        String str;
        if (this.centre != null) {
            ImageView imageView = this.centre;
            if (this.state == 0) {
                i = 2;
            } else {
                i = this.state == 1 ? 1 : 0;
            }
            imageView.setImageDrawable(new PlayerIcon(i));
            ImageView imageView2 = this.centre;
            SettingsText settingsText = this.text;
            if (this.state == 0) {
                str = "link_player_replay";
            } else {
                str = this.state == 1 ? "link_player_pause" : "link_player_play";
            }
            imageView2.setContentDescription(settingsText.get(str, new Object[0]));
        }
        if (this.state != 1) {
            keepButtons();
        } else {
            showButtons();
        }
    }

    private void toggle() {
        if (this.frame == null) {
            return;
        }
        if (this.state == 0) {
            this.frame.evaluateJavascript("hushReplay()", null);
        } else if (this.state == 1) {
            this.frame.evaluateJavascript("hushPause()", null);
        } else {
            this.frame.evaluateJavascript("hushPlay()", null);
        }
        showButtons();
    }

    void showButtons() {
        if (this.buttons == null) {
            return;
        }
        this.handler.removeCallbacks(this.fade);
        this.fadeWaiting = false;
        this.buttons.setAlpha(1.0f);
        this.buttons.setVisibility(0);
        if (!this.embed.ownControls || this.state == 1) {
            this.handler.postDelayed(this.fade, FADE_MS);
            this.fadeWaiting = true;
        }
    }

    private void keepButtons() {
        if (this.buttons == null) {
            return;
        }
        this.handler.removeCallbacks(this.fade);
        this.fadeWaiting = false;
        this.buttons.setAlpha(1.0f);
        this.buttons.setVisibility(0);
    }

    /* JADX INFO: renamed from: app.hushmessenger.extension.LinkPlayerSheet$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LinkPlayerSheet.this.fadeWaiting = false;
            if (LinkPlayerSheet.this.closed || LinkPlayerSheet.this.buttons == null) {
                return;
            }
            LinkPlayerSheet.this.buttons.animate().alpha(0.0f).setDuration(220L).withEndAction(new Runnable() { // from class: app.hushmessenger.extension.LinkPlayerSheet$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m153lambda$0$apphushmessengerextensionLinkPlayerSheet$1();
                }
            });
        }

        /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-LinkPlayerSheet$1, reason: not valid java name */
        /* synthetic */ void m153lambda$0$apphushmessengerextensionLinkPlayerSheet$1() {
            if (LinkPlayerSheet.this.closed || LinkPlayerSheet.this.buttons == null || LinkPlayerSheet.this.buttons.getAlpha() != 0.0f) {
                return;
            }
            LinkPlayerSheet.this.buttons.setVisibility(4);
        }
    }

    void setFullScreen(boolean z) throws PackageManager.NameNotFoundException {
        if (this.fullScreen == z || this.dialog == null) {
            return;
        }
        this.fullScreen = z;
        sizeStage();
        if (this.title != null) {
            this.title.setVisibility(z ? 8 : 0);
        }
        int iDp = z ? 0 : dp(16);
        if (this.root != null) {
            this.root.setPadding(iDp, iDp, iDp, iDp);
        }
        Window window = this.dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, z ? -1 : -2);
            systemBars(window, z);
        }
        showButtons();
    }

    private void systemBars(Window window, boolean z) throws PackageManager.NameNotFoundException {
        int i;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController insetsController = window.getInsetsController();
                if (insetsController == null) {
                    return;
                }
                if (z) {
                    insetsController.hide(WindowInsets.Type.systemBars());
                } else {
                    insetsController.show(WindowInsets.Type.systemBars());
                }
            } else {
                View decorView = window.getDecorView();
                if (z) {
                    i = 2054;
                } else {
                    i = 0;
                }
                decorView.setSystemUiVisibility(i);
            }
        } catch (LinkageError | RuntimeException e) {
            Settings.hookFailedPrivately("link_player", "Can't hide the bars for the video", e);
        }
    }

    void loadFailed() throws PackageManager.NameNotFoundException {
        if (this.closed) {
            return;
        }
        if (!this.onFallback && this.embed.fallbackPage != null) {
            this.onFallback = true;
            load(this.embed.fallbackPage);
        } else {
            handOff(this.link);
        }
    }

    void handOff(Uri uri) throws PackageManager.NameNotFoundException {
        close();
        try {
            if (uri == null) {
                uri = this.link;
            }
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            intent.addFlags(268435456);
            this.context.startActivity(intent);
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately("link_player", "Nothing on the phone opens that link", e);
        }
    }

    void close() throws PackageManager.NameNotFoundException {
        if (this.dialog != null && this.dialog.isShowing()) {
            this.dialog.dismiss();
        }
        release();
    }

    void release() throws PackageManager.NameNotFoundException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.fadeWaiting = false;
        this.handler.removeCallbacksAndMessages(null);
        if (this.frame != null) {
            try {
                this.frame.stopLoading();
                this.frame.loadUrl("about:blank");
                this.frame.clearHistory();
                this.frame.clearCache(true);
                ViewGroup viewGroup = (ViewGroup) this.frame.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.frame);
                }
                this.frame.destroy();
            } catch (LinkageError | RuntimeException e) {
                Settings.hookFailedPrivately("link_player", "Can't tear down the video frame", e);
            }
            this.frame = null;
        }
        cookies.clear();
        if (showing == this) {
            showing = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearBrowserState() throws PackageManager.NameNotFoundException {
        try {
            CookieManager cookieManager = CookieManager.getInstance();
            cookieManager.removeAllCookies(null);
            cookieManager.flush();
            WebStorage.getInstance().deleteAllData();
        } catch (LinkageError | RuntimeException e) {
            Settings.hookFailedPrivately("link_player", "Can't empty the video frame's jar", e);
        }
    }

    static final class PlayerIcon extends Drawable {
        static final int FULL_SCREEN = 3;
        static final int PAUSE = 1;
        static final int PLAY = 0;
        static final int REPLAY = 2;
        private final Paint paint = new Paint(1);
        private final int shape;

        PlayerIcon(int i) {
            this.shape = i;
            this.paint.setColor(-1);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            float fWidth = bounds.width();
            float fHeight = bounds.height();
            float f = bounds.left + (fWidth / 2.0f);
            float f2 = bounds.top + (fHeight / 2.0f);
            float fMax = Math.max(2.0f, Math.min(fWidth, fHeight) / 10.0f);
            switch (this.shape) {
                case 0:
                    Path path = new Path();
                    float f3 = 0.3f * fWidth;
                    path.moveTo(bounds.left + f3, bounds.top + (fHeight * 0.2f));
                    path.lineTo(bounds.left + (fWidth * 0.82f), f2);
                    path.lineTo(bounds.left + f3, bounds.top + (0.8f * fHeight));
                    path.close();
                    this.paint.setStyle(Paint.Style.FILL);
                    canvas.drawPath(path, this.paint);
                    break;
                case 1:
                    this.paint.setStyle(Paint.Style.FILL);
                    float f4 = fWidth * 0.17f;
                    float f5 = f4 * 1.6f;
                    float f6 = fHeight * 0.2f;
                    float f7 = 0.4f * f4;
                    float f8 = fHeight * 0.8f;
                    canvas.drawRect(f - f5, bounds.top + f6, f - f7, bounds.top + f8, this.paint);
                    canvas.drawRect(f + f7, bounds.top + f6, f + f5, bounds.top + f8, this.paint);
                    break;
                case 2:
                    this.paint.setStyle(Paint.Style.STROKE);
                    this.paint.setStrokeWidth(fMax);
                    this.paint.setStrokeCap(Paint.Cap.ROUND);
                    float fMin = Math.min(fWidth, fHeight) * 0.3f;
                    canvas.drawArc(f - fMin, f2 - fMin, f + fMin, f2 + fMin, 300.0f, 300.0f, false, this.paint);
                    Path path2 = new Path();
                    float f9 = 0.2f * fMin;
                    float f10 = 1.1f * fMin;
                    path2.moveTo(f + f9, f2 - f10);
                    path2.lineTo(f10 + f, f2 - (0.9f * fMin));
                    path2.lineTo(f + (fMin * 0.5f), f2 - f9);
                    path2.close();
                    this.paint.setStyle(Paint.Style.FILL);
                    canvas.drawPath(path2, this.paint);
                    break;
                default:
                    this.paint.setStyle(Paint.Style.STROKE);
                    this.paint.setStrokeWidth(fMax);
                    this.paint.setStrokeCap(Paint.Cap.ROUND);
                    float fMin2 = Math.min(fWidth, fHeight) * 0.22f;
                    float fMin3 = Math.min(fWidth, fHeight) * 0.2f;
                    float f11 = bounds.left + fMin2;
                    float f12 = bounds.top + fMin2;
                    float f13 = bounds.right - fMin2;
                    float f14 = bounds.bottom - fMin2;
                    float f15 = f11 + fMin3;
                    canvas.drawLine(f11, f12, f15, f12, this.paint);
                    float f16 = f12 + fMin3;
                    canvas.drawLine(f11, f12, f11, f16, this.paint);
                    float f17 = f13 - fMin3;
                    canvas.drawLine(f13, f12, f17, f12, this.paint);
                    canvas.drawLine(f13, f12, f13, f16, this.paint);
                    canvas.drawLine(f11, f14, f15, f14, this.paint);
                    float f18 = f14 - fMin3;
                    canvas.drawLine(f11, f14, f11, f18, this.paint);
                    canvas.drawLine(f13, f14, f17, f14, this.paint);
                    canvas.drawLine(f13, f14, f13, f18, this.paint);
                    break;
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.paint.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }
}
