package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummarySingletonRepository;
import com.facebook.presence.status.common.bubble.StatusAudioRefetcher;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NHg extends Vuz implements fum {
    public final int $t = 1;
    public int A00;
    public long A01;
    public Object A02;
    public final int A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHg(Context context, C3563Lv6 c3563Lv6, C5292Mlm c5292Mlm, 5Bx r5, int i) {
        super(2, r5);
        this.A03 = i;
        this.A02 = c5292Mlm;
        this.A05 = c3563Lv6;
        this.A04 = context;
    }

    public final 5Bx create(Object obj, 5Bx r11) {
        if (this.$t != 0) {
            int i = this.A03;
            C5292Mlm c5292Mlm = (C5292Mlm) this.A02;
            return new NHg((Context) this.A04, (C3563Lv6) this.A05, c5292Mlm, r11, i);
        }
        MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = (MetaAiThreadSummarySingletonRepository) this.A05;
        long j = this.A01;
        return new NHg(metaAiThreadSummarySingletonRepository, r11, (Fuj) this.A04, this.A03, j);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e9 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Object objEmit;
        C3563Lv6 c3563Lv6;
        Long l;
        if (this.$t != 0) {
            1HI r3 = 1HI.A02;
            int i = this.A00;
            if (i == 0) {
                04M.A01(obj);
                if (this.A03 > ((C5292Mlm) this.A02).A00 && (l = (c3563Lv6 = (C3563Lv6) this.A05).A04) != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > 0) {
                        StatusAudioRefetcher statusAudioRefetcher = StatusAudioRefetcher.A00;
                        FbUserSession fbUserSession = c3563Lv6.A00;
                        String str = c3563Lv6.A02.A02;
                        this.A01 = jLongValue;
                        this.A00 = 1;
                        obj = statusAudioRefetcher.A00(fbUserSession, str, this, jLongValue);
                        if (obj == r3) {
                            return r3;
                        }
                    }
                }
            } else {
                if (i != 1) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
            }
            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = (StatusElementModel$StatusAudioElementModel) obj;
            C5292Mlm c5292Mlm = (C5292Mlm) this.A02;
            c5292Mlm.A00 = this.A03;
            if (statusElementModel$StatusAudioElementModel != null) {
                c5292Mlm.A07(statusElementModel$StatusAudioElementModel);
            } else if (c5292Mlm.A0V) {
                c5292Mlm.A0V = false;
                Object objA0f = Dhh.A0f(c5292Mlm.A0E, false);
                Yoq yoq = c5292Mlm.A0G;
                Dhg.A1K(yoq, objA0f, AbstractC1600L6t.A0x(001.A00(yoq.getValue())));
            }
        } else {
            1HI r4 = 1HI.A02;
            int i2 = this.A00;
            try {
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            04M.A01(obj);
                        } else if (i2 == 2) {
                            04M.A01(obj);
                            Fuj fuj = (Fuj) this.A04;
                            C3845Lzj c3845Lzj = new C3845Lzj();
                            this.A00 = 3;
                            objEmit = fuj.emit(c3845Lzj, this);
                            if (objEmit == r4) {
                                return r4;
                            }
                        } else if (i2 != 3) {
                            04M.A01(obj);
                        } else {
                            04M.A01(obj);
                        }
                        ((MetaAiThreadSummarySingletonRepository) this.A05).A0E = null;
                    } else {
                        04M.A01(obj);
                        MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository = (MetaAiThreadSummarySingletonRepository) this.A05;
                        long j = this.A01;
                        int i3 = this.A03;
                        this.A00 = 1;
                        obj = MetaAiThreadSummarySingletonRepository.A00(metaAiThreadSummarySingletonRepository, this, i3, j);
                        if (obj == r4) {
                            return r4;
                        }
                    }
                    C6367NCr c6367NCrA00 = C6367NCr.A00((Fuj) this.A04, 30);
                    this.A00 = 2;
                    if (((Scg) obj).collect(c6367NCrA00, this) == r4) {
                        return r4;
                    }
                    Fuj fuj2 = (Fuj) this.A04;
                    C3845Lzj c3845Lzj2 = new C3845Lzj();
                    this.A00 = 3;
                    objEmit = fuj2.emit(c3845Lzj2, this);
                } catch (Throwable th) {
                    Fuj fuj3 = (Fuj) this.A04;
                    C3843Lzh c3843Lzh = new C3843Lzh();
                    c3843Lzh.A00 = th;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A02 = null;
                    this.A00 = 4;
                    objEmit = fuj3.emit(c3843Lzh, this);
                }
                if (objEmit == r4) {
                    return r4;
                }
                ((MetaAiThreadSummarySingletonRepository) this.A05).A0E = null;
            } catch (Throwable th2) {
                ((MetaAiThreadSummarySingletonRepository) this.A05).A0E = null;
                throw th2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NHg(MetaAiThreadSummarySingletonRepository metaAiThreadSummarySingletonRepository, 5Bx r3, Fuj fuj, int i, long j) {
        super(2, r3);
        this.A05 = metaAiThreadSummarySingletonRepository;
        this.A01 = j;
        this.A03 = i;
        this.A04 = fuj;
    }
}
