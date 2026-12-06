package X;

import android.content.Context;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableSet;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KNF implements InterfaceC0797Kpm {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KNF(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A03 = obj2;
        this.A00 = obj4;
        this.A01 = obj;
        this.A02 = obj3;
    }

    @Override // X.InterfaceC0797Kpm
    public /* synthetic */ void ELf() {
        if (3 - this.$t == 0) {
            View view = (View) this.A03;
            19I r1 = (19I) this.A02;
            ImmutableSet immutableSet = IzT.A0C;
            7lk r3 = HqC.A0o(r1);
            HqB.A0m((Context) this.A01, view, (MigColorScheme) this.A00, r3, 2132021622);
        }
    }

    @Override // X.InterfaceC0797Kpm
    public /* synthetic */ void ERl() {
        if (2 - this.$t == 0) {
            View view = (View) this.A03;
            19I r1 = (19I) this.A02;
            ImmutableSet immutableSet = IzT.A0C;
            7lk r3 = HqC.A0o(r1);
            HqB.A0m((Context) this.A01, view, (MigColorScheme) this.A00, r3, 2132021623);
        }
    }

    @Override // X.InterfaceC0797Kpm
    public /* synthetic */ void ERt() {
    }

    @Override // X.InterfaceC0797Kpm
    public void EgL() {
        switch (this.$t) {
            case 0:
                K0w k0w = (K0w) this.A03;
                View view = (View) this.A02;
                Context context = (Context) this.A00;
                K0w.A00(KAx.A01(this.A01, k0w, view, 20), view, k0w, context.getString(2132023966), context.getString(2132039989));
                break;
            case TonePalette.NEUTRAL /* 1 */:
                View view2 = (View) this.A03;
                19I r1 = (19I) this.A02;
                ImmutableSet immutableSet = IzT.A0C;
                7lk r3 = HqC.A0o(r1);
                HqB.A0m((Context) this.A01, view2, (MigColorScheme) this.A00, r3, 2132021624);
                break;
        }
    }

    @Override // X.InterfaceC0797Kpm
    public void F50() {
        if (this.$t == 0) {
            K0w.A00((View.OnClickListener) null, (View) this.A02, (K0w) this.A03, ((Context) this.A00).getString(2132037600), (String) null);
        }
    }
}
