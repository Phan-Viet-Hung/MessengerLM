package com.meta.metaai.shared.nux.data;

import X.001;
import X.04M;
import X.0Up;
import X.18k;
import X.1HI;
import X.5Bx;
import X.5tF;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.C3916M4g;
import X.C6436NGe;
import X.EnumC4132MDb;
import X.InterfaceC6707NSb;
import X.InterfaceC6833NXc;
import X.InterfaceC6834NXd;
import X.M4F;
import X.afs;
import X.csz;
import android.app.Application;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.shared.nux.service.MetaAINuxNetworkService;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAINuxRepository {
    public final Application A00;
    public final InterfaceC6707NSb A01;
    public final MetaAINuxNetworkService A02;

    public /* synthetic */ MetaAINuxRepository(Application application, InterfaceC6707NSb interfaceC6707NSb) {
        5tF r0 = AbstractC1601L6u.A0N(interfaceC6707NSb);
        MetaAINuxNetworkService metaAINuxNetworkService = new MetaAINuxNetworkService();
        metaAINuxNetworkService.A01 = interfaceC6707NSb;
        metaAINuxNetworkService.A00 = r0;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        csz.A0n(application);
        this.A00 = application;
        this.A01 = interfaceC6707NSb;
        this.A02 = metaAINuxNetworkService;
    }

    public static final Object A00(MetaAINuxRepository metaAINuxRepository, EnumC4132MDb enumC4132MDb, 5Bx r4) {
        if (enumC4132MDb == EnumC4132MDb.VOICE) {
            return true;
        }
        metaAINuxRepository.A04(enumC4132MDb, true);
        return metaAINuxRepository.A02.A02(enumC4132MDb, r4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final String A01(EnumC4132MDb enumC4132MDb) throws 0Up {
        switch (enumC4132MDb.ordinal()) {
            case 0:
                return "IMAGINE";
            case TonePalette.NEUTRAL /* 1 */:
            case 9:
            case 11:
            case 12:
            case 17:
                return "RESPONSE_CARD";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "WRITE_WITH_AI";
            case 3:
                return "WRITE_WITH_AI_MMLLM";
            case 4:
                return "IMAGINE_EDIT";
            case 5:
                return "IMAGINE_EDIT_BACKDROP";
            case 6:
                return "WRITE_WITH_AI_E2EE";
            case 7:
                return "IG_STORIES_AI_CREATIVE_TOOLS";
            case 8:
                return "MUSIC_ASSISTANT";
            case 10:
                return "FAB_VOICE";
            case 13:
            case 14:
            case 16:
            case 18:
                return "";
            case 15:
                return "AIR_1444";
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    public final Object A02(EnumC4132MDb enumC4132MDb, 5Bx r8) throws Exception {
        C6436NGe c6436NGeA00;
        Object obj;
        if (r8 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r8;
            if (c6436NGeA00.$t == 21) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r8, 21);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r8, 21);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r8, 21);
        }
        Object objA01 = c6436NGeA00.A02;
        1HI r3 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        boolean zA1V = false;
        if (i2 == 0) {
            04M.A01(objA01);
            if (enumC4132MDb != EnumC4132MDb.VOICE) {
                MetaAINuxNetworkService metaAINuxNetworkService = this.A02;
                C6436NGe.A02(c6436NGeA00);
                objA01 = metaAINuxNetworkService.A01(enumC4132MDb, c6436NGeA00);
                if (objA01 == r3) {
                    return r3;
                }
            }
            return Boolean.valueOf(zA1V);
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA01);
        8Jm r4 = (afs) objA01;
        if (r4 instanceof 8Jm) {
            InterfaceC6833NXc interfaceC6833NXcDfL = ((InterfaceC6834NXd) r4.A00).DfL();
            r4 = AbstractC1600L6t.A0e(Boolean.valueOf(interfaceC6833NXcDfL != null ? interfaceC6833NXcDfL.Bqy() : false));
        } else if (!(r4 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r4 instanceof 8Jm) {
            obj = r4.A00;
        } else {
            if (!(r4 instanceof M4F)) {
                throw 18k.A1A();
            }
            obj = false;
        }
        zA1V = 001.A1V(obj);
        return Boolean.valueOf(zA1V);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    public final Object A03(EnumC4132MDb enumC4132MDb, 5Bx r7) {
        C6436NGe c6436NGeA00;
        if (r7 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r7;
            if (c6436NGeA00.$t == 22) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r7, 22);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r7, 22);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r7, 22);
        }
        Object obj = c6436NGeA00.A02;
        1HI r2 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(obj);
            if (enumC4132MDb != EnumC4132MDb.VOICE) {
                MetaAINuxNetworkService metaAINuxNetworkService = this.A02;
                C6436NGe.A02(c6436NGeA00);
                if (metaAINuxNetworkService.A03(enumC4132MDb, c6436NGeA00) == r2) {
                    return r2;
                }
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(obj);
        }
        return Unit.INSTANCE;
    }

    public final void A04(EnumC4132MDb enumC4132MDb, boolean z) {
        csz.A0q(enumC4132MDb, 0);
        C3916M4g c3916M4g = C3916M4g.A00;
        this.A00.getSharedPreferences("MetaAINuxImpressionCache", 0).edit().putBoolean(A01(enumC4132MDb), z).commit();
    }

    public final boolean A05() {
        C3916M4g c3916M4g = C3916M4g.A00;
        return this.A00.getSharedPreferences("MetaAINuxImpressionCache", 0).getBoolean("topical_results_long_press_tooltip", false);
    }
}
