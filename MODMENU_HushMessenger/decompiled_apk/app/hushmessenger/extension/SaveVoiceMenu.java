package app.hushmessenger.extension;

import X.19I;
import X.4f8;
import X.58O;
import X.5TT;
import X.6GK;
import X.6nO;
import X.6pz;
import X.7gM;
import X.7gd;
import X.A5h;
import X.BFb;
import X.H6k;
import X.H83;
import X.QKa;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.AudioAttachmentData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class SaveVoiceMenu {
    static final String KEY = "save_voice_menu";
    static final int POSITION = 3;
    static final int ROW_ID = 1215656808;
    private static final String ROW_MESSAGE = "rowMessage";
    static Menu menu = new Menu() { // from class: app.hushmessenger.extension.SaveVoiceMenu.1
        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public Object row(CharSequence charSequence, int i) {
            return SaveVoiceMenu.row(charSequence, i);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public int rowId(Object obj) {
            return SaveVoiceMenu.rowId(obj);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public boolean isVoice(Object obj) {
            return SaveVoiceMenu.isVoice(obj);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public Object session(Object obj) {
            return SaveVoiceMenu.session(obj);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public Uri fetch(Object obj, Object obj2) {
            return SaveVoiceMenu.fetch(obj, obj2);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public boolean addRow(Object obj, Object obj2) {
            return SaveVoiceMenu.addRow(obj, obj2);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public Object held(Object obj) {
            return SaveVoiceMenu.held(obj);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public Object sheetSession(Object obj) {
            return SaveVoiceMenu.sheetSession(obj);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public Uri voiceUri(Object obj) {
            return SaveVoiceMenu.voiceUri(obj);
        }

        @Override // app.hushmessenger.extension.SaveVoiceMenu.Menu
        public Uri fetchUri(Object obj, Uri uri) {
            return SaveVoiceMenu.fetchUri(obj, uri);
        }
    };

    interface Menu {
        boolean addRow(Object obj, Object obj2);

        Uri fetch(Object obj, Object obj2);

        Uri fetchUri(Object obj, Uri uri);

        Object held(Object obj);

        boolean isVoice(Object obj);

        Object row(CharSequence charSequence, int i);

        int rowId(Object obj);

        Object session(Object obj);

        Object sheetSession(Object obj);

        Uri voiceUri(Object obj);
    }

    static boolean addRow(Object obj, Object obj2) {
        ((H83) obj).A00((MenuDialogItem) obj2);
        return true;
    }

    static Uri fetch(Object obj, Object obj2) {
        Uri uri;
        QKa qKa = new QKa();
        FbUserSession fbUserSession = (FbUserSession) obj;
        AudioAttachmentData audioAttachmentDataA0A = ((7gd) 19I.A0F(qKa.A05.A00)).A0A((Message) obj2, (String) null);
        if (audioAttachmentDataA0A == null || (uri = audioAttachmentDataA0A.A01) == null) {
            return null;
        }
        return QKa.A00(fbUserSession, qKa, new 6GK(false, uri));
    }

    static Uri fetchUri(Object obj, Uri uri) {
        return QKa.A00((FbUserSession) obj, new QKa(), new 6GK(false, uri));
    }

    static Object held(Object obj) {
        return ((6nO) obj).A01;
    }

    static boolean isVoice(Object obj) {
        return 4f8.A00(((7gd) 19I.A0F(new QKa().A05.A00)).A08, (Message) obj) == 5TT.A03;
    }

    static Object row(CharSequence charSequence, int i) {
        H6k h6k = new H6k();
        h6k.A03 = i;
        h6k.A06 = charSequence;
        h6k.A02 = 2132607367;
        h6k.A07 = "save_video";
        return new MenuDialogItem(h6k);
    }

    static int rowId(Object obj) {
        return ((MenuDialogItem) obj).A03;
    }

    static Object session(Object obj) {
        return ((7gM) ((A5h) obj).A00).A06;
    }

    static Object sheetSession(Object obj) {
        return ((6pz) ((6nO) obj).A03).A00;
    }

    static Uri voiceUri(Object obj) {
        if (!(obj instanceof BFb)) {
            return null;
        }
        58O r0 = ((BFb) obj).BTQ();
        if (r0 instanceof 58O) {
            return r0.A01;
        }
        return null;
    }

    private SaveVoiceMenu() {
    }

    public static void sheetRow(Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        Object objRow;
        if (obj != null) {
            try {
                if (Build.VERSION.SDK_INT < 29 || !Settings.enabled(KEY) || menu.voiceUri(obj2) == null || (objRow = menu.row(label(), ROW_ID)) == null) {
                    return;
                }
                menu.addRow(obj, objRow);
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't add the voice message Save row", th);
            }
        }
    }

    public static boolean sheetClicked(Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        if (!ours(obj2)) {
            return false;
        }
        final Context context = Settings.appContext;
        if (context == null) {
            return true;
        }
        try {
            final Object objSheetSession = menu.sheetSession(obj);
            final Uri uriVoiceUri = menu.voiceUri(menu.held(obj));
            if (objSheetSession == null || uriVoiceUri == null) {
                throw new IllegalStateException("The sheet has no voice message or account");
            }
            VoiceMessages.copies.execute(new Runnable() { // from class: app.hushmessenger.extension.SaveVoiceMenu$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    SaveVoiceMenu.saveVoice(context, objSheetSession, uriVoiceUri);
                }
            });
            return true;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't start saving a voice message", th);
            done(context, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void saveVoice(Context context, Object obj, Uri uri) throws PackageManager.NameNotFoundException {
        boolean z = false;
        try {
            if (!VoiceMessages.onPhone(uri)) {
                uri = menu.fetchUri(obj, uri);
            }
            if (VoiceMessages.onPhone(uri) && VoiceMessages.keep(context, uri, true)) {
                z = true;
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't save a voice message", th);
        }
        done(context, z);
    }

    public static List<Object> rows(List<Object> list, Object obj) throws PackageManager.NameNotFoundException {
        Object objMessage;
        if (list != null) {
            try {
                if (Build.VERSION.SDK_INT >= 29 && Settings.enabled(KEY) && (objMessage = message(obj)) != null && menu.isVoice(objMessage)) {
                    for (Object obj2 : list) {
                        if (obj2 != null && menu.rowId(obj2) == ROW_ID) {
                            return list;
                        }
                    }
                    Object objRow = menu.row(label(), ROW_ID);
                    if (objRow == null) {
                        return list;
                    }
                    ArrayList arrayList = new ArrayList(list);
                    arrayList.add(Math.min(POSITION, arrayList.size()), objRow);
                    return arrayList;
                }
                return list;
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't add the voice message Save row", th);
                return list;
            }
        }
        return list;
    }

    public static boolean clicked(Object obj, Object obj2, Object obj3) throws PackageManager.NameNotFoundException {
        if (!ours(obj2)) {
            return false;
        }
        final Context context = Settings.appContext;
        if (context == null) {
            return true;
        }
        try {
            final Object objMessage = message(obj3);
            final Object objSession = menu.session(obj);
            if (objMessage == null || objSession == null) {
                throw new IllegalStateException("The menu has no message or account");
            }
            VoiceMessages.copies.execute(new Runnable() { // from class: app.hushmessenger.extension.SaveVoiceMenu$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    SaveVoiceMenu.save(context, objSession, objMessage);
                }
            });
            return true;
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't start saving a voice message", th);
            done(context, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void save(Context context, Object obj, Object obj2) throws PackageManager.NameNotFoundException {
        boolean z = false;
        try {
            Uri uriFetch = menu.fetch(obj, obj2);
            if (VoiceMessages.onPhone(uriFetch) && VoiceMessages.keep(context, uriFetch, true)) {
                z = true;
            }
        } catch (Throwable th) {
            Settings.hookFailedPrivately(KEY, "Can't save a voice message", th);
        }
        done(context, z);
    }

    private static boolean ours(Object obj) throws PackageManager.NameNotFoundException {
        if (obj != null) {
            try {
                if (menu.rowId(obj) == ROW_ID) {
                    return true;
                }
            } catch (Throwable th) {
                Settings.hookFailed(KEY, "Can't read a chat menu row", th);
                return false;
            }
        }
        return false;
    }

    private static void done(final Context context, final boolean z) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: app.hushmessenger.extension.SaveVoiceMenu$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SaveVoiceMenu.lambda$2(context, z);
            }
        });
    }

    static /* synthetic */ void lambda$2(Context context, boolean z) {
        SettingsText settingsText = new SettingsText(context);
        Toast.makeText(context, z ? settingsText.get("save_voice_menu_saved", VoiceMessages.SharedAudio.folder()) : settingsText.get("save_voice_menu_failed", new Object[0]), 0).show();
    }

    private static Object message(Object obj) {
        if (obj instanceof Bundle) {
            return ((Bundle) obj).getParcelable(ROW_MESSAGE);
        }
        return null;
    }

    private static String label() {
        Context context = Settings.appContext;
        return context == null ? SettingsText.ENGLISH.get("save_voice_menu_row") : new SettingsText(context).get("save_voice_menu_row", new Object[0]);
    }
}
