package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: X.KWb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0225KWb implements 1L3 {
    public static final LinkedHashSet A07 = 4HW.A18();
    public final ThreadKey A00;
    public final 5Os A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final AtomicBoolean A05 = 4HW.A1B(false);
    public final Intent A06;

    public C0225KWb(Context context, ThreadKey threadKey, 5Os r8) {
        Activity activity;
        String stringExtra;
        MessageDeepLinkInfo parcelableExtra;
        this.A00 = threadKey;
        this.A01 = r8;
        while (true) {
            if (context == null) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        Intent intent = activity != null ? activity.getIntent() : null;
        this.A06 = intent;
        this.A02 = (intent == null || (parcelableExtra = intent.getParcelableExtra(000.A00(30))) == null) ? null : parcelableExtra.A04;
        String strA00 = 4HV.A00(147);
        if (intent == null || (stringExtra = intent.getStringExtra(strA00)) == null || QJX.A19(stringExtra)) {
            stringExtra = null;
            break;
        }
        for (int i = 0; i < stringExtra.length(); i++) {
            if (!Character.isDigit(stringExtra.charAt(i))) {
                stringExtra = null;
                break;
            }
        }
        this.A03 = stringExtra;
        Intent intent2 = this.A06;
        this.A04 = intent2 != null ? intent2.getStringExtra("open_replies_navigation_id") : null;
        Intent intent3 = this.A06;
        if (intent3 != null) {
            intent3.removeExtra(18j.A00(2929));
        }
        Intent intent4 = this.A06;
        if (intent4 != null) {
            intent4.removeExtra(strA00);
        }
    }

    public String DKz() {
        return "OpenRepliesOnLoadEventHandler";
    }

    public void DtC(5JK r6, String str) {
        boolean zA1S = 18m.A1S(r6, str);
        if (!str.equals(4HV.A00(47))) {
            throw 18n.A0M(str);
        }
        if (this.A05.compareAndSet(false, zA1S)) {
            String str2 = this.A04;
            if (str2 != null) {
                LinkedHashSet linkedHashSet = A07;
                synchronized (linkedHashSet) {
                    if (!linkedHashSet.add(str2)) {
                        return;
                    }
                    if (linkedHashSet.size() > 16) {
                        linkedHashSet.remove(QJb.A0o(linkedHashSet));
                    }
                }
            } else if (!7iR.A00.compareAndSet(false, zA1S)) {
                return;
            }
            String str3 = this.A02;
            if (str3 != null) {
                Kc4 kc4 = new Kc4(this, str3, this.A00.A12());
                if (18n.A1L()) {
                    kc4.run();
                } else {
                    001.A07().post(kc4);
                }
            }
        }
    }
}
