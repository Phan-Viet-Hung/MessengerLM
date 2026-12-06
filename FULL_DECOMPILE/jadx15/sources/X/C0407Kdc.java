package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.Kdc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0407Kdc implements Yfv {
    public final Activity A00;
    public final String A01;
    public final java.util.Map A02;
    public final YeL A03 = new C0408Kdd();

    public C0407Kdc(FragmentActivity fragmentActivity) {
        this.A00 = fragmentActivity;
        R6s r6s = R6s.A07;
        String str = r6s.mValue;
        csz.A0a(str);
        this.A01 = str;
        this.A02 = ANT.A0l("params", 18k.A0w(new JSONObject(39C.A03(QJC.A00(2), 39C.A04(QJC.A00(197), 2, 02y.A00("flow", r6s.mValue))))));
    }

    public Activity Avl() {
        return this.A00;
    }

    public String B9K() {
        return "com.bloks.www.fxcal.link.async.linkandsync";
    }

    public String B9L() {
        return this.A01;
    }

    public java.util.Map B9W() {
        return this.A02;
    }

    public YeL BJX() {
        return this.A03;
    }
}
