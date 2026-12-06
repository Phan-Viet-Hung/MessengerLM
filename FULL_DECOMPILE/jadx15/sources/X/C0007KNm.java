package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* JADX INFO: renamed from: X.KNm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0007KNm implements 4Zi {
    public final int $t;
    public final Object A00;

    public C0007KNm(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public String Cfd() {
        return "";
    }

    public String CyA() {
        19I r0;
        switch (this.$t) {
            case 0:
                Context context = ((Fragment) this.A00).getContext();
                return context != null ? context.getString(2132033836) : "";
            case TonePalette.NEUTRAL /* 1 */:
                r0 = ((JSb) this.A00).A01;
                break;
            default:
                r0 = ((Jom) this.A00).A01;
                break;
        }
        return 18l.A0i(HqC.A0D(r0), 2132033836);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public void FB8(String str) throws 0S4 {
        PME pme;
        switch (this.$t) {
            case 0:
                csz.A0q(str, 0);
                I0b i0b = (I0b) this.A00;
                boolean zA0o = 002.A0o(4HW.A12(str).length());
                i0b.A03 = zA0o;
                if (!zA0o) {
                    JhE jhE = i0b.A01;
                    if (jhE != null) {
                        pme = jhE.A00;
                    } else {
                        csz.A0x("listCreator");
                    }
                    break;
                } else {
                    Jrt jrt = (Jrt) 19I.A0F(i0b.A09);
                    FbUserSession fbUserSession = i0b.A00;
                    if (fbUserSession != null) {
                        jrt.A00(i0b.A06, fbUserSession, i0b.A02, false);
                        return;
                    }
                    18k.A1I();
                }
                throw 0S4.createAndThrow();
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(str);
                Nsm nsm = ((JSb) this.A00).A06.A02;
                if (nsm == null) {
                    throw 001.A0P();
                }
                nsm.A1l(str);
                return;
            default:
                csz.A0q(str, 0);
                Jom jom = (Jom) this.A00;
                boolean zA0o2 = 002.A0o(str.length());
                jom.A0C = zA0o2;
                if (zA0o2) {
                    I0N i0n = jom.A08;
                    ImmutableList immutableList = jom.A09;
                    csz.A0q(immutableList, 0);
                    I0N.A01(this, i0n, immutableList, false);
                    return;
                }
                jom.A0A = str;
                JjF jjF = jom.A07;
                if (jjF == null) {
                    throw 001.A0P();
                }
                pme = jjF.A00;
                break;
                break;
        }
        pme.A0K(str);
    }
}
