package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KWi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0232KWi implements 2r7 {
    public FbUserSession A00;
    public 7l8 A01;
    public MigColorScheme A02;

    /* JADX WARN: Code duplicated, block: B:15:0x0058  */
    /* JADX WARN: Code duplicated, block: B:21:0x009f A[PHI: r18
      0x009f: PHI (r18v1 X.KAx) = (r18v0 X.KAx), (r18v3 X.KAx) binds: [B:19:0x009c, B:11:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    public /* bridge */ /* synthetic */ 1Jx FVy(1PS r47, Object obj, Object obj2) {
        KAx kAxA01;
        HCN hcn;
        7lC r0 = (7lC) obj;
        boolean zA1U = 18m.A1U(r47, r0);
        CharSequence charSequence = r0.A08;
        ImmutableList immutableListOf = charSequence != null ? ImmutableList.of(Ay4.A01(charSequence.toString())) : null;
        ImmutableList immutableList = r0.A07;
        if (immutableList == null || immutableList.isEmpty()) {
            kAxA01 = null;
            if (immutableList == null) {
                hcn = r0.A04;
            }
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A02;
            CharSequence charSequence2 = r0.A0A;
            CharSequence charSequence3 = r0.A09;
            HCN hcn2 = r0.A05;
            HCN hcn3 = r0.A06;
            View.OnClickListener onClickListener = r0.A01;
            1Jx r3 = r0.A03;
            boolean z = r0.A0C;
            boolean z2 = r0.A0D;
            boolean z3 = r0.A0E;
            int i = r0.A00;
            return new GbG(onClickListener, kAxA01, r0.A02, fbUserSession, r3, 1Rt.A02, (2QF) null, (2QF) null, (20V) null, (20V) null, hcn2, hcn3, hcn, migColorScheme, Boolean.valueOf(z), Boolean.valueOf(z2), (Boolean) null, (Boolean) null, charSequence2, charSequence3, (Float) null, r0.A0B, (Integer) null, Integer.valueOf(i), obj2 instanceof Integer ? (Integer) obj2 : null, (String) null, immutableListOf, z3, zA1U);
        }
        kAxA01 = KAx.A01(r47, this, r0, 31);
        if (immutableList.isEmpty()) {
            hcn = r0.A04;
        } else {
            hcn = null;
        }
        FbUserSession fbUserSession2 = this.A00;
        MigColorScheme migColorScheme2 = this.A02;
        CharSequence charSequence4 = r0.A0A;
        CharSequence charSequence5 = r0.A09;
        HCN hcn4 = r0.A05;
        HCN hcn5 = r0.A06;
        View.OnClickListener onClickListener2 = r0.A01;
        1Jx r4 = r0.A03;
        boolean z4 = r0.A0C;
        boolean z5 = r0.A0D;
        boolean z6 = r0.A0E;
        int i2 = r0.A00;
        if (obj2 instanceof Integer) {
        }
        return new GbG(onClickListener2, kAxA01, r0.A02, fbUserSession2, r4, 1Rt.A02, (2QF) null, (2QF) null, (20V) null, (20V) null, hcn4, hcn5, hcn, migColorScheme2, Boolean.valueOf(z4), Boolean.valueOf(z5), (Boolean) null, (Boolean) null, charSequence4, charSequence5, (Float) null, r0.A0B, (Integer) null, Integer.valueOf(i2), obj2 instanceof Integer ? (Integer) obj2 : null, (String) null, immutableListOf, z6, zA1U);
    }
}
