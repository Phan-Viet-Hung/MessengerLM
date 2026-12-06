package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KOM implements Q7y {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Jog A01;

    public KOM(FbUserSession fbUserSession, Jog jog) {
        this.A01 = jog;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0099 A[SYNTHETIC] */
    public void Aou(PA2 pa2) {
        8Ie r4;
        ImmutableList.Builder builder;
        DPY dpyA0V;
        PA2 pa3;
        SharedMedia sharedMedia;
        JrG jrG;
        if (pa2 == null) {
            Jog.A00(this.A01);
            return;
        }
        Jog jog = this.A01;
        String str = jog.A07;
        int iHashCode = str.hashCode();
        if (iHashCode != 2157948) {
            if (iHashCode != 81665115) {
                if (iHashCode == 1436379622 && str.equals("PHOTO_AND_VIDEO")) {
                    pa3 = pa2.A00(8Ie.A04).A00(8Ie.A0A);
                }
            } else if (str.equals("VIDEO")) {
                r4 = 8Ie.A0H;
                builder = ImmutableList.builder();
                dpyA0V = 18l.A0V(pa2.A01);
                while (dpyA0V.hasNext()) {
                    sharedMedia = (SharedMedia) dpyA0V.next();
                    if (sharedMedia.A05.A0R == r4) {
                        builder.add(sharedMedia);
                    }
                }
                pa3 = new PA2(pa2, 393.A00(builder));
            }
            pa3 = pa2.A00(8Ie.A04);
        } else if (str.equals("FILE")) {
            r4 = 8Ie.A0A;
            builder = ImmutableList.builder();
            dpyA0V = 18l.A0V(pa2.A01);
            while (dpyA0V.hasNext()) {
                sharedMedia = (SharedMedia) dpyA0V.next();
                if (sharedMedia.A05.A0R == r4) {
                    builder.add(sharedMedia);
                }
            }
            pa3 = new PA2(pa2, 393.A00(builder));
        } else {
            pa3 = pa2.A00(8Ie.A04);
        }
        java.util.Map map = jog.A09;
        String str2 = jog.A07;
        ImmutableList immutableListOf = (ImmutableCollection) map.get(str2);
        QJa qJa = pa3.A01;
        QJa qJa2 = qJa;
        ImmutableList.Builder builder2 = ImmutableList.builder();
        if (immutableListOf == null) {
            immutableListOf = ImmutableList.of();
        }
        builder2.addAll(immutableListOf);
        if (qJa == null) {
            qJa2 = QJa.A00;
        }
        map.put(str2, 393.A01(builder2, qJa2));
        jog.A08.put(jog.A07, pa3.A04 ? pa3.A02 : null);
        ImmutableList immutableList = (ImmutableList) map.get(jog.A07);
        if (immutableList != null && (jrG = jog.A04) != null) {
            jrG.A00(immutableList);
        }
        qJa.size();
        jog.A0B = false;
    }

    public void Aoy(Throwable th) {
        csz.A0n(th);
        0sS.A0H("ThreadSettingSharedMediaLoader", "fetching group media history failed", th);
        Jog.A00(this.A01);
    }
}
