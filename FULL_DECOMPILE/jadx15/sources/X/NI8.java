package X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.SpannedString;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.ui.nux.model.NuxStatus;
import com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.status.common.bubble.color.StatusColorPalette;
import com.facebook.presence.status.creation.composer.viewmodel.StatusComposerViewModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rp.platform.metaai.rsys.service.MetaAICallDismissalService;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NI8 extends Vuz implements fum {
    public final int $t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI8(Object obj, Object obj2, 5Bx r4, int i) {
        super(2, r4);
        this.$t = i;
        this.A05 = obj2;
        this.A06 = obj;
    }

    public final 5Bx create(Object obj, 5Bx r13) {
        Object obj2;
        Object obj3;
        int i;
        switch (this.$t) {
            case 0:
                MetaAiRepository metaAiRepository = (MetaAiRepository) this.A03;
                MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) this.A06;
                return new NI8((View) this.A02, (Fragment) this.A01, (MK4) this.A05, metaAiRepository, mailboxThreadSourceKey, r13);
            case TonePalette.NEUTRAL /* 1 */:
                5Oq r1 = (5Oq) this.A03;
                5z9 r0 = (5z9) this.A04;
                return new NI8((RGy) this.A02, (RXB) this.A06, (WeakReference) this.A01, r13, r0, r1);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new NI8(this.A05, this.A06, this.A01, r13, 2);
            case 3:
                obj2 = this.A05;
                obj3 = this.A06;
                i = 3;
                break;
            case 4:
                Object obj4 = this.A01;
                NI8 ni8 = new NI8(this.A05, this.A06, obj4, r13, 4);
                ni8.A02 = obj;
                return ni8;
            case 5:
                obj2 = this.A05;
                obj3 = this.A06;
                i = 5;
                break;
            case 6:
                C3614Lvv c3614Lvv = (C3614Lvv) this.A05;
                2Vu r5 = (2Vu) this.A03;
                return new NI8((SpannedString) this.A02, (2Gk) this.A04, r5, (C4658MYg) this.A01, (NT4) this.A06, c3614Lvv, r13);
            default:
                obj2 = this.A05;
                obj3 = this.A06;
                i = 7;
                break;
        }
        return new NI8(obj3, obj2, r13, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:164:0x04df  */
    /* JADX WARN: Code duplicated, block: B:166:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:168:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:218:? A[LOOP:5: B:169:0x0503->B:218:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0263 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v114, types: [int] */
    /* JADX WARN: Type inference failed for: r1v132 */
    /* JADX WARN: Type inference failed for: r1v135 */
    /* JADX WARN: Type inference failed for: r1v136 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object invokeSuspend(Object obj) throws 0S4 {
        2Vu r1;
        Object spannedString;
        C4753Mb5 c4753Mb5;
        Object value;
        C5151Mhq c5151Mhq;
        InterfaceC6827NWw interfaceC6827NWw;
        C5177MiI c5177MiI;
        Yoq yoq;
        InterfaceC6826NWv interfaceC6826NWvDh4;
        ImmutableList immutableListCuq;
        StatusComposerViewModel statusComposerViewModel;
        StatusElementModel statusElementModel;
        StatusElementModel.StatusPhotoElementModel statusPhotoElementModel;
        String str;
        1HI r2;
        NotesAudienceControlType notesAudienceControlTypeA00;
        Object objInvoke;
        7IE r3;
        Object obj2;
        Object value2;
        Object value3;
        C5290Mle c5290Mle;
        Object value4;
        Object objACB = obj;
        switch (this.$t) {
            case 0:
                r2 = 1HI.A02;
                int i = this.A00;
                if (i == 0) {
                    04M.A01(objACB);
                    MetaAiRepository metaAiRepository = (MetaAiRepository) this.A03;
                    MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) this.A06;
                    Context contextRequireContext = ((Fragment) this.A01).requireContext();
                    this.A00 = 1;
                    objACB = metaAiRepository.A02(contextRequireContext, mailboxThreadSourceKey, this);
                    if (objACB == r2) {
                        return r2;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objACB);
                        return Unit.INSTANCE;
                    }
                    04M.A01(objACB);
                }
                3CK r4 = 1EX.A01();
                NIC nic = new NIC(this.A02, objACB, this.A05, null, 11);
                this.A04 = null;
                this.A00 = 2;
                objInvoke = 1G9.A00(this, r4, nic);
                if (objInvoke == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                r2 = 1HI.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            obj2 = this.A05;
                            04M.A01(objACB);
                        } else {
                            04M.A01(objACB);
                        }
                        return Unit.INSTANCE;
                    }
                    04M.A01(objACB);
                    3CK r5 = 1EX.A02();
                    NI9 ni9 = new NI9(this.A06, obj2, this.A01, this.A02, null, 8);
                    this.A05 = null;
                    this.A00 = 3;
                    objInvoke = 1G9.A00(this, r5, ni9);
                    if (objInvoke == r2) {
                        return r2;
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objACB);
                5Oq r6 = (5Oq) this.A03;
                this.A00 = 1;
                objACB = r6.AQi(this);
                if (objACB == r2) {
                    return r2;
                }
                obj2 = objACB;
                5Oq r7 = (5Oq) this.A04;
                this.A05 = objACB;
                this.A00 = 2;
                if (r7.AQi(this) == r2) {
                    return r2;
                }
                3CK r8 = 1EX.A02();
                NI9 ni10 = new NI9(this.A06, obj2, this.A01, this.A02, null, 8);
                this.A05 = null;
                this.A00 = 3;
                objInvoke = 1G9.A00(this, r8, ni10);
                if (objInvoke == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r2 = 1HI.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    04M.A01(objACB);
                    NotesCreationScreenInfoManager notesCreationScreenInfoManager = (NotesCreationScreenInfoManager) this.A05;
                    List list = (List) this.A06;
                    this.A00 = 1;
                    objACB = NotesCreationScreenInfoManager.A01(notesCreationScreenInfoManager, list, this);
                    if (objACB == r2) {
                        return r2;
                    }
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objACB);
                        return Unit.INSTANCE;
                    }
                    04M.A01(objACB);
                }
                NYX nyx = (NYX) objACB;
                ArrayList arrayListA02 = null;
                if (nyx == null || (r3 = nyx.BUS()) == null) {
                    notesAudienceControlTypeA00 = null;
                    if (nyx != null) {
                    }
                    Function3 function3 = (Function3) this.A01;
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A00 = 2;
                    objInvoke = function3.invoke(notesAudienceControlTypeA00, arrayListA02, this);
                    if (objInvoke == r2) {
                        return r2;
                    }
                    return Unit.INSTANCE;
                }
                notesAudienceControlTypeA00 = AbstractC4929Mdz.A00(r3);
                ImmutableList<NZY> immutableListCSK = nyx.CSK();
                if (immutableListCSK != null) {
                    arrayListA02 = 39B.A02(immutableListCSK);
                    for (NZY nzy : immutableListCSK) {
                        arrayListA02.add(new NuxStatus(nzy.DnD(), nzy.CR7(), Integer.valueOf(nzy.C2f())));
                    }
                }
                Function3 function4 = (Function3) this.A01;
                this.A02 = null;
                this.A03 = null;
                this.A04 = null;
                this.A00 = 2;
                objInvoke = function4.invoke(notesAudienceControlTypeA00, arrayListA02, this);
                if (objInvoke == r2) {
                    return r2;
                }
                return Unit.INSTANCE;
            case 3:
                1HI r9 = 1HI.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    04M.A01(objACB);
                    statusComposerViewModel = (StatusComposerViewModel) this.A05;
                    statusElementModel = statusComposerViewModel.A07;
                    if (statusElementModel instanceof StatusElementModel.StatusPhotoElementModel) {
                        str = ((StatusElementModel.StatusPhotoElementModel) statusElementModel).A03;
                        StatusColorPalette statusColorPalette = StatusColorPalette.A00;
                        FbUserSession fbUserSession = statusComposerViewModel.A00;
                        if (fbUserSession == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        StatusElementModel statusElementModel2 = (StatusElementModel) this.A06;
                        this.A01 = null;
                        this.A02 = str;
                        this.A03 = statusComposerViewModel;
                        this.A04 = statusElementModel;
                        this.A00 = 1;
                        objACB = statusColorPalette.A03(fbUserSession, statusElementModel2, this);
                        if (objACB == r9) {
                            return r9;
                        }
                        StatusElementModel.StatusPhotoElementModel statusPhotoElementModel2 = (StatusElementModel.StatusPhotoElementModel) this.A06;
                        0V3[] r10 = StatusElementModel.StatusPhotoElementModel.A0A;
                        String str2 = statusPhotoElementModel2.A04;
                        String str3 = statusPhotoElementModel2.A05;
                        String str4 = statusPhotoElementModel2.A09;
                        Integer num = statusPhotoElementModel2.A02;
                        Integer num2 = statusPhotoElementModel2.A01;
                        String str5 = statusPhotoElementModel2.A06;
                        String str6 = statusPhotoElementModel2.A08;
                        String str7 = statusPhotoElementModel2.A07;
                        csz.A0n(str2);
                        csz.A0q(str3, 1);
                        csz.A0m(str);
                        statusComposerViewModel.A0e(statusElementModel, new StatusElementModel.StatusPhotoElementModel(num, num2, (Integer) objACB, str2, str3, str4, str5, str6, str7, str));
                        ((StatusComposerViewModel) this.A05).A0d(null);
                    } else {
                        statusPhotoElementModel = (StatusElementModel.StatusPhotoElementModel) this.A06;
                        StatusColorPalette statusColorPalette2 = StatusColorPalette.A00;
                        FbUserSession fbUserSession2 = statusComposerViewModel.A00;
                        if (fbUserSession2 == null) {
                            csz.A0x("fbUserSession");
                            throw 0S4.createAndThrow();
                        }
                        this.A01 = null;
                        this.A02 = statusComposerViewModel;
                        this.A03 = statusPhotoElementModel;
                        this.A00 = 2;
                        objACB = statusColorPalette2.A03(fbUserSession2, statusPhotoElementModel, this);
                        if (objACB == r9) {
                            return r9;
                        }
                        0V3[] r0 = StatusElementModel.StatusPhotoElementModel.A0A;
                        String str8 = statusPhotoElementModel.A04;
                        String str9 = statusPhotoElementModel.A05;
                        String str10 = statusPhotoElementModel.A09;
                        Integer num3 = statusPhotoElementModel.A02;
                        Integer num4 = statusPhotoElementModel.A01;
                        String str11 = statusPhotoElementModel.A06;
                        String str12 = statusPhotoElementModel.A08;
                        String str13 = statusPhotoElementModel.A07;
                        String str14 = statusPhotoElementModel.A03;
                        csz.A0n(str8);
                        csz.A0q(str9, 1);
                        csz.A0m(str14);
                        statusComposerViewModel.A0c(new StatusElementModel.StatusPhotoElementModel(num3, num4, (Integer) objACB, str8, str9, str10, str11, str12, str13, str14));
                    }
                } else if (i4 == 1) {
                    statusElementModel = (StatusElementModel) this.A04;
                    statusComposerViewModel = (StatusComposerViewModel) this.A03;
                    str = (String) this.A02;
                    04M.A01(objACB);
                    StatusElementModel.StatusPhotoElementModel statusPhotoElementModel3 = (StatusElementModel.StatusPhotoElementModel) this.A06;
                    0V3[] r11 = StatusElementModel.StatusPhotoElementModel.A0A;
                    String str15 = statusPhotoElementModel3.A04;
                    String str16 = statusPhotoElementModel3.A05;
                    String str17 = statusPhotoElementModel3.A09;
                    Integer num5 = statusPhotoElementModel3.A02;
                    Integer num6 = statusPhotoElementModel3.A01;
                    String str18 = statusPhotoElementModel3.A06;
                    String str19 = statusPhotoElementModel3.A08;
                    String str20 = statusPhotoElementModel3.A07;
                    csz.A0n(str15);
                    csz.A0q(str16, 1);
                    csz.A0m(str);
                    statusComposerViewModel.A0e(statusElementModel, new StatusElementModel.StatusPhotoElementModel(num5, num6, (Integer) objACB, str15, str16, str17, str18, str19, str20, str));
                    ((StatusComposerViewModel) this.A05).A0d(null);
                } else {
                    if (i4 != 2) {
                        throw 18k.A0i();
                    }
                    statusPhotoElementModel = (StatusElementModel.StatusPhotoElementModel) this.A03;
                    statusComposerViewModel = (StatusComposerViewModel) this.A02;
                    04M.A01(objACB);
                    0V3[] r12 = StatusElementModel.StatusPhotoElementModel.A0A;
                    String str21 = statusPhotoElementModel.A04;
                    String str22 = statusPhotoElementModel.A05;
                    String str110 = statusPhotoElementModel.A09;
                    Integer num7 = statusPhotoElementModel.A02;
                    Integer num8 = statusPhotoElementModel.A01;
                    String str111 = statusPhotoElementModel.A06;
                    String str112 = statusPhotoElementModel.A08;
                    String str113 = statusPhotoElementModel.A07;
                    String str114 = statusPhotoElementModel.A03;
                    csz.A0n(str21);
                    csz.A0q(str22, 1);
                    csz.A0m(str114);
                    statusComposerViewModel.A0c(new StatusElementModel.StatusPhotoElementModel(num7, num8, (Integer) objACB, str21, str22, str110, str111, str112, str113, str114));
                }
                return Unit.INSTANCE;
            case 4:
                1ww r13 = (1ww) this.A02;
                1HI r14 = 1HI.A02;
                int i5 = this.A00;
                try {
                    if (i5 == 0) {
                        04M.A01(objACB);
                        if (r13 != null) {
                            if ((18n.A1W(r13, (Function1) this.A01) ? r13 : null) != null) {
                                3Da r15 = (3Da) this.A05;
                                09v r16 = (09v) this.A06;
                                Intent intentPutExtra = new Intent(r15.A00, (Class<?>) MetaAICallDismissalService.class).putExtra("LOCAL_CALL_ID", ((MetaAiRsysSdkRealTimeSession) r13).A0G);
                                csz.A0a(intentPutExtra);
                                r16.A0D(r15.A00, intentPutExtra);
                                this.A02 = null;
                                this.A03 = null;
                                this.A04 = null;
                                this.A00 = 1;
                                if (1yl.A01(this, Long.MAX_VALUE) == r14) {
                                    return r14;
                                }
                            }
                        }
                        ((0LN) this.A06).A0I(((3Da) this.A05).A00, new Intent(((3Da) this.A05).A00, (Class<?>) MetaAICallDismissalService.class));
                        return Unit.INSTANCE;
                    }
                    if (i5 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(objACB);
                    ((0LN) this.A06).A0I(((3Da) this.A05).A00, new Intent(((3Da) this.A05).A00, (Class<?>) MetaAICallDismissalService.class));
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    ((0LN) this.A06).A0I(((3Da) this.A05).A00, new Intent(((3Da) this.A05).A00, (Class<?>) MetaAICallDismissalService.class));
                    throw th;
                }
            case 5:
                1HI r17 = 1HI.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 == 1) {
                        c4753Mb5 = (C4753Mb5) this.A01;
                        04M.A01(objACB);
                    } else {
                        if (i6 != 2) {
                            throw 18k.A0i();
                        }
                        04M.A01(objACB);
                    }
                    interfaceC6827NWw = (InterfaceC6827NWw) objACB;
                    if (interfaceC6827NWw != null || (interfaceC6826NWvDh4 = interfaceC6827NWw.Dh4()) == null || (immutableListCuq = interfaceC6826NWvDh4.Cuq()) == null || immutableListCuq.isEmpty()) {
                        Mm8.A02(EnumC4244MHt.A0s, ((AbstractC1742LCp) this.A05).A00);
                        c5177MiI = ((M6U) this.A05).A0A;
                        if (c5177MiI == null) {
                            AbstractC1600L6t.A1F();
                            throw 0S4.createAndThrow();
                        }
                        c5177MiI.A01();
                        yoq = ((AbstractC1742LCp) this.A05).A02;
                        while (!yoq.AYl(yoq.getValue(), MCL.SHOW_PHOTO_VALIDATION_FAILURE_DIALOG)) {
                        }
                        ViewModel viewModel = (ViewModel) this.A05;
                        NIE.A07(viewModel, ViewModelKt.getViewModelScope(viewModel), 92);
                    } else {
                        if (!(immutableListCuq instanceof Collection) || !immutableListCuq.isEmpty()) {
                            Iterator it = immutableListCuq.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((InterfaceC6825NWu) it.next()).DRp() != EnumC4206MFy.VERIFIED) {
                                        Mm8.A02(EnumC4244MHt.A0s, ((AbstractC1742LCp) this.A05).A00);
                                        c5177MiI = ((M6U) this.A05).A0A;
                                        if (c5177MiI == null) {
                                            AbstractC1600L6t.A1F();
                                            throw 0S4.createAndThrow();
                                        }
                                        c5177MiI.A01();
                                        yoq = ((AbstractC1742LCp) this.A05).A02;
                                        while (!yoq.AYl(yoq.getValue(), MCL.SHOW_PHOTO_VALIDATION_FAILURE_DIALOG)) {
                                        }
                                        ViewModel viewModel2 = (ViewModel) this.A05;
                                        NIE.A07(viewModel2, ViewModelKt.getViewModelScope(viewModel2), 92);
                                    }
                                }
                            }
                        }
                        M6U.A06((M6U) this.A05, null);
                    }
                    return Unit.INSTANCE;
                }
                04M.A01(objACB);
                M6U.A06((M6U) this.A05, null);
                M6U m6u = (M6U) this.A05;
                c4753Mb5 = m6u.A06.A00;
                MEmuDataRepository mEmuDataRepository = m6u.A04;
                Bitmap bitmap = (Bitmap) this.A06;
                this.A01 = c4753Mb5;
                this.A00 = 1;
                objACB = mEmuDataRepository.A03(bitmap, this);
                if (objACB == r17) {
                    return r17;
                }
                String str23 = (String) objACB;
                Yoq yoq2 = ((M6U) this.A05).A0Q;
                Bitmap bitmap2 = (Bitmap) this.A06;
                do {
                    value = yoq2.getValue();
                    c5151Mhq = (C5151Mhq) value;
                } while (!yoq2.AYl(value, C5151Mhq.A00(bitmap2, c5151Mhq.A01, c5151Mhq.A02, c5151Mhq.A03, c5151Mhq.A06, c5151Mhq.A07, c5151Mhq.A05, c5151Mhq.A04)));
                M6U m6u2 = (M6U) this.A05;
                m6u2.A06 = C5316MmJ.A01(m6u2.A06, new C5120MhK(bitmap2, 0Rv.A0C, str23), c4753Mb5.A01);
                Mm8.A01(EnumC4244MHt.A08, null, EnumC4222MGx.CENTER, null, ((AbstractC1742LCp) this.A05).A00, null);
                C5120MhK c5120MhK = ((M6U) this.A05).A06.A00.A00;
                if (c5120MhK != null) {
                    List listSingletonList = Collections.singletonList(c5120MhK);
                    MEmuDataRepository mEmuDataRepository2 = ((M6U) this.A05).A04;
                    this.A01 = null;
                    this.A02 = null;
                    this.A03 = null;
                    this.A04 = null;
                    this.A00 = 2;
                    objACB = mEmuDataRepository2.A07(listSingletonList, this);
                    if (objACB == r17) {
                        return r17;
                    }
                    interfaceC6827NWw = (InterfaceC6827NWw) objACB;
                    if (interfaceC6827NWw != null) {
                        Mm8.A02(EnumC4244MHt.A0s, ((AbstractC1742LCp) this.A05).A00);
                        c5177MiI = ((M6U) this.A05).A0A;
                        if (c5177MiI == null) {
                            AbstractC1600L6t.A1F();
                            throw 0S4.createAndThrow();
                        }
                        c5177MiI.A01();
                        yoq = ((AbstractC1742LCp) this.A05).A02;
                        while (!yoq.AYl(yoq.getValue(), MCL.SHOW_PHOTO_VALIDATION_FAILURE_DIALOG)) {
                        }
                        ViewModel viewModel3 = (ViewModel) this.A05;
                        NIE.A07(viewModel3, ViewModelKt.getViewModelScope(viewModel3), 92);
                    } else {
                        Mm8.A02(EnumC4244MHt.A0s, ((AbstractC1742LCp) this.A05).A00);
                        c5177MiI = ((M6U) this.A05).A0A;
                        if (c5177MiI == null) {
                            AbstractC1600L6t.A1F();
                            throw 0S4.createAndThrow();
                        }
                        c5177MiI.A01();
                        yoq = ((AbstractC1742LCp) this.A05).A02;
                        while (!yoq.AYl(yoq.getValue(), MCL.SHOW_PHOTO_VALIDATION_FAILURE_DIALOG)) {
                        }
                        ViewModel viewModel4 = (ViewModel) this.A05;
                        NIE.A07(viewModel4, ViewModelKt.getViewModelScope(viewModel4), 92);
                    }
                }
                return Unit.INSTANCE;
            case 6:
                1HI r18 = 1HI.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    04M.A01(objACB);
                    List list2 = ((C3614Lvv) this.A05).A07;
                    if (list2 != null && !list2.isEmpty()) {
                        NT4 nt4 = (NT4) this.A06;
                        Context contextA06 = Fv3.A06(this.A04);
                        SpannedString spannedString2 = (SpannedString) this.A02;
                        List list3 = ((C3614Lvv) this.A05).A07;
                        Fxz fxz = this.A01 != null ? new Fxz(this.A03, (5Bx) null, 64, 42) : null;
                        this.A00 = 1;
                        objACB = nt4.ACB(contextA06, spannedString2, list3, this, fxz);
                        if (objACB == r18) {
                            return r18;
                        }
                    } else if (!csz.areEqual(Fv3.A0w(this.A03), this.A02)) {
                        r1 = (2Vu) this.A03;
                        spannedString = this.A02;
                        r1.A02(spannedString);
                    }
                    return Unit.INSTANCE;
                }
                if (i7 != 1) {
                    throw 18k.A0i();
                }
                04M.A01(objACB);
                r1 = (2Vu) this.A03;
                spannedString = new SpannedString((CharSequence) objACB);
                r1.A02(spannedString);
                return Unit.INSTANCE;
            default:
                1HI r19 = 1HI.A02;
                String str24 = this.A00;
                try {
                    if (str24 == 0) {
                        04M.A01(objACB);
                        Yoq yoq3 = ((LDC) this.A05).A06;
                        do {
                            value3 = yoq3.getValue();
                            c5290Mle = (C5290Mle) value3;
                        } while (!yoq3.AYl(value3, C5290Mle.A00(c5290Mle.A01, c5290Mle.A02, c5290Mle.A03, c5290Mle.A05, c5290Mle.A04, 2132039769, true)));
                        C4856Mcn c4856Mcn = (C4856Mcn) this.A06;
                        c4856Mcn.A03(C5290Mle.A01((LDC) this.A05), 7Br.A0v(1));
                        Integer num9 = 0Rv.A00;
                        QuickPerformanceLogger quickPerformanceLogger = c4856Mcn.A00;
                        if (quickPerformanceLogger != null) {
                            quickPerformanceLogger.markerAnnotate(132529626, "mutation_type", "CREATE");
                            quickPerformanceLogger.markerPoint(132529626, "mutation_start");
                        }
                        String strA01 = C5290Mle.A01((LDC) this.A05);
                        C5227Mk6.A01(((LDC) this.A05).A00, 7Br.A0v(1), null, strA01, MUR.A00(num9), 128, 10);
                        C5290Mle c5290Mle2 = (C5290Mle) ((LDC) this.A05).A06.getValue();
                        C4821McD c4821McD = new C4821McD(EnumC4087MBh.CUSTOM, 0SF.A0W("custom_create_", Calendar.getInstance().getTimeInMillis()), 4HW.A12(c5290Mle2.A05), null, c5290Mle2.A04, null, false);
                        C5132MhW c5132MhW = new C5132MhW(c5290Mle2.A01, c5290Mle2.A02, c5290Mle2.A03, QJZ.A00);
                        LDC ldc = (LDC) this.A05;
                        TopicSubscriptionsNetworkService topicSubscriptionsNetworkService = ldc.A01;
                        String str25 = ldc.A04;
                        this.A01 = strA01;
                        this.A02 = null;
                        this.A03 = null;
                        this.A04 = null;
                        this.A00 = 1;
                        str24 = strA01;
                        if (topicSubscriptionsNetworkService.A05(c4821McD, c5132MhW, str25, this) == r19) {
                            return r19;
                        }
                    } else {
                        if (str24 != 1) {
                            throw 18k.A0i();
                        }
                        String str26 = (String) this.A01;
                        04M.A01(objACB);
                        str24 = str26;
                    }
                    Yoq yoq4 = ((LDC) this.A05).A06;
                    do {
                        value4 = yoq4.getValue();
                    } while (!C5290Mle.A02((C5290Mle) value4, value4, yoq4));
                    C4856Mcn c4856Mcn2 = (C4856Mcn) this.A06;
                    c4856Mcn2.A01();
                    QuickPerformanceLogger quickPerformanceLogger2 = c4856Mcn2.A00;
                    if (quickPerformanceLogger2 != null) {
                        quickPerformanceLogger2.markerEnd(132529626, (short) 2);
                    }
                    C5227Mk6.A01(((LDC) this.A05).A00, 7Br.A0v(1), null, str24, MUR.A00(0Rv.A00), 128, 11);
                    ((LDC) this.A05).A05.Fpa(N7O.A00);
                    break;
                } catch (CancellationException e) {
                    C4856Mcn c4856Mcn3 = (C4856Mcn) this.A06;
                    c4856Mcn3.A01();
                    c4856Mcn3.A00();
                    throw e;
                } catch (Exception e2) {
                    Yoq yoq5 = ((LDC) this.A05).A06;
                    do {
                        value2 = yoq5.getValue();
                    } while (!C5290Mle.A02((C5290Mle) value2, value2, yoq5));
                    C4856Mcn c4856Mcn4 = (C4856Mcn) this.A06;
                    c4856Mcn4.A01();
                    c4856Mcn4.A02(001.A0d(e2));
                    ((LDC) this.A05).A00.A02(null, 0Rv.A00, 128, str24);
                    Yoq yoq6 = ((LDC) this.A05).A05;
                    N7M n7m = new N7M();
                    n7m.A00 = 2132039766;
                    AbstractC1602L6v.A1Q(yoq6, null, n7m);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI8(SpannedString spannedString, 2Gk r3, 2Vu r4, C4658MYg c4658MYg, NT4 nt4, C3614Lvv c3614Lvv, 5Bx r8) {
        super(2, r8);
        this.$t = 6;
        this.A05 = c3614Lvv;
        this.A03 = r4;
        this.A02 = spannedString;
        this.A06 = nt4;
        this.A04 = r3;
        this.A01 = c4658MYg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI8(Object obj, Object obj2, Object obj3, 5Bx r5, int i) {
        super(2, r5);
        this.$t = i;
        this.A05 = obj;
        this.A06 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI8(RGy rGy, RXB rxb, WeakReference weakReference, 5Bx r5, 5z9 r6, 5Oq r7) {
        super(2, r5);
        this.$t = 1;
        this.A03 = r7;
        this.A04 = r6;
        this.A02 = rGy;
        this.A01 = weakReference;
        this.A06 = rxb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI8(View view, Fragment fragment, MK4 mk4, MetaAiRepository metaAiRepository, MailboxThreadSourceKey mailboxThreadSourceKey, 5Bx r7) {
        super(2, r7);
        this.$t = 0;
        this.A03 = metaAiRepository;
        this.A06 = mailboxThreadSourceKey;
        this.A01 = fragment;
        this.A02 = view;
        this.A05 = mk4;
    }
}
