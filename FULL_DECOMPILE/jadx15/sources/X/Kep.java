package X;

import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aibot.threading.chats.MetaAiThreadingChatsViewModel;
import com.facebook.messaging.aibot.threading.model.MetaAiThreadingChat;
import com.facebook.messaging.homebase.HomebaseDashboardViewModel;
import com.facebook.messaging.photobucket.data.MomentParticipant;
import com.facebook.messaging.photobucket.repository.MomentRepositoryImpl;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Kep extends Vuz implements fum {
    public final int $t;
    public int A00;
    public boolean A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kep(Object obj, Object obj2, 5Bx r4, int i, boolean z) {
        super(2, r4);
        this.$t = i;
        this.A02 = obj;
        this.A01 = z;
        this.A03 = obj2;
    }

    public final 5Bx create(Object obj, 5Bx r10) {
        Object obj2;
        boolean z;
        Object obj3;
        int i;
        switch (this.$t) {
            case 0:
                obj2 = this.A02;
                z = this.A01;
                obj3 = this.A03;
                i = 0;
                break;
            case TonePalette.NEUTRAL /* 1 */:
                obj2 = this.A02;
                z = this.A01;
                obj3 = this.A03;
                i = 1;
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                Kep kep = new Kep((WIn) this.A03, (WuO) this.A02, r10);
                kep.A01 = 001.A1V(obj);
                return kep;
            default:
                z = this.A01;
                obj3 = this.A03;
                obj2 = this.A02;
                i = 3;
                break;
        }
        return new Kep(obj2, obj3, r10, i, z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return 18k.A1C(obj2, obj, this).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0180  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d7  */
    public final Object invokeSuspend(Object obj) {
        Integer num;
        J09 j09;
        String str;
        int i;
        boolean z;
        Object value;
        boolean z2;
        boolean z3;
        String str2;
        Yod yod;
        boolean z4;
        EnumC4147MDq enumC4147MDq;
        boolean z5;
        InterfaceC0854Kqj interfaceC0854KqjDd8;
        InterfaceC0853Kqi interfaceC0853KqiD1W;
        Object value2;
        Object objA0d;
        Object value3;
        Object value4;
        ArrayList arrayListA0z;
        Object value5;
        switch (this.$t) {
            case 0:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                InterfaceC0855Kqk interfaceC0855Kqk = (InterfaceC0855Kqk) this.A02;
                if (interfaceC0855Kqk != null && (interfaceC0854KqjDd8 = interfaceC0855Kqk.Dd8()) != null && (interfaceC0853KqiD1W = interfaceC0854KqjDd8.D1W()) != null) {
                    z = interfaceC0853KqiD1W.D2W();
                }
                if (z != this.A01) {
                    0sS.A0E("MemuSettingFragmentViewModel", "updating MEmu in Feed settings was not completely successful");
                }
                Hvb hvb = (Hvb) this.A03;
                Yoq yoq = hvb.A08;
                do {
                    value = yoq.getValue();
                    IqR iqR = (IqR) value;
                    z2 = iqR.A04;
                    z3 = iqR.A05;
                    str2 = iqR.A01;
                    yod = iqR.A02;
                    z4 = iqR.A07;
                    enumC4147MDq = iqR.A00;
                    z5 = iqR.A06;
                    csz.A0g(yod);
                    csz.A0j(enumC4147MDq);
                } while (!yoq.AYl(value, new IqR(enumC4147MDq, str2, yod, z2, z3, z4, z, z5)));
                Yoq yoq2 = hvb.A07;
                boolean z6 = this.A01;
                Inu inu = new Inu();
                inu.A00 = z6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Dhh.A1I(yoq2, inu);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A00 != 0) {
                    throw 18k.A0i();
                }
                04M.A01(obj);
                Object obj2 = this.A02;
                boolean z7 = this.A01;
                MetaAiThreadingChatsViewModel metaAiThreadingChatsViewModel = (MetaAiThreadingChatsViewModel) this.A03;
                Throwable thA00 = 04J.A00(obj2);
                if (thA00 != null) {
                    String message = thA00.getMessage();
                    if (message == null) {
                        message = AbstractC1599L6s.A00(83);
                    }
                    IrY irY = new IrY();
                    irY.A00 = message;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return irY;
                }
                List<MetaAiThreadingChat.MetaAiThreadingChatItem> list = (List) obj2;
                if (list.isEmpty() && !z7) {
                    return KIo.A00;
                }
                JK9 jk9 = metaAiThreadingChatsViewModel.A00;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(jk9.A00.now());
                Object objClone = calendar.clone();
                String strA00 = Nc0.A00(0);
                csz.A0t(objClone, strA00);
                Calendar calendar2 = (Calendar) objClone;
                HqE.A1K(calendar2);
                Object objClone2 = calendar2.clone();
                csz.A0t(objClone2, strA00);
                Calendar calendar3 = (Calendar) objClone2;
                calendar3.add(6, -1);
                int firstDayOfWeek = ((calendar2.get(7) - calendar2.getFirstDayOfWeek()) + 7) % 7;
                Object objClone3 = calendar2.clone();
                csz.A0t(objClone3, strA00);
                Calendar calendar4 = (Calendar) objClone3;
                calendar4.add(6, -firstDayOfWeek);
                Object objClone4 = calendar4.clone();
                csz.A0t(objClone4, strA00);
                Calendar calendar5 = (Calendar) objClone4;
                calendar5.add(3, -1);
                Object objClone5 = calendar2.clone();
                csz.A0t(objClone5, strA00);
                Calendar calendar6 = (Calendar) objClone5;
                calendar6.set(5, 1);
                Object objClone6 = calendar2.clone();
                csz.A0t(objClone6, strA00);
                Calendar calendar7 = (Calendar) objClone6;
                calendar7.set(6, 1);
                Object objClone7 = calendar7.clone();
                csz.A0t(objClone7, strA00);
                Calendar calendar8 = (Calendar) objClone7;
                calendar8.add(1, -1);
                long timeInMillis = calendar2.getTimeInMillis();
                long timeInMillis2 = calendar3.getTimeInMillis();
                long timeInMillis3 = calendar4.getTimeInMillis();
                long timeInMillis4 = calendar5.getTimeInMillis();
                long timeInMillis5 = calendar6.getTimeInMillis();
                long timeInMillis6 = calendar7.getTimeInMillis();
                long timeInMillis7 = calendar8.getTimeInMillis();
                ArrayList arrayListA0z2 = 001.A0z();
                boolean z8 = false;
                String str3 = null;
                for (MetaAiThreadingChat.MetaAiThreadingChatItem metaAiThreadingChatItem : list) {
                    if (metaAiThreadingChatItem.A06) {
                        if (!z8) {
                            arrayListA0z2.add(new J09(2132018809, (String) null));
                            z8 = true;
                        }
                        arrayListA0z2.add(metaAiThreadingChatItem);
                    } else {
                        long j = metaAiThreadingChatItem.A00;
                        if (j >= timeInMillis) {
                            num = 0Rv.A00;
                        } else if (j >= timeInMillis2) {
                            num = 0Rv.A01;
                        } else if (j >= timeInMillis3) {
                            num = 0Rv.A0C;
                        } else if (j >= timeInMillis4) {
                            num = 0Rv.A0N;
                        } else if (j >= timeInMillis5) {
                            num = 0Rv.A0Y;
                        } else {
                            if (j >= timeInMillis6) {
                                Calendar calendar9 = Calendar.getInstance();
                                calendar9.setTimeInMillis(j);
                                String displayName = calendar9.getDisplayName(2, 2, Fv8.A14());
                                if (displayName == null) {
                                    displayName = "";
                                }
                                j09 = new J09(0, displayName);
                            } else {
                                num = j >= timeInMillis7 ? 0Rv.A0j : 0Rv.A0u;
                            }
                            str = ((JKB) j09).A00;
                            if (!csz.areEqual(str, str3)) {
                                arrayListA0z2.add(j09);
                                str3 = str;
                            }
                            arrayListA0z2.add(metaAiThreadingChatItem);
                        }
                        switch (num.intValue()) {
                            case 0:
                                i = 2132018812;
                                break;
                            case TonePalette.NEUTRAL /* 1 */:
                                i = 2132018813;
                                break;
                            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                                i = 2132018811;
                                break;
                            case 3:
                                i = 2132018806;
                                break;
                            case 4:
                                i = 2132018810;
                                break;
                            case 5:
                                i = 2132018807;
                                break;
                            default:
                                i = 2132018808;
                                break;
                        }
                        j09 = new J09(i, (String) null);
                        str = ((JKB) j09).A00;
                        if (!csz.areEqual(str, str3)) {
                            arrayListA0z2.add(j09);
                            str3 = str;
                        }
                        arrayListA0z2.add(metaAiThreadingChatItem);
                    }
                }
                IrZ irZ = new IrZ();
                irZ.A00 = arrayListA0z2;
                irZ.A01 = z7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return irZ;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                boolean z9 = this.A01;
                1HI r3 = 1HI.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw 18k.A0i();
                    }
                    04M.A01(obj);
                    return obj;
                }
                04M.A01(obj);
                HomebaseDashboardViewModel homebaseDashboardViewModelA02 = WIn.A02((WIn) this.A03);
                GCA gca = ((WuO) this.A02).A00;
                this.A01 = z9;
                this.A00 = 1;
                Object objAQi = 1G9.A02(1Eu.A00, new Hfj(gca, homebaseDashboardViewModelA02, (5Bx) null, 1, z9), ViewModelKt.getViewModelScope(homebaseDashboardViewModelA02)).AQi(this);
                return objAQi == r3 ? r3 : objAQi;
            default:
                1HI r6 = 1HI.A02;
                try {
                    if (this.A00 != 0) {
                        objA0d = Dhg.A0d(obj, obj);
                    } else {
                        04M.A01(obj);
                        boolean z10 = this.A01;
                        Hvr hvr = (Hvr) this.A03;
                        if (z10) {
                            MomentRepositoryImpl momentRepositoryImpl = (MomentRepositoryImpl) 19I.A0F(hvr.A02);
                            String str4 = hvr.A06;
                            this.A00 = 1;
                            objA0d = momentRepositoryImpl.A0J(str4, this);
                            if (objA0d == r6) {
                                return r6;
                            }
                        } else {
                            MomentRepositoryImpl momentRepositoryImpl2 = (MomentRepositoryImpl) 19I.A0F(hvr.A02);
                            String str5 = hvr.A06;
                            String str6 = ((MomentParticipant) this.A02).A01;
                            this.A00 = 2;
                            objA0d = momentRepositoryImpl2.A0A(str5, str6, this);
                            if (objA0d == r6) {
                                return r6;
                            }
                        }
                    }
                    Hvr hvr2 = (Hvr) this.A03;
                    boolean z11 = this.A01;
                    MomentParticipant momentParticipant = (MomentParticipant) this.A02;
                    if (!(objA0d instanceof 04K)) {
                        Yoq yoq3 = hvr2.A09;
                        do {
                            value4 = yoq3.getValue();
                            arrayListA0z = 001.A0z();
                            for (Object obj3 : (List) value4) {
                                ANS.A1I(((MomentParticipant) obj3).A01, momentParticipant.A01, obj3, arrayListA0z);
                            }
                        } while (!yoq3.AYl(value4, arrayListA0z));
                        Yoq yoq4 = hvr2.A0A;
                        do {
                            value5 = yoq4.getValue();
                        } while (!yoq4.AYl(value5, 1F8.A03(momentParticipant.A01, (Set) value5)));
                        if (z11) {
                            Dhi.A1G(true, hvr2.A0B);
                            B7e.A07(new B7g((Long) null, hvr2.A04, 18m.A0b(), (Long) null, (Long) null, (Long) null, (Long) null, hvr2.A06, 001.A0a(), hvr2.A05), HqC.A0g(hvr2.A03), hvr2.A07, 37L, hvr2.A00);
                        } else {
                            HqC.A0g(hvr2.A03).A0C(new B7g((Long) null, hvr2.A04, 18m.A0b(), (Long) null, (Long) null, (Long) null, (Long) null, hvr2.A06, 001.A0a(), hvr2.A05), hvr2.A07, hvr2.A00, 1L);
                        }
                    }
                    Throwable thA01 = 04J.A00(objA0d);
                    if (thA01 != null) {
                        String str7 = momentParticipant.A01;
                        7Br.A1W("Failed to remove participant ", str7, thA01, "MomentVisibilityVM");
                        Yoq yoq5 = hvr2.A0A;
                        do {
                            value3 = yoq5.getValue();
                        } while (!yoq5.AYl(value3, 1F8.A03(str7, (Set) value3)));
                        hvr2.A08.G16(Unit.INSTANCE);
                    }
                    break;
                } catch (Exception e) {
                    String str8 = ((MomentParticipant) this.A02).A01;
                    7Br.A1W("Failed to remove participant ", str8, e, "MomentVisibilityVM");
                    Hvr hvr3 = (Hvr) this.A03;
                    Yoq yoq6 = hvr3.A0A;
                    do {
                        value2 = yoq6.getValue();
                    } while (!yoq6.AYl(value2, 1F8.A03(str8, (Set) value2)));
                    hvr3.A08.G16(Unit.INSTANCE);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kep(WIn wIn, WuO wuO, 5Bx r4) {
        super(2, r4);
        this.$t = 2;
        this.A03 = wIn;
        this.A02 = wuO;
    }
}
