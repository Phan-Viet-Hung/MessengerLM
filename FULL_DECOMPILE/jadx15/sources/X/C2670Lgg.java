package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.AbstractList;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: X.Lgg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2670Lgg extends 1NX {
    public int A00;
    public FbUserSession A01;

    public 1Jx render(2Gk r32) {
        AbstractList abstractList;
        1i4 r4;
        csz.A0q(r32, 0);
        int iA05 = 0;
        r32.A09(826377470, 0);
        try {
            19I r6 = (19I) L75.A02(r32, new Object[0], 21);
            r32.A07();
            r32.A09(826377471, 0);
            C1629L7w c1629L7wA03 = C1629L7w.A03(r6, 98);
            Object[] objArr = 1OA.A00;
            2Vu r15 = ANR.A0U(r32, c1629L7wA03, objArr);
            r32.A09(826377472, 0);
            2Vu r10 = ANR.A0U(r32, C1629L7w.A03(r15, 100), objArr);
            r32.A09(826377473, 0);
            2Vu r5 = ANR.A0U(r32, C1629L7w.A03(r6, 99), objArr);
            r32.A09(826377474, 0);
            2Vw.A00(r32, L7M.A00(r6, r10, r5, r15, 21), new Object[]{001.A0V()});
            r32.A07();
            1PS r0 = r32.A0D;
            1PW r11 = r0.A0E;
            long jA06 = ((long) r11.A06(2132410388)) | 9221401712017801216L;
            2JR r26 = 2JR.A09;
            1Rt r20 = Fv4.A0R(2H1.A0l(1Rt.A02, 1S9.A06(jA06), 1S9.A06(((long) r11.A06(2132410379)) | 9221401712017801216L)), r11.A06(2132410383));
            ArrayList arrayListA0z = 001.A0z();
            if (4HX.A1X(r10) && (abstractList = (AbstractList) r5.getValue()) != null) {
                int size = abstractList.size();
                while (iA05 < size) {
                    Object obj = abstractList.get(iA05);
                    csz.A0a(obj);
                    AvatarAudioMessagePose avatarAudioMessagePose = (AvatarAudioMessagePose) obj;
                    FbUserSession fbUserSession = this.A01;
                    Object objA0F = 19I.A0F(r6);
                    boolean zAreEqual = csz.areEqual(r15.getValue(), avatarAudioMessagePose);
                    String strA0I = avatarAudioMessagePose.equals(AvatarAudioMessagePose.A0D) ? 2ZT.A0I(r32, 2132017837) : avatarAudioMessagePose.A01;
                    MigColorScheme migColorSchemeA00 = 33r.A00(r0);
                    int i = avatarAudioMessagePose.A00;
                    if (i == 1) {
                        r4 = 1i4.A20;
                    } else if (i == 2) {
                        r4 = 1i4.A2h;
                    } else if (i != 3) {
                        r4 = i != 4 ? 1i4.A2J : 1i4.A6u;
                    } else {
                        r4 = 1i4.A3D;
                    }
                    int i2 = this.A00;
                    if (i != 1) {
                        if (i == 2) {
                            i2 = AvatarAudioMessagePose.A0A;
                        } else if (i != 3) {
                            i2 = i != 4 ? -16777216 : AvatarAudioMessagePose.A0B;
                        } else {
                            i2 = AvatarAudioMessagePose.A0C;
                        }
                    }
                    2LP r2 = new 2LP((1PS) null, (Function0) null, C6616NOn.A02(objA0F, avatarAudioMessagePose, 58));
                    csz.A0q(fbUserSession, 0);
                    csz.A0q(migColorSchemeA00, 1);
                    C3100Lnc c3100Lnc = new C3100Lnc();
                    c3100Lnc.A02 = fbUserSession;
                    c3100Lnc.A06 = migColorSchemeA00;
                    c3100Lnc.A00 = 40.0f;
                    c3100Lnc.A03 = r4;
                    c3100Lnc.A01 = i2;
                    c3100Lnc.A08 = zAreEqual;
                    c3100Lnc.A05 = r2;
                    c3100Lnc.A07 = strA0I;
                    c3100Lnc.A04 = ANR.A0R();
                    iA05 = 7Bs.A05(c3100Lnc, arrayListA0z, iA05);
                }
            }
            return new 2JV(r20, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r26, (5tT) null, (String) null, arrayListA0z, false);
        } catch (Throwable th) {
            r32.A07();
            throw th;
        }
    }
}
