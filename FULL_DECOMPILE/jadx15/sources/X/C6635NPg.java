package X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.closefriends.CloseFriendsSettingsActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.status.data.model.StatusElementModel;
import com.facebook.rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.user.model.User;
import com.google.common.collect.RegularImmutableMap;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NPg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6635NPg extends Vuw implements 1X3 {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6635NPg(Object obj, int i) {
        super(4);
        this.$t = i;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws 0S4 {
        EnumC4233MHi enumC4233MHi;
        EnumC4234MHj enumC4234MHj;
        Function1 function1;
        Object obj5;
        3X9 r1;
        1ww r11;
        switch (this.$t) {
            case 0:
                List list = (List) obj;
                boolean zA1V = 001.A1V(obj2);
                boolean zA1V2 = 001.A1V(obj3);
                csz.A0q(list, 0);
                csz.A0g(obj4);
                String strA0f = 18l.A0f();
                Integer num = zA1V ? 0Rv.A00 : zA1V2 ? 0Rv.A0C : 0Rv.A01;
                Integer num2 = 0Rv.A00;
                List listA1M = QJb.A1M(list);
                Integer num3 = 0Rv.A01;
                boolean z = false;
                boolean zA1W = 001.A1W(num, num3);
                csz.A0q(listA1M, 0);
                C5172MiB c5172MiB = new C5172MiB(RegularImmutableMap.A03, num2, (listA1M.isEmpty() || zA1W) ? null : QJb.A1Z(listA1M), listA1M.isEmpty());
                Iterator it = listA1M.iterator();
                while (it.hasNext()) {
                    c5172MiB = c5172MiB.A01(it.next(), false);
                }
                LHp lHp = new LHp();
                ((MQS) lHp).A02 = c5172MiB;
                ((MQS) lHp).A03 = new LHo();
                ((MQS) lHp).A07 = true;
                ((MQS) lHp).A05 = new AtomicReference();
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((AbstractC1838LHq) lHp).A00 = 001.A0z();
                lHp.A07 = num;
                lHp.A08 = num2;
                lHp.A0A = null;
                lHp.A00 = -1;
                if (num == num3 && !list.isEmpty()) {
                    z = true;
                }
                lHp.A0G = z;
                ArrayList arrayListA0z = 001.A0z();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    C4716MaT.A00(arrayListA0z, it2);
                }
                lHp.A0D = QJb.A1Z(arrayListA0z);
                lHp.A0E = 0Uz.A01(C6557NMf.A02(lHp, 104));
                lHp.A06 = new C5016MfP(lHp);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                CloseFriendsSettingsActivity closeFriendsSettingsActivity = (CloseFriendsSettingsActivity) this.A00;
                FbUserSession fbUserSessionA2m = closeFriendsSettingsActivity.A2m();
                int size = list.size();
                3X9 r10 = XZ3.A00(closeFriendsSettingsActivity.getIntent(), 3X9.class, "origin");
                if (r10 == null) {
                    String strA1H = CloseFriendsSettingsActivity.A1H(closeFriendsSettingsActivity, "origin");
                    r10 = null;
                    if (strA1H != null) {
                        try {
                            r1 = 3X9.valueOf(strA1H);
                        } catch (Throwable th) {
                            r1 = 4HW.A1C(th);
                        }
                        r10 = r1 instanceof 04K ? null : r1;
                    }
                    break;
                }
                String strA1H2 = CloseFriendsSettingsActivity.A1H(closeFriendsSettingsActivity, "show_toast");
                boolean zA1V3 = strA1H2 != null ? 18m.A1V(QJX.A0X(strA1H2), true) : false;
                Intent intent = closeFriendsSettingsActivity.getIntent();
                String strA00 = 4HV.A00(1570);
                LHp.A01(closeFriendsSettingsActivity, r10, null, fbUserSessionA2m, null, lHp, strA0f, 1001, size, false, false, zA1V3, intent.getBooleanExtra(strA00, false), false);
                if (!closeFriendsSettingsActivity.getIntent().getBooleanExtra(strA00, false)) {
                    closeFriendsSettingsActivity.finish();
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                Note note = (Note) obj;
                User user = (User) obj2;
                ThreadKey threadKey = (ThreadKey) obj3;
                NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) obj4;
                18n.A1B(note, user, threadKey, noteViewerDataModel);
                L9j l9j = (L9j) this.A00;
                C5027Mfe c5027Mfe = l9j.A0D;
                if (c5027Mfe != null) {
                    if (c5027Mfe.A01) {
                        Note note2 = l9j.A0A;
                        if (note2 == null) {
                            AbstractC1600L6t.A19();
                        } else {
                            C5027Mfe.A00(note2, c5027Mfe);
                        }
                    }
                    l9j.A0A = note;
                    l9j.A0C = L9j.A01(threadKey, noteViewerDataModel, l9j, user);
                    190.A03(247522);
                    l9j.A0D = new C5027Mfe(note);
                    ANS.A0J().A05(new NAV(note, l9j));
                    L9j.A09(l9j);
                    LithoView lithoView = l9j.A06;
                    if (lithoView != null) {
                        lithoView.post(new RunnableC6260N8n(l9j));
                    }
                    return Unit.INSTANCE;
                }
                csz.A0x("notesMusicPlayerController");
                throw 0S4.createAndThrow();
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                StatusElementModel statusElementModel = (StatusElementModel) obj;
                int iA00 = 001.A00(obj2);
                int iA01 = 001.A00(obj3);
                csz.A0n(statusElementModel);
                function1 = ((C3605Lvm) this.A00).A0E;
                C3857M0p c3857M0p = new C3857M0p();
                c3857M0p.A02 = statusElementModel;
                c3857M0p.A01 = iA00;
                c3857M0p.A00 = iA01;
                c3857M0p.A03 = (CharSequence) obj4;
                obj5 = c3857M0p;
                break;
            case 3:
                EnumC4208MGa enumC4208MGa = (EnumC4208MGa) obj;
                int iA02 = 001.A00(obj2);
                String str = (String) obj3;
                String str2 = (String) obj4;
                4HX.A1O(enumC4208MGa, str, str2);
                function1 = ((C2964LlQ) this.A00).A03;
                N3H n3h = new N3H();
                n3h.A02 = str;
                n3h.A03 = str2;
                n3h.A01 = enumC4208MGa;
                n3h.A00 = iA02;
                obj5 = n3h;
                break;
            case 4:
                EnumC4208MGa enumC4208MGa2 = (EnumC4208MGa) obj;
                int iA03 = 001.A00(obj2);
                String str3 = (String) obj3;
                String str4 = (String) obj4;
                4HX.A1O(enumC4208MGa2, str3, str4);
                C3584LvR c3584LvR = (C3584LvR) this.A00;
                long j = C3584LvR.A02;
                c3584LvR.A01.A0A(enumC4208MGa2, str3, str4, iA03);
                return Unit.INSTANCE;
            case 5:
                EnumC4208MGa enumC4208MGa3 = (EnumC4208MGa) obj;
                int iA04 = 001.A00(obj2);
                String str5 = (String) obj3;
                String str6 = (String) obj4;
                4HX.A1O(enumC4208MGa3, str5, str6);
                C3584LvR c3584LvR2 = (C3584LvR) this.A00;
                long j2 = C3584LvR.A02;
                c3584LvR2.A01.A0A(enumC4208MGa3, str5, str6, iA04);
                return Unit.INSTANCE;
            case 6:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                String str9 = (String) obj3;
                boolean zA1V4 = 001.A1V(obj4);
                18m.A1A(str7, str8, str9);
                function1 = (Function1) this.A00;
                if (function1 != null) {
                    C4423MOy c4423MOy = new C4423MOy();
                    c4423MOy.A00 = str7;
                    c4423MOy.A02 = str8;
                    c4423MOy.A01 = str9;
                    c4423MOy.A03 = zA1V4;
                    obj5 = c4423MOy;
                    break;
                }
                return Unit.INSTANCE;
            case 7:
                C4390MNr c4390MNr = (C4390MNr) obj4;
                18n.A1B(obj, obj2, obj3, c4390MNr);
                Fragment fragment = (Fragment) this.A00;
                Fragment fragment2 = fragment.mParentFragment;
                csz.A0t(fragment2, "null cannot be cast to non-null type com.meta.metaai.p13ntransparency.core.impl.fragment.PersonalizationTransparencyFragment");
                C4013M8k c4013M8k = (C4013M8k) fragment2;
                String str10 = c4390MNr.A00;
                C6554NMc c6554NMc = new C6554NMc(27, obj, obj2, fragment, obj3, c4390MNr);
                c4013M8k.A01 = str10;
                c4013M8k.A0Q().A06(0Rv.A00, null, c6554NMc);
                return Unit.INSTANCE;
            case 8:
                String str11 = (String) obj;
                boolean zA1V5 = 001.A1V(obj2);
                String str12 = (String) obj3;
                String str13 = (String) obj4;
                M42 m42 = (M42) this.A00;
                TaskViewModel taskViewModelA0w = AbstractC1601L6u.A0w(m42);
                C5030Mfh c5030Mfh = taskViewModelA0w.A02;
                String strA01 = (taskViewModelA0w.A0D() && zA1V5) ? taskViewModelA0w.A04.A09 : taskViewModelA0w.A04.A01();
                csz.A0f(strA01);
                EnumC4232MHh enumC4232MHh = EnumC4232MHh.AI_TASK_CREATED;
                EnumC4224MGz enumC4224MGz = EnumC4224MGz.TASKS;
                EnumC4236MHl enumC4236MHlA00 = C5175MiF.A00(c5030Mfh);
                if (enumC4236MHlA00 == EnumC4236MHl.FEED_DEEP_DIVE) {
                    enumC4233MHi = EnumC4233MHi.ANSWER_SHEET;
                    enumC4234MHj = EnumC4234MHj.TASK_WIDGET_GET_UPDATES;
                } else {
                    enumC4233MHi = EnumC4233MHi.BOTTOM_SHEET;
                    enumC4234MHj = EnumC4234MHj.SUBMIT;
                }
                C5030Mfh.A00(enumC4224MGz, enumC4236MHlA00, enumC4232MHh, enumC4233MHi, enumC4234MHj, c5030Mfh, str11, str12, str13, strA01);
                C4304MKb c4304MKb = new C4304MKb();
                c4304MKb.A01 = zA1V5;
                c4304MKb.A00 = str11;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC1601L6u.A1X(((C6052N0a) m42.A0D()).A01, c4304MKb);
                M42.A01(m42).A00(new C6516NKq(str11, m42, 22));
                return Unit.INSTANCE;
            case 9:
                return Unit.INSTANCE;
            default:
                String str14 = (String) obj;
                String str15 = (String) obj2;
                EnumC4088MBi enumC4088MBi = (EnumC4088MBi) obj3;
                18m.A1A(str14, str15, enumC4088MBi);
                LDY ldy = ((C3573LvG) this.A00).A03;
                if (enumC4088MBi.ordinal() == 0) {
                    ldy.A0V.invoke(str14, str15, obj4);
                } else {
                    if (obj4 == 5MI.A03) {
                        Context context = ldy.A00;
                        csz.A0q(context, 0);
                        if (str14.equals(context.getString(2132029519))) {
                            MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) ldy.A03;
                            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionBS0 = messengerMetaAiRealTimeSessionController.BS0();
                            if (metaAiRsysSdkRealTimeSessionBS0 != null) {
                                C5197MjZ.A00(messengerMetaAiRealTimeSessionController.A00, metaAiRsysSdkRealTimeSessionBS0);
                            }
                        } else {
                            r11 = ldy.A02;
                            if (r11 != null) {
                                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) r11;
                                1G9.A07(new C6441NGm(metaAiRsysSdkRealTimeSession, str15, str14, null, 1), metaAiRsysSdkRealTimeSession.A0b);
                            }
                        }
                    } else {
                        r11 = ldy.A02;
                        if (r11 != null) {
                            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) r11;
                            1G9.A07(new C6441NGm(metaAiRsysSdkRealTimeSession2, str15, str14, null, 1), metaAiRsysSdkRealTimeSession2.A0b);
                        }
                    }
                    LDY.A06(ldy, str14);
                }
                return Unit.INSTANCE;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(obj5);
        return Unit.INSTANCE;
    }
}
