package X;

import android.graphics.Bitmap;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.friending.friendlist.repository.FriendListRepository;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsRepository;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsViewModel;
import com.meta.hatch.ui.chat.connector.HatchConnectorRepository;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KeW extends Vuz implements fum {
    public final int $t;
    public int A00;
    public final Object A01;
    public final String A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeW(Object obj, String str, 5Bx r4, int i, boolean z) {
        super(2, r4);
        this.$t = i;
        this.A03 = z;
        this.A01 = obj;
        this.A02 = str;
    }

    public final 5Bx create(Object obj, 5Bx r8) {
        Object obj2;
        String str;
        boolean z;
        int i;
        switch (this.$t) {
            case 0:
                z = this.A03;
                obj2 = this.A01;
                str = this.A02;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A01;
                str = this.A02;
                z = this.A03;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                z = this.A03;
                obj2 = this.A01;
                str = this.A02;
                i = 2;
                break;
            case 3:
                str = this.A02;
                z = this.A03;
                obj2 = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                str = this.A02;
                z = this.A03;
                i = 4;
                break;
            default:
                obj2 = this.A01;
                str = this.A02;
                z = this.A03;
                i = 5;
                break;
        }
        return new KeW(obj2, str, r8, i, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:103:0x01a4 A[Catch: all -> 0x01d1, CancellationException -> 0x0200, TryCatch #0 {all -> 0x01d1, blocks: (B:92:0x016b, B:93:0x016e, B:95:0x0180, B:96:0x018a, B:97:0x018b, B:101:0x019a, B:103:0x01a4, B:104:0x01a6, B:105:0x01a8, B:100:0x0197, B:87:0x015c, B:89:0x0160), top: B:128:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0241 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae A[Catch: Exception -> 0x00b7, TryCatch #4 {Exception -> 0x00b7, blocks: (B:29:0x007a, B:30:0x0088, B:31:0x008b, B:32:0x008f, B:33:0x0090, B:39:0x00a1, B:42:0x00ae, B:34:0x0093, B:35:0x0096, B:36:0x0099, B:37:0x009c, B:38:0x009f, B:40:0x00aa), top: B:135:0x007a }] */
    public final Object invokeSuspend(Object obj) throws 0Up {
        1HI r3;
        Object objA05;
        Object value;
        Iqd iqd;
        Irh irh;
        IqK iqK;
        Yoq yoq;
        Object value2;
        Iqd iqd2;
        Iri iri;
        Object value3;
        java.util.Map mapA0H;
        Svl svl;
        UpS upS;
        try {
            switch (this.$t) {
                case 0:
                    1HI r4 = 1HI.A02;
                    try {
                        if (this.A00 != 0) {
                            04M.A01(obj);
                        } else {
                            04M.A01(obj);
                            boolean z = this.A03;
                            Hvn hvn = (Hvn) this.A01;
                            if (z) {
                                InterfaceC0793Kpi interfaceC0793Kpi = hvn.A00;
                                String str = this.A02;
                                String str2 = hvn.A01;
                                this.A00 = 1;
                                if (interfaceC0793Kpi.FUW(str, str2, this) == r4) {
                                    return r4;
                                }
                            } else {
                                InterfaceC0793Kpi interfaceC0793Kpi2 = hvn.A00;
                                String str3 = this.A02;
                                String str4 = hvn.A01;
                                this.A00 = 2;
                                if (interfaceC0793Kpi2.A7d(str3, str4, this) == r4) {
                                    return r4;
                                }
                            }
                        }
                        break;
                    } catch (Throwable th) {
                        0sS.A0H("FolderPickerViewModel", "toggleConversationInFolder failed", th);
                    }
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL /* 1 */:
                    1HI r5 = 1HI.A02;
                    int i = this.A00;
                    if (i == 0) {
                        04M.A01(obj);
                        this.A00 = 1;
                        if (1yl.A01(this, 4000L) == r5) {
                            return r5;
                        }
                    } else {
                        if (i != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                    }
                    Yoq yoq2 = ((Hw9) this.A01).A09;
                    String str5 = this.A02;
                    boolean z2 = this.A03;
                    do {
                        value3 = yoq2.getValue();
                        mapA0H = (java.util.Map) value3;
                        if (csz.areEqual(mapA0H.get(str5), Boolean.valueOf(z2))) {
                            mapA0H = 4NS.A0H(str5, mapA0H);
                        }
                    } while (!yoq2.AYl(value3, mapA0H));
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    1HI r6 = 1HI.A02;
                    int i2 = this.A00;
                    try {
                        if (i2 != 0) {
                            if (i2 != 1) {
                                04M.A01(obj);
                            } else {
                                04M.A01(obj);
                            }
                            iqK = (IqK) obj;
                            HvZ hvZ = (HvZ) this.A01;
                            if (!iqK.A04) {
                                iqK = IqK.A05;
                            }
                            yoq = hvZ.A04;
                            do {
                                value2 = yoq.getValue();
                                iqd2 = (Iqd) value2;
                                List list = iqK.A02;
                                iri = new Iri();
                                iri.A00 = list;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } while (!yoq.AYl(value2, Iqd.A00(iri, iqd2.A02, iqd2.A04, iqK.A01, iqK.A00, iqK.A03, false)));
                            return Unit.INSTANCE;
                        }
                        04M.A01(obj);
                        if (this.A03) {
                            this.A00 = 1;
                            if (1yl.A01(this, 300L) == r6) {
                                return r6;
                            }
                        }
                        HvZ hvZ2 = (HvZ) this.A01;
                        FriendListRepository friendListRepository = (FriendListRepository) 19I.A0F(hvZ2.A01);
                        FbUserSession fbUserSession = hvZ2.A00;
                        String str6 = hvZ2.A02;
                        if (str6 == null) {
                            csz.A0x("userId");
                            throw 0S4.createAndThrow();
                        }
                        String str7 = this.A02;
                        this.A00 = 2;
                        obj = FriendListRepository.A00(fbUserSession, friendListRepository, str6, (String) null, str7, this);
                        if (obj == r6) {
                            return r6;
                        }
                        iqK = (IqK) obj;
                        HvZ hvZ3 = (HvZ) this.A01;
                        if (!iqK.A04) {
                            iqK = IqK.A05;
                        }
                        yoq = hvZ3.A04;
                        do {
                            value2 = yoq.getValue();
                            iqd2 = (Iqd) value2;
                            List list2 = iqK.A02;
                            iri = new Iri();
                            iri.A00 = list2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } while (!yoq.AYl(value2, Iqd.A00(iri, iqd2.A02, iqd2.A04, iqK.A01, iqK.A00, iqK.A03, false)));
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        Yoq yoq3 = ((HvZ) this.A01).A04;
                        do {
                            value = yoq3.getValue();
                            iqd = (Iqd) value;
                            irh = new Irh();
                            irh.A00 = th2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } while (!yoq3.AYl(value, Iqd.A00(irh, iqd.A02, iqd.A04, iqd.A03, iqd.A00, iqd.A05, iqd.A06)));
                    }
                    break;
                case 3:
                    if (this.A00 != 0) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    try {
                        Integer numValueOf = null;
                        2Yt r2 = 2Yt.A01(09E.A04(this.A02));
                        if (this.A03) {
                            2WI r1 = new 2WI();
                            r1.A0A = true;
                            r2.A04 = new 2WH(r1);
                        }
                        5EM r7 = Usv.A00().A0A(r2.A04(), CallerContext.A0A("ColorExtractor"));
                        2Wr r8 = (2Wr) eAY.A00(r7, TimeUnit.MILLISECONDS, -1L);
                        r7.AXk();
                        4r7 r9 = r8 != null ? (4r7) r8.A09() : null;
                        2Wu r10 = r9 instanceof 2Wu ? (2Wu) r9 : null;
                        Bitmap bitmap = r10 != null ? r10.A04 : null;
                        if (bitmap != null) {
                            aZe aze = (aZe) this.A01;
                            csz.A0o(aze);
                            try {
                                Spu spuA00 = new Svj(bitmap).A00();
                                switch (aze.ordinal()) {
                                    case 0:
                                        upS = UpS.A08;
                                        svl = (Svl) spuA00.A01.get(upS);
                                        numValueOf = svl != null ? Integer.valueOf(svl.A05) : null;
                                        break;
                                    case TonePalette.NEUTRAL /* 1 */:
                                        upS = UpS.A06;
                                        svl = (Svl) spuA00.A01.get(upS);
                                        numValueOf = svl != null ? Integer.valueOf(svl.A05) : null;
                                        break;
                                    case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                        upS = UpS.A04;
                                        svl = (Svl) spuA00.A01.get(upS);
                                        numValueOf = svl != null ? Integer.valueOf(svl.A05) : null;
                                        break;
                                    case 3:
                                        upS = UpS.A07;
                                        svl = (Svl) spuA00.A01.get(upS);
                                        numValueOf = svl != null ? Integer.valueOf(svl.A05) : null;
                                        break;
                                    case 4:
                                        upS = UpS.A05;
                                        svl = (Svl) spuA00.A01.get(upS);
                                        numValueOf = svl != null ? Integer.valueOf(svl.A05) : null;
                                        break;
                                    case 5:
                                        upS = UpS.A03;
                                        svl = (Svl) spuA00.A01.get(upS);
                                        numValueOf = svl != null ? Integer.valueOf(svl.A05) : null;
                                        break;
                                    case 6:
                                        svl = spuA00.A02;
                                        numValueOf = svl != null ? Integer.valueOf(svl.A05) : null;
                                        break;
                                    default:
                                        throw 18k.A1A();
                                }
                            } catch (Exception unused) {
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (r8 != null) {
                            r8.close();
                            break;
                        }
                        return numValueOf;
                    } catch (Exception unused2) {
                        return null;
                    }
                case 4:
                    r3 = 1HI.A02;
                    int i3 = this.A00;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                        return Unit.INSTANCE;
                    }
                    04M.A01(obj);
                    ReactionsRepository reactionsRepository = ((ReactionsViewModel) this.A01).A00;
                    String str8 = this.A02;
                    boolean z3 = this.A03;
                    this.A00 = 1;
                    objA05 = reactionsRepository.A05(str8, this, z3);
                    if (objA05 == r3) {
                        return r3;
                    }
                    return Unit.INSTANCE;
                default:
                    r3 = 1HI.A02;
                    int i4 = this.A00;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(obj);
                        return Unit.INSTANCE;
                    }
                    04M.A01(obj);
                    HatchConnectorRepository hatchConnectorRepository = (HatchConnectorRepository) ((FFq) this.A01).A09.A0N.getValue();
                    String str9 = this.A02;
                    boolean z4 = this.A03;
                    this.A00 = 1;
                    objA05 = hatchConnectorRepository.A0O(str9, this, z4);
                    if (objA05 == r3) {
                        return r3;
                    }
                    return Unit.INSTANCE;
            }
        } catch (CancellationException e) {
            throw e;
        }
    }
}
