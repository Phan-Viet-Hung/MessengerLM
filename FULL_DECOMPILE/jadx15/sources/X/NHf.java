package X;

import android.os.SystemClock;
import com.facebook.messaging.hatchkit.MuseInboxFabLogger;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHf extends Vuz implements fum {
    public final int $t = 0;
    public int A00;
    public long A01;
    public long A02;
    public Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHf(MuseInboxFabLogger museInboxFabLogger, E6P e6p, 3WN r4, 5Bx r5, long j, long j2) {
        super(2, r5);
        this.A05 = museInboxFabLogger;
        this.A03 = e6p;
        this.A04 = r4;
        this.A01 = j;
        this.A02 = j2;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        return this.$t != 0 ? new NHf((MetaAiRsysSdkRealTimeSession) this.A05, r13, (5Jf) this.A04) : new NHf((MuseInboxFabLogger) this.A05, (E6P) this.A03, (3WN) this.A04, r13, this.A01, this.A02);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0093 A[Catch: CancellationException -> 0x009c, Exception -> 0x0105, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x009c, Exception -> 0x0105, blocks: (B:12:0x002d, B:13:0x0030, B:15:0x0038, B:16:0x0040, B:18:0x0044, B:19:0x0046, B:21:0x0056, B:23:0x005a, B:28:0x0072, B:32:0x0084, B:34:0x0093, B:31:0x0081, B:9:0x0017), top: B:61:0x000f }] */
    public final Object invokeSuspend(Object obj) {
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession;
        Object objA00 = obj;
        if (this.$t != 0) {
            1HI r7 = 1HI.A02;
            int i = this.A00;
            try {
                if (i != 0) {
                    if (i != 1) {
                        04M.A01(objA00);
                    } else {
                        04M.A01(objA00);
                    }
                    metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A05;
                    MetaAiRsysSdkRealTimeSession.A08(metaAiRsysSdkRealTimeSession, "Playing the deferred start earcon after the Bluetooth cross-fade");
                    if (metaAiRsysSdkRealTimeSession.A0O.get() == 0) {
                        ((5Jf) this.A04).AUe((CancellationException) null);
                    }
                } else {
                    04M.A01(objA00);
                    Fuk fuk = ((MetaAiRsysSdkRealTimeSession) this.A05).A0f;
                    FZ9 fz9 = new FZ9(19, (5Bx) null);
                    this.A00 = 1;
                    if (2qk.A00(this, fz9, fuk) == r7) {
                        return r7;
                    }
                }
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) this.A05;
                if (!metaAiRsysSdkRealTimeSession2.A0k) {
                    metaAiRsysSdkRealTimeSession2.A0N.set(true);
                    MetaAiRsysSdkRealTimeSession.A07(metaAiRsysSdkRealTimeSession2, "Playing the deferred start earcon after the Bluetooth cross-fade");
                }
                C5302Mlx c5302Mlx = metaAiRsysSdkRealTimeSession2.A08;
                long j = c5302Mlx != null ? c5302Mlx.A09 : -1L;
                long jA09 = (j < 0 || metaAiRsysSdkRealTimeSession2.A0E.A02.A00.A0N() != 8pM.A02) ? 0L : 1Zw.A09((2400 + j) - SystemClock.elapsedRealtime(), 500L);
                if (jA09 > 0) {
                    this.A03 = null;
                    this.A01 = j;
                    this.A02 = jA09;
                    this.A00 = 2;
                    if (1yl.A01(this, jA09) == r7) {
                        return r7;
                    }
                }
                metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A05;
                MetaAiRsysSdkRealTimeSession.A08(metaAiRsysSdkRealTimeSession, "Playing the deferred start earcon after the Bluetooth cross-fade");
                if (metaAiRsysSdkRealTimeSession.A0O.get() == 0) {
                    ((5Jf) this.A04).AUe((CancellationException) null);
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                4de.A00.A04("MetaAiRsysSdkRealTimeSession", "Start earcon Bluetooth cross-fade hold failed", e2);
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession3 = (MetaAiRsysSdkRealTimeSession) this.A05;
                if (!metaAiRsysSdkRealTimeSession3.A0k) {
                    metaAiRsysSdkRealTimeSession3.A0N.set(true);
                    MetaAiRsysSdkRealTimeSession.A07(metaAiRsysSdkRealTimeSession3, "Playing the deferred start earcon after the Bluetooth cross-fade failed");
                }
                MetaAiRsysSdkRealTimeSession.A08(metaAiRsysSdkRealTimeSession3, "Playing the deferred start earcon after the Bluetooth cross-fade failed");
                if (metaAiRsysSdkRealTimeSession3.A0O.get() == 0) {
                    ((5Jf) this.A04).AUe((CancellationException) null);
                }
            }
        } else {
            1HI r8 = 1HI.A02;
            int i2 = this.A00;
            if (i2 == 0) {
                04M.A01(objA00);
                MuseInboxFabLogger museInboxFabLogger = (MuseInboxFabLogger) this.A05;
                this.A00 = 1;
                objA00 = MuseInboxFabLogger.A00(museInboxFabLogger, this);
                if (objA00 == r8) {
                    return r8;
                }
            } else {
                if (i2 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objA00);
            }
            EGu eGu = (EGu) objA00;
            MuseInboxFabLogger museInboxFabLogger2 = (MuseInboxFabLogger) this.A05;
            if (18m.A1b(museInboxFabLogger2.A03)) {
                java.util.Map mapA0B = 4NS.A0B(MuseInboxFabLogger.A01((E6P) this.A03), MuseInboxFabLogger.A02(eGu));
                FtO ftO = museInboxFabLogger2.A00;
                String str = museInboxFabLogger2.A01;
                String str2 = museInboxFabLogger2.A02;
                3WN r0 = (3WN) this.A04;
                if (r0 != null) {
                    mapA0B = Dhh.A0o("nav_placement", r0.logValue, mapA0B);
                }
                ftO.ECK(new dKQ((Integer) null, 7Br.A0w(this.A02), str, str2, (String) null, (String) null, "muse_fab", (String) null, mapA0B, this.A01));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHf(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, 5Bx r3, 5Jf r4) {
        super(2, r3);
        this.A05 = metaAiRsysSdkRealTimeSession;
        this.A04 = r4;
    }
}
