package app.hushmessenger.extension;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ChatNotifications {
    private ChatNotifications() {
    }

    static StatusBarNotification find(Context context, String str) {
        NotificationManager notificationManager;
        StatusBarNotification statusBarNotification = null;
        if (context == null || str == null || str.isEmpty() || (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) == null) {
            return null;
        }
        for (StatusBarNotification statusBarNotification2 : notificationManager.getActiveNotifications()) {
            if (str.equals(statusBarNotification2.getTag()) && (statusBarNotification == null || statusBarNotification2.getPostTime() > statusBarNotification.getPostTime())) {
                statusBarNotification = statusBarNotification2;
            }
        }
        return statusBarNotification;
    }

    static String[] showing(Context context, String str) {
        Line line = line(context, str);
        if (line == null || line.text == null) {
            return null;
        }
        return new String[]{line.shown.getTag(), line.text};
    }

    static final class Line {
        final Uri data;
        final String sender;
        final StatusBarNotification shown;
        final String text;
        final long time;
        final String type;

        Line(StatusBarNotification statusBarNotification, String str, String str2, Uri uri, String str3, long j) {
            this.shown = statusBarNotification;
            this.text = str;
            this.sender = str2;
            this.data = uri;
            this.type = str3;
            this.time = j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00be  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00eb A[SYNTHETIC] */
    static Line line(Context context, String str) {
        NotificationManager notificationManager;
        Bundle bundle;
        Bundle bundle2;
        CharSequence charSequence;
        String strSenderOf;
        String str2;
        String string;
        Object obj;
        if (context == null || str == null || str.isEmpty() || (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) == null) {
            return null;
        }
        for (StatusBarNotification statusBarNotification : notificationManager.getActiveNotifications()) {
            Bundle bundle3 = statusBarNotification.getNotification().extras;
            if (bundle3 != null && statusBarNotification.getTag() != null) {
                Parcelable[] parcelableArray = bundle3.getParcelableArray("android.messages");
                if (parcelableArray != null) {
                    bundle = null;
                    bundle2 = null;
                    for (Parcelable parcelable : parcelableArray) {
                        if (parcelable instanceof Bundle) {
                            bundle2 = (Bundle) parcelable;
                            Bundle bundle4 = bundle2.getBundle("extras");
                            if (bundle4 == null) {
                                obj = null;
                            } else {
                                obj = bundle4.get("msgId");
                            }
                            if (obj != null && str.equals(String.valueOf(obj))) {
                                bundle = bundle2;
                            }
                        }
                    }
                } else {
                    bundle = null;
                    bundle2 = null;
                }
                Object obj2 = bundle3.get("msgId");
                if (bundle == null && obj2 != null && str.equals(String.valueOf(obj2))) {
                    if (bundle2 == null) {
                        CharSequence charSequence2 = bundle3.getCharSequence("android.text");
                        if (charSequence2 != null) {
                            return new Line(statusBarNotification, charSequence2.toString(), null, null, null, 0L);
                        }
                    } else {
                        bundle = bundle2;
                        if (bundle == null) {
                            charSequence = bundle.getCharSequence("text");
                            strSenderOf = senderOf(bundle);
                            if (strSenderOf == null) {
                                str2 = strSenderOf;
                            } else {
                                str2 = strSenderOf;
                            }
                            Parcelable parcelable2 = bundle.getParcelable("uri");
                            if (charSequence == null) {
                                string = null;
                            } else {
                                string = charSequence.toString();
                            }
                            return new Line(statusBarNotification, string, str2, parcelable2 instanceof Uri ? (Uri) parcelable2 : null, bundle.getString("type"), bundle.getLong("time"));
                        }
                    }
                } else if (bundle == null) {
                    charSequence = bundle.getCharSequence("text");
                    strSenderOf = senderOf(bundle);
                    if (strSenderOf == null && strSenderOf.equals(selfName(bundle3))) {
                        str2 = null;
                    } else {
                        str2 = strSenderOf;
                    }
                    Parcelable parcelable3 = bundle.getParcelable("uri");
                    if (charSequence == null) {
                        string = null;
                    } else {
                        string = charSequence.toString();
                    }
                    return new Line(statusBarNotification, string, str2, parcelable3 instanceof Uri ? (Uri) parcelable3 : null, bundle.getString("type"), bundle.getLong("time"));
                }
            }
        }
        return null;
    }

    static String sender(Notification notification, String str, String str2) {
        String str3;
        String str4;
        boolean z;
        Bundle bundle;
        String strSenderOf;
        Bundle bundle2 = notification.extras;
        if (bundle2 == null) {
            return null;
        }
        Parcelable[] parcelableArray = bundle2.getParcelableArray("android.messages");
        String strSelfName = selfName(bundle2);
        int i = 0;
        if (parcelableArray == null) {
            str3 = null;
            str4 = null;
            z = false;
        } else {
            int length = parcelableArray.length;
            str3 = null;
            str4 = null;
            int i2 = 0;
            z = false;
            while (i < length) {
                Parcelable parcelable = parcelableArray[i];
                if ((parcelable instanceof Bundle) && (strSenderOf = senderOf((bundle = (Bundle) parcelable))) != null && !strSenderOf.equals(strSelfName)) {
                    CharSequence charSequence = bundle.getCharSequence("text");
                    if (str != null && charSequence != null && str.contentEquals(charSequence)) {
                        if (str3 == null) {
                            str3 = strSenderOf;
                        } else if (!str3.equals(strSenderOf)) {
                            i2 = 1;
                        }
                    }
                    if (str4 == null) {
                        str4 = strSenderOf;
                    } else if (!str4.equals(strSenderOf)) {
                        z = true;
                    }
                }
                i++;
            }
            i = i2;
        }
        if (str3 != null && i == 0) {
            return str3;
        }
        if (str2 == null || !oneToOne(str2)) {
            return null;
        }
        if (str4 != null && !z) {
            return str4;
        }
        CharSequence charSequence2 = bundle2.getCharSequence("android.title");
        if (charSequence2 == null || charSequence2.length() == 0) {
            return null;
        }
        return charSequence2.toString();
    }

    static boolean oneToOne(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.contains("ONE_TO_ONE") || str.equals("MARKETPLACE");
    }

    static String conversation(Notification notification) {
        Bundle bundle = notification.extras;
        CharSequence charSequence = bundle == null ? null : bundle.getCharSequence("android.conversationTitle");
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        return charSequence.toString();
    }

    private static String selfName(Bundle bundle) {
        Object obj = bundle.get("android.messagingUser");
        CharSequence name = obj instanceof Person ? ((Person) obj).getName() : null;
        if (name == null) {
            name = bundle.getCharSequence("android.selfDisplayName");
        }
        if (name == null || name.length() == 0) {
            return null;
        }
        return name.toString();
    }

    private static String senderOf(Bundle bundle) {
        CharSequence charSequence;
        Object obj = bundle.get("sender_person");
        if (obj instanceof Person) {
            charSequence = ((Person) obj).getName();
        } else {
            charSequence = obj instanceof Bundle ? ((Bundle) obj).getCharSequence("name") : null;
        }
        if (charSequence == null) {
            charSequence = bundle.getCharSequence("sender");
        }
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        return charSequence.toString();
    }

    static boolean reply(Context context, Notification notification, String str) throws PendingIntent.CanceledException {
        if (notification.actions == null) {
            return false;
        }
        Notification.Action action = null;
        for (Notification.Action action2 : notification.actions) {
            if (action2.actionIntent != null && acceptsText(action2.getRemoteInputs()) && (action == null || action2.getSemanticAction() == 1)) {
                action = action2;
            }
        }
        if (action == null) {
            return false;
        }
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        Bundle bundle = new Bundle();
        for (RemoteInput remoteInput : remoteInputs) {
            if (remoteInput.getAllowFreeFormInput()) {
                bundle.putCharSequence(remoteInput.getResultKey(), str);
            }
        }
        Intent intent = new Intent();
        RemoteInput.addResultsToIntent(remoteInputs, intent, bundle);
        action.actionIntent.send(context, 0, intent);
        return true;
    }

    private static boolean acceptsText(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return false;
        }
        for (RemoteInput remoteInput : remoteInputArr) {
            if (remoteInput.getAllowFreeFormInput()) {
                return true;
            }
        }
        return false;
    }
}
