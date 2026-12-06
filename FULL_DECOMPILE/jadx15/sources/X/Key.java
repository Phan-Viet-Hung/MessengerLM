package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.aibot.threading.chats.data.MetaAiFolderGraphQLRepository;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.photobucket.repository.MomentRepositoryImpl;
import com.facebook.messaging.photobucket.share.ShareMomentLinkViewModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Key extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Key(Object obj, Object obj2, String str, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A03 = str;
        this.A02 = obj2;
        this.A01 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        Object obj2;
        String str;
        Object obj3;
        int i;
        switch (this.$t) {
            case 0:
                Key key = new Key((GrR) this.A01, this.A03, r10);
                key.A02 = obj;
                return key;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A02;
                str = this.A03;
                obj3 = this.A01;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                obj3 = this.A01;
                obj2 = this.A02;
                str = this.A03;
                i = 2;
                break;
            case 3:
                Key key2 = new Key((Hw2) this.A02, this.A03, r10);
                key2.A01 = obj;
                return key2;
            case 4:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 4;
                break;
            case 5:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 5;
                break;
            case 6:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 6;
                break;
            case 7:
                str = this.A03;
                obj2 = this.A02;
                obj3 = this.A01;
                i = 7;
                break;
            case 8:
                obj2 = this.A02;
                str = this.A03;
                obj3 = this.A01;
                i = 8;
                break;
            case 9:
                str = this.A03;
                obj3 = this.A01;
                obj2 = this.A02;
                i = 9;
                break;
            default:
                obj2 = this.A02;
                str = this.A03;
                obj3 = this.A01;
                i = 10;
                break;
        }
        return new Key(obj3, obj2, str, r10, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:8:0x0027 A[RETURN] */
    public final Object invokeSuspend(Object obj) {
        Object objA0d;
        1HI r4;
        Object objA01;
        try {
            switch (this.$t) {
                case 0:
                    MetaAiFolderGraphQLRepository metaAiFolderGraphQLRepository = (InterfaceC0793Kpi) this.A02;
                    r4 = 1HI.A02;
                    if (this.A00 == 0) {
                        04M.A01(obj);
                        String str = this.A03;
                        GrR grR = (GrR) this.A01;
                        this.A02 = null;
                        this.A00 = 1;
                        MetaAiFolderGraphQLRepository metaAiFolderGraphQLRepository2 = metaAiFolderGraphQLRepository;
                        csz.A0n(str);
                        objA01 = str.startsWith("optimistic_") ? MetaAiFolderGraphQLRepository.A02(grR, metaAiFolderGraphQLRepository2, str, this) : MetaAiFolderGraphQLRepository.A03(grR, metaAiFolderGraphQLRepository2, str, this);
                        if (objA01 != r4) {
                            objA01 = Unit.INSTANCE;
                        }
                        if (objA01 == r4) {
                            return r4;
                        }
                    } else {
                        04M.A01(obj);
                    }
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL /* 1 */:
                    r4 = 1HI.A02;
                    try {
                        if (this.A00 != 0) {
                            04M.A01(obj);
                        } else {
                            04M.A01(obj);
                            InterfaceC0793Kpi interfaceC0793Kpi = (InterfaceC0793Kpi) this.A02;
                            String str2 = this.A03;
                            GrR grR2 = (GrR) this.A01;
                            this.A00 = 1;
                            objA01 = interfaceC0793Kpi.Acj(grR2, str2, this);
                            if (objA01 == r4) {
                                return r4;
                            }
                        }
                    } catch (Throwable th) {
                        0sS.A0H("MetaAiThreadingChatsViewModel", "createFolder failed", th);
                    }
                    return Unit.INSTANCE;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    r4 = 1HI.A02;
                    try {
                        if (this.A00 != 0) {
                            04M.A01(obj);
                        } else {
                            04M.A01(obj);
                            fum fumVar = (fum) this.A01;
                            InterfaceC0793Kpi interfaceC0793Kpi2 = (InterfaceC0793Kpi) this.A02;
                            this.A00 = 1;
                            objA01 = fumVar.invoke(interfaceC0793Kpi2, this);
                            if (objA01 == r4) {
                                return r4;
                            }
                        }
                    } catch (Throwable th2) {
                        0sS.A0H("MetaAiThreadingChatsViewModel", 0SF.A0b(this.A03, 000.A00(53)), th2);
                    }
                    return Unit.INSTANCE;
                case 3:
                    IoV ioV = (IoV) this.A01;
                    if (this.A00 != 0) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    String str3 = this.A03;
                    Hw2 hw2 = (Hw2) this.A02;
                    if (str3 == null) {
                        List list = ioV.A01;
                        hw2.A09 = list;
                        GCv gCv = hw2.A04;
                        if (gCv == null || "all".equals(gCv.A01)) {
                            IpW ipW = (IpW) QJb.A0y(list);
                            hw2.A06 = ipW != null ? ipW.A0C : null;
                        }
                    } else {
                        hw2.A09 = QJb.A1D(ioV.A01, hw2.A09);
                    }
                    Hw2 hw3 = (Hw2) this.A02;
                    hw3.A07 = ioV.A00;
                    hw3.A0H = ioV.A02;
                    hw3.A0J = false;
                    hw3.A0G = true;
                    Hw2.A00(hw3);
                    return Unit.INSTANCE;
                case 4:
                    r4 = 1HI.A02;
                    if (this.A00 == 0) {
                        04M.A01(obj);
                        JKe jKe = (JKe) 19I.A0F(((Hw2) this.A02).A02);
                        Iq0 iq0 = (Iq0) this.A01;
                        String str4 = this.A03;
                        6Ca r0 = new 6Ca(new Key((Hw2) this.A02, str4, (5Bx) null), new fvE(new KfB(this.A02, null, 2), new 1wR(new Kf9(jKe, iq0, str4, null)), 77), 4);
                        this.A00 = 1;
                        objA01 = 1wa.A01(this, r0);
                        if (objA01 == r4) {
                            return r4;
                        }
                    } else {
                        04M.A01(obj);
                    }
                    return Unit.INSTANCE;
                case 5:
                    if (this.A00 != 0) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    Vlb vlb = (Vlb) this.A02;
                    Throwable thA0X = ((TbC) this.A01).A02;
                    if (thA0X == null) {
                        thA0X = 001.A0X(this.A03);
                    }
                    vlb.onError(thA0X);
                    return Unit.INSTANCE;
                case 6:
                    if (this.A00 != 0) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    try {
                        return (ThreadSummary) ((7FG) 19I.A0F(((AdvancedCryptoThreadOpener) this.A02).A03)).A08((ImmutableSet) this.A01, this.A03).get();
                    } catch (Exception e) {
                        if (EndToEnd.A06()) {
                            19I.A0D(((AdvancedCryptoThreadOpener) this.A02).A05).markerEnd(60503831, (short) 3);
                        }
                        throw new RuntimeException(ANQ.A00(508), e);
                    }
                case 7:
                    1HI r5 = 1HI.A02;
                    try {
                        if (this.A00 != 0) {
                            04M.A01(obj);
                        } else {
                            04M.A01(obj);
                            2Sp r1 = new 2Sn().A00((Context) this.A01, (FbUserSession) this.A02, UserKey.A00(7Br.A0w(Long.parseLong(this.A03))));
                            this.A00 = 1;
                            obj = 4li.A00(r1.A00(), this);
                            if (obj == r5) {
                                return r5;
                            }
                        }
                        return (User) obj;
                    } catch (Exception e2) {
                        0sS.A0H("MsysNotificationParser", 0SF.A0b("Failed to fetch user for senderId=", this.A03), e2);
                        return null;
                    }
                case 8:
                    1HI r6 = 1HI.A02;
                    int i = this.A00;
                    String strA00 = css.A00(332);
                    try {
                        if (i != 0) {
                            objA0d = Dhg.A0d(obj, obj);
                        } else {
                            04M.A01(obj);
                            MomentRepositoryImpl momentRepositoryImpl = ((ShareMomentLinkViewModel) this.A02).A00;
                            String str5 = this.A03;
                            this.A00 = 1;
                            objA0d = momentRepositoryImpl.A0F(str5, this);
                            if (objA0d == r6) {
                                return r6;
                            }
                        }
                        ShareMomentLinkViewModel shareMomentLinkViewModel = (ShareMomentLinkViewModel) this.A02;
                        if (!(objA0d instanceof 04K)) {
                            shareMomentLinkViewModel.A03.Fpa((Object) null);
                        }
                        String str6 = this.A03;
                        ShareMomentLinkViewModel shareMomentLinkViewModel2 = (ShareMomentLinkViewModel) this.A02;
                        JHs jHs = (JHs) this.A01;
                        Throwable thA00 = 04J.A00(objA0d);
                        if (thA00 != null) {
                            7Br.A1W("deleteMomentLink failed: linkId=", str6, thA00, "ShareMomentLinkVM");
                            7Bt.A0T().softReport(strA00, 0SF.A0b("deleteMomentLink failed: linkId=", str6), thA00);
                            shareMomentLinkViewModel2.A03.Fpa(jHs);
                        }
                        break;
                    } catch (Exception e3) {
                        0sS.A0H("ShareMomentLinkVM", "Failed to revoke moment link", e3);
                        7Bt.A0T().softReport(strA00, 0SF.A0b("Failed to revoke moment link: linkId=", this.A03), e3);
                        ((ShareMomentLinkViewModel) this.A02).A03.Fpa(this.A01);
                    }
                    return Unit.INSTANCE;
                case 9:
                    if (this.A00 != 0) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    ImmutableList.Builder builderA0q = 7Br.A0q();
                    List listA06 = new 19A(",").A06(this.A03, 0);
                    ArrayList arrayListA0z = 001.A0z();
                    Iterator it = listA06.iterator();
                    while (it.hasNext()) {
                        Dhj.A18(arrayListA0z, it);
                    }
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    19I r3 = (19I) this.A02;
                    ArrayList arrayListA02 = 39B.A02(arrayListA0z);
                    Iterator it2 = arrayListA0z.iterator();
                    while (it2.hasNext()) {
                        String strA0n = 001.A0n(it2);
                        19I.A0H(r3);
                        builderA0q.add(CwE.A00(fbUserSession, 4HW.A12(strA0n)));
                        arrayListA02.add(builderA0q);
                    }
                    return builderA0q.build();
                default:
                    r4 = 1HI.A02;
                    if (this.A00 == 0) {
                        04M.A01(obj);
                        4nq r2 = 4nq.A00;
                        Kf2 kf2 = new Kf2(this.A01, this.A02, this.A03, null, 8);
                        this.A00 = 1;
                        objA01 = 1G9.A00(this, r2, kf2);
                        if (objA01 == r4) {
                            return r4;
                        }
                    } else {
                        04M.A01(obj);
                    }
                    return Unit.INSTANCE;
            }
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Key(Hw2 hw2, String str, 5Bx r4) {
        super(2, r4);
        this.$t = 3;
        this.A03 = str;
        this.A02 = hw2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Key(GrR grR, String str, 5Bx r4) {
        super(2, r4);
        this.$t = 0;
        this.A03 = str;
        this.A01 = grR;
    }
}
