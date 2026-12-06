package X;

import android.content.Context;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.appswitch.msgrtofb.usercheck.FbUserCheckerImpl;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.meta.hatch.ui.fileviewer.actions.HatchFileActionRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NHz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6452NHz extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6452NHz(Context context, MM7 mm7, String str, 5Bx r5, boolean z) {
        super(2, r5);
        this.$t = 0;
        this.A04 = mm7;
        this.A03 = context;
        this.A05 = str;
        this.A06 = z;
    }

    public final 5Bx create(Object obj, 5Bx r20) {
        boolean z;
        Object obj2;
        Object obj3;
        String str;
        Object obj4;
        int i;
        switch (this.$t) {
            case 0:
                C6452NHz c6452NHz = new C6452NHz((Context) this.A03, (MM7) this.A04, this.A05, r20, this.A06);
                c6452NHz.A01 = obj;
                return c6452NHz;
            case TonePalette.NEUTRAL /* 1 */:
                obj3 = this.A01;
                z = this.A06;
                obj2 = this.A04;
                obj4 = this.A03;
                str = this.A05;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                z = this.A06;
                obj2 = this.A04;
                obj3 = this.A01;
                str = this.A05;
                obj4 = this.A03;
                i = 2;
                break;
            case 3:
                return new C6452NHz((Context) this.A03, (FtM) this.A04, (HatchFileActionRepository) this.A01, (E0r) this.A02, this.A05, r20, this.A06);
            default:
                Object obj5 = this.A01;
                Object obj6 = this.A04;
                C6452NHz c6452NHz2 = new C6452NHz(this.A03, obj6, obj5, this.A05, r20, 4, this.A06);
                c6452NHz2.A02 = obj;
                return c6452NHz2;
        }
        return new C6452NHz(obj4, obj2, obj3, str, r20, i, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:81:0x0222 A[RETURN] */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        1HI r1;
        Object objA08;
        37V mailboxFutureImpl;
        6BW r0;
        Object objA01 = obj;
        switch (this.$t) {
            case 0:
                Sen sen = (Sen) this.A01;
                r1 = 1HI.A02;
                int i = this.A00;
                if (i != 0) {
                    if (i == 1) {
                        04M.A01(objA01);
                    } else {
                        04M.A01(objA01);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                MM7 mm7 = (MM7) this.A04;
                UgcAiBotPickerFetchSectionService ugcAiBotPickerFetchSectionService = mm7.A01;
                FbUserSession fbUserSession = mm7.A00;
                String str = this.A05;
                boolean z = this.A06;
                this.A01 = sen;
                this.A00 = 1;
                objA01 = ugcAiBotPickerFetchSectionService.A00(fbUserSession, str, this, z);
                if (objA01 == r1) {
                    return r1;
                }
                this.A01 = null;
                this.A02 = null;
                this.A00 = 2;
                objA08 = sen.emit(objA01, this);
                if (objA08 == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                1HI r2 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA01);
                } else {
                    04M.A01(objA01);
                    Iterator it = ((List) this.A01).iterator();
                    Object obj2 = null;
                    boolean z2 = false;
                    Object obj3 = null;
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (000.A00(513).equals(next) || 000.A00(16).equals(next)) {
                                if (!z2) {
                                    obj3 = next;
                                    z2 = true;
                                }
                            }
                        } else if (z2) {
                            obj2 = obj3;
                        }
                    }
                    String str2 = (String) obj2;
                    boolean z3 = this.A06;
                    FbUserCheckerImpl fbUserCheckerImpl = (FbUserCheckerImpl) this.A04;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                    List list = (List) this.A01;
                    String str3 = this.A05;
                    this.A02 = null;
                    if (z3) {
                        this.A00 = 1;
                        objA01 = FbUserCheckerImpl.A00(fbUserSession2, fbUserCheckerImpl, str3, str2, list, this);
                    } else {
                        this.A00 = 2;
                        objA01 = 1F0.A00(this, new Fap(list, fbUserCheckerImpl, fbUserSession2, str3, str2, (5Bx) null, 0));
                    }
                    if (objA01 == r2) {
                        return r2;
                    }
                }
                List list2 = (List) objA01;
                csz.A0n(list2);
                Zyd zyd = new Zyd();
                zyd.A00 = list2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return zyd;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                1HI r3 = 1HI.A02;
                if (this.A00 != 0) {
                    04M.A01(objA01);
                } else {
                    04M.A01(objA01);
                    boolean z4 = this.A06;
                    Object obj4 = this.A04;
                    if (z4) {
                        MailboxFeature mailboxFeature = (MailboxFeature) this.A01;
                        String str4 = this.A05;
                        5He r4 = mailboxFeature.mMailboxApiHandleMetaProvider.Amp(0);
                        mailboxFutureImpl = new 37V(r4);
                        int iA00 = 4VB.A00("loadTamClientCheckStickerExistsInClientAttachments", 18j.A00(56));
                        mailboxFutureImpl.A00 = iA00;
                        boolean zFaj = r4.Faj(new PiU(mailboxFeature, mailboxFutureImpl, str4, iA00, 8));
                        if (!zFaj) {
                            mailboxFutureImpl.cancel(false);
                        }
                        4VB.A07(iA00, Boolean.valueOf(zFaj));
                        this.A02 = obj4;
                        this.A00 = 1;
                    } else {
                        MailboxFeature mailboxFeature2 = (MailboxFeature) this.A03;
                        String str5 = this.A05;
                        5He r5 = mailboxFeature2.mMailboxApiHandleMetaProvider.Amp(0);
                        mailboxFutureImpl = new MailboxFutureImpl(r5);
                        18m.A15(mailboxFutureImpl, r5, new HLj(mailboxFeature2, mailboxFutureImpl, str5, 3), false);
                        this.A02 = obj4;
                        this.A00 = 2;
                    }
                    objA01 = 4lh.A01(mailboxFutureImpl, this);
                    if (objA01 == r3) {
                        return r3;
                    }
                }
                csz.A0c(objA01);
                MailboxNullable mailboxNullable = (MailboxNullable) objA01;
                6BW r6 = (6BW) mailboxNullable.value;
                boolean z5 = false;
                if (r6 != null && r6.resultSet.getCount() > 0 && (r0 = (6BW) mailboxNullable.value) != null && r0.resultSet.getBoolean(0, 0)) {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            case 3:
                r1 = 1HI.A02;
                int i2 = this.A00;
                try {
                    if (i2 == 0) {
                        04M.A01(objA01);
                        HatchFileActionRepository hatchFileActionRepository = (HatchFileActionRepository) this.A01;
                        E0r e0r = (E0r) this.A02;
                        boolean z6 = this.A06;
                        Context context = (Context) this.A03;
                        this.A00 = 1;
                        objA08 = hatchFileActionRepository.A08(context, e0r, this, z6);
                        if (objA08 == r1) {
                            return r1;
                        }
                    } else {
                        if (i2 != 1) {
                            throw 18k.A0i();
                        }
                        04M.A01(objA01);
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    ((FtM) this.A04).Fsm((Context) this.A03, this.A05);
                }
                return Unit.INSTANCE;
            default:
                5zU r12 = (5zU) this.A02;
                r1 = 1HI.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objA01);
                    return Unit.INSTANCE;
                }
                04M.A01(objA01);
                List list3 = (List) this.A01;
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A04;
                5Bi r9 = (5Bi) this.A03;
                boolean z7 = this.A06;
                String str6 = this.A05;
                ArrayList arrayListA02 = 39B.A02(list3);
                int i4 = 0;
                for (Object obj5 : list3) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4828McK c4828McK = (C4828McK) obj5;
                    Dhh.A1O(arrayListA02, new ImagineGenerationImageRepository$generateImagesForRequests$1$1$1$1(imagineGenerationImageRepository, new C4828McK(c4828McK.A01, c4828McK.A02, c4828McK.A04, c4828McK.A03, i4, c4828McK.A07, c4828McK.A08, c4828McK.A06, c4828McK.A05), str6, null, r9, i4, z7), r12);
                    i4 = i5;
                }
                this.A02 = null;
                this.A00 = 1;
                objA08 = 2IQ.A00(arrayListA02, this);
                if (objA08 == r1) {
                    return r1;
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6452NHz(Context context, FtM ftM, HatchFileActionRepository hatchFileActionRepository, E0r e0r, String str, 5Bx r7, boolean z) {
        super(2, r7);
        this.$t = 3;
        this.A01 = hatchFileActionRepository;
        this.A02 = e0r;
        this.A06 = z;
        this.A03 = context;
        this.A04 = ftM;
        this.A05 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6452NHz(Object obj, Object obj2, Object obj3, String str, 5Bx r6, int i, boolean z) {
        super(2, r6);
        this.$t = i;
        this.A01 = obj3;
        this.A06 = z;
        this.A04 = obj2;
        this.A03 = obj;
        this.A05 = str;
    }
}
