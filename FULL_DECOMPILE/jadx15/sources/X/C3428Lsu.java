package X;

import android.text.TextUtils;

/* JADX INFO: renamed from: X.Lsu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3428Lsu extends 1NX {
    public final int A00;
    public final TextUtils.TruncateAt A01;
    public final 1Rt A02;
    public final 2Qs A03;
    public final MCS A04;
    public final InterfaceC6731NSz A05;
    public final CharSequence A06;
    public final Integer A07;
    public final boolean A08;

    public C3428Lsu(TextUtils.TruncateAt truncateAt, 1Rt r2, 2Qs r3, MCS mcs, InterfaceC6731NSz interfaceC6731NSz, CharSequence charSequence, Integer num, int i, boolean z) {
        csz.A0o(num);
        csz.A0f(mcs);
        this.A06 = charSequence;
        this.A07 = num;
        this.A04 = mcs;
        this.A03 = r3;
        this.A00 = i;
        this.A01 = truncateAt;
        this.A08 = z;
        this.A02 = r2;
        this.A05 = interfaceC6731NSz;
    }

    public 1Jx render(2Gk r11) {
        csz.A0n(r11);
        InterfaceC6731NSz interfaceC6731NSz = (InterfaceC6731NSz) AbstractC1601L6u.A0y(r11, AbstractC4595MVu.A00);
        if (interfaceC6731NSz == null && (interfaceC6731NSz = this.A05) == null) {
            throw 001.A0Q("ArenaFoaLabel requires ArenaFoaRendererTreeProp or fallbackRenderer");
        }
        CharSequence charSequence = this.A06;
        Integer num = this.A07;
        MCS mcs = this.A04;
        return interfaceC6731NSz.E8D(new C5147Mhm(this.A01, this.A02, this.A03, mcs, charSequence, num, this.A00, this.A08));
    }
}
