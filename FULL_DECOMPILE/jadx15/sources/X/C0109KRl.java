package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.plugins.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation;
import com.facebook.msys.mca.MailboxCallback;

/* JADX INFO: renamed from: X.KRl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0109KRl implements MailboxCallback {
    public final int $t;
    public final Object A00;
    public final boolean A01;

    public C0109KRl(int i, Object obj, boolean z) {
        this.$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws 0S4 {
        2fE r0;
        FbUserSession fbUserSession;
        switch (this.$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue()) {
                    0sS.A0L(Fv2.A00(85), "Setting support folder archived=%s failed", new Object[]{Boolean.valueOf(this.A01)});
                }
                ANR.A1M(this.A00, bool);
                return;
            case TonePalette.NEUTRAL /* 1 */:
                if (001.A1V(obj)) {
                    J3h j3h = (J3h) this.A00;
                    FbUserSession fbUserSession2 = j3h.A01;
                    if (fbUserSession2 == null) {
                        18k.A1I();
                        throw 0S4.createAndThrow();
                    }
                    JOh jOh = (JOh) 1DJ.A06(fbUserSession2, 115195);
                    long j = j3h.A00;
                    boolean z = this.A01;
                    18l.A1R(Long.valueOf(j), jOh.A02, z);
                    6hT.A00(j3h.A07, (Long) null, "msgr_device_backup", 4HV.A00(826), z ? "toggle_on" : "toggle_off");
                    return;
                }
                return;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Gt2 gt2 = (Gt2) obj;
                csz.A0n(gt2);
                if (gt2.A00) {
                    ((H7L) this.A00).A00(this.A01);
                    return;
                }
                return;
            case 3:
                6BW r1 = Fv3.A0m(obj);
                if (r1 != null) {
                    b9b b9bVar = (b9b) this.A00;
                    boolean z2 = this.A01;
                    if (18k.A04(r1) == 0) {
                        b9b.A00(b9bVar, 0Rv.A00);
                        return;
                    } else {
                        b9bVar.A04(r1.resultSet.getInteger(0, 1) == 1, z2);
                        return;
                    }
                }
                return;
            case 4:
                MsysPresenceUpdateImplementation msysPresenceUpdateImplementation = (MsysPresenceUpdateImplementation) this.A00;
                r0 = (2fE) 19I.A0F(msysPresenceUpdateImplementation.A01);
                fbUserSession = msysPresenceUpdateImplementation.A00;
                break;
            default:
                Opj opj = (Opj) this.A00;
                r0 = (2fE) 18k.A0n(opj.A05);
                fbUserSession = opj.A02;
                break;
        }
        r0.A06(fbUserSession, this.A01);
    }
}
