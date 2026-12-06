package X;

import android.content.Context;
import android.text.SpannableString;
import android.widget.TextView;

/* JADX INFO: renamed from: X.My5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5944My5 implements 4He {
    public int A00;
    public Context A01;
    public SpannableString A02;

    public /* synthetic */ boolean BqV() {
        return false;
    }

    public /* synthetic */ boolean Dxs(4He r2) {
        return 18m.A1R(r2, this);
    }

    public 1RW E95(1RU r6, long j) {
        int iA03 = 2Zd.A03(j);
        int iA02 = 2Zd.A02(j);
        TextView textView = new TextView(this.A01);
        textView.setText(this.A02);
        textView.setTextSize(16.0f);
        textView.setTextColor(this.A00);
        textView.measure(iA03, iA02);
        return AbstractC1603L6w.A0X(34e.A01(iA03, textView.getMeasuredWidth()), 34e.A01(iA02, textView.getMeasuredHeight()));
    }

    public /* synthetic */ int EIl(1RU r2, long j) {
        return 98G.A00(this, r2, j);
    }

    public /* synthetic */ int EIp(1RU r2, long j) {
        return 98G.A01(this, r2, j);
    }

    public /* bridge */ /* synthetic */ boolean isEquivalentTo(Object obj) {
        return 18m.A1R(obj, this);
    }
}
