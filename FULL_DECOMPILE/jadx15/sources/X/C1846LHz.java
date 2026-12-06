package X;

/* JADX INFO: renamed from: X.LHz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1846LHz extends AbstractC1828LGu implements InterfaceC6740NTi {
    public volatile CharSequence A00;

    @Override // X.AbstractC1828LGu, X.LH3
    public 3DF A0C(C4439MPo c4439MPo) {
        csz.A0n(c4439MPo);
        1js r1 = 1js.A29;
        EnumC4248MHx enumC4248MHx = EnumC4248MHx.SIZE_20;
        A0V();
        A0Y(enumC4248MHx);
        A0a(r1);
        3DF r2 = super.A0C(c4439MPo);
        if (r2 == null) {
            return null;
        }
        CharSequence charSequence = this.A00;
        if (charSequence != null) {
            r2.A1m(charSequence);
        }
        return r2;
    }

    @Override // X.LH3
    public /* bridge */ /* synthetic */ void A0P(CharSequence charSequence) {
        this.A00 = charSequence;
    }

    public 3DF A0b(EnumC4248MHx enumC4248MHx, C4439MPo c4439MPo, 1js r5) {
        A0V();
        A0Y(enumC4248MHx);
        A0a(r5);
        3DF r1 = super.A0C(c4439MPo);
        if (r1 == null) {
            return null;
        }
        CharSequence charSequence = this.A00;
        if (charSequence != null) {
            r1.A1m(charSequence);
        }
        return r1;
    }
}
