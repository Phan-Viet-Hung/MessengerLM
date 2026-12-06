package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.MLv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4350MLv {
    public FbUserSession A00;

    public final AbstractC4854Mcl A00(EnumC4131MDa enumC4131MDa) {
        switch (4HW.A03(enumC4131MDa)) {
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                FbUserSession fbUserSession = this.A00;
                csz.A0n(fbUserSession);
                return new M0V(fbUserSession, EnumC4071MAr.Consumption, EnumC4131MDa.LIGHTWEIGHT_REACTIONS);
            case 3:
                FbUserSession fbUserSession2 = this.A00;
                csz.A0n(fbUserSession2);
                return new 6RD(fbUserSession2, EnumC4071MAr.Creation, EnumC4131MDa.GIF_NOTES);
            case 4:
                FbUserSession fbUserSession3 = this.A00;
                csz.A0n(fbUserSession3);
                return new M0W(fbUserSession3, EnumC4071MAr.Creation, EnumC4131MDa.LYRICS);
            case 5:
                FbUserSession fbUserSession4 = this.A00;
                csz.A0n(fbUserSession4);
                return new M0U(fbUserSession4, EnumC4071MAr.Creation, EnumC4131MDa.NOTE_EXPIRATION);
            case 6:
                FbUserSession fbUserSession5 = this.A00;
                csz.A0n(fbUserSession5);
                return new M0T(fbUserSession5, EnumC4071MAr.Consumption, EnumC4131MDa.COPY_PASTE);
            case 7:
                FbUserSession fbUserSession6 = this.A00;
                csz.A0n(fbUserSession6);
                return new M0X(fbUserSession6, EnumC4071MAr.Creation, EnumC4131MDa.PROMPTS);
            case 8:
                FbUserSession fbUserSession7 = this.A00;
                csz.A0n(fbUserSession7);
                return new M0Y(fbUserSession7, EnumC4071MAr.Creation, EnumC4131MDa.PUBLIC_AUDIENCE);
            default:
                return null;
        }
    }
}
