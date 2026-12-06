package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Kdb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0406Kdb implements Yfv {
    public final Activity A00;
    public final String A01;
    public final java.util.Map A02;
    public final YeL A03;

    public C0406Kdb(FragmentActivity fragmentActivity, JmV jmV, java.util.Map map, AtomicBoolean atomicBoolean, Function1 function1) {
        this.A00 = fragmentActivity;
        this.A03 = new C0409Kde(fragmentActivity, jmV, atomicBoolean, function1);
        String str = JmV.A05;
        csz.A0a(str);
        this.A01 = str;
        this.A02 = map;
    }

    public Activity Avl() {
        return this.A00;
    }

    public String B9K() {
        return QJC.A00(370);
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
