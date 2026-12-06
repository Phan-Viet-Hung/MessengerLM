package X;

import android.view.KeyEvent;
import android.widget.EditText;

/* JADX INFO: renamed from: X.LBq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1723LBq extends EditText {
    public 1PS A00;
    public 5nA A01;
    public 5nA A02;
    public C5419Mpa A03;
    public Integer A04;

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        csz.A0o(keyEvent);
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        5nA r1 = this.A01;
        if (r1 != null) {
            B3W b3w = new B3W();
            b3w.A01 = i;
            b3w.A00 = i2;
            r1.A00(b3w);
        }
    }
}
