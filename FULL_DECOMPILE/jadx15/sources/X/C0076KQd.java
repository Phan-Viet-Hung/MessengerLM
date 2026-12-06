package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.KQd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0076KQd implements InterfaceC0792Kph {
    public final int $t;
    public final Object A00;
    public final Object A01;

    public C0076KQd(Object obj, Object obj2, int i) {
        this.$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // X.InterfaceC0792Kph
    public void ELw(Integer num) {
        switch (this.$t) {
            case 0:
                St1 st1 = (St1) this.A01;
                Kn2 kn2 = (Kn2) this.A00;
                if (kn2 != null) {
                    ANS.A0J().A05(new SJi(st1, kn2, false));
                }
                break;
            case 3:
                csz.A0n(num);
                InterfaceC0792Kph interfaceC0792Kph = (InterfaceC0792Kph) this.A00;
                if (interfaceC0792Kph != null) {
                    interfaceC0792Kph.ELw(num);
                }
                break;
        }
    }

    @Override // X.InterfaceC0792Kph
    public void EM3(Integer num) {
        switch (this.$t) {
            case 0:
                St1 st1 = (St1) this.A01;
                Kn2 kn2 = (Kn2) this.A00;
                if (kn2 != null) {
                    ANS.A0J().A05(new SJi(st1, kn2, true));
                }
                break;
            case 3:
                csz.A0n(num);
                InterfaceC0792Kph interfaceC0792Kph = (InterfaceC0792Kph) this.A00;
                if (interfaceC0792Kph != null) {
                    interfaceC0792Kph.EM3(num);
                }
                break;
        }
    }

    @Override // X.InterfaceC0792Kph
    public /* synthetic */ void EM4(Integer num) {
        PBC pbc;
        FbUserSession fbUserSession;
        switch (this.$t) {
            case 0:
                return;
            case TonePalette.NEUTRAL /* 1 */:
                pbc = (PBC) this.A00;
                fbUserSession = ((PgD) this.A01).A01;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                pbc = (PBC) this.A00;
                fbUserSession = ((PgE) this.A01).A01;
                break;
            default:
                csz.A0n(num);
                InterfaceC0792Kph interfaceC0792Kph = (InterfaceC0792Kph) this.A00;
                if (interfaceC0792Kph != null) {
                    interfaceC0792Kph.EM4(num);
                    return;
                }
                return;
        }
        pbc.A00(fbUserSession);
    }

    @Override // X.InterfaceC0792Kph
    public /* synthetic */ void onDismiss() {
        if (3 - this.$t == 0) {
            InterfaceC0697KoA interfaceC0697KoA = (InterfaceC0697KoA) this.A01;
            if (interfaceC0697KoA != null) {
                interfaceC0697KoA.EZs();
            }
            InterfaceC0792Kph interfaceC0792Kph = (InterfaceC0792Kph) this.A00;
            if (interfaceC0792Kph != null) {
                interfaceC0792Kph.onDismiss();
            }
        }
    }
}
