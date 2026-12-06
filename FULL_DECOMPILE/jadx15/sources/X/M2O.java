package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2O extends 9Sz {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2O(C5292Mlm c5292Mlm) {
        super(true);
        this.$t = 2;
        this.A00 = c5292Mlm;
    }

    public Class A02() {
        return 7tr.class;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    public /* bridge */ /* synthetic */ void A03(VeL veL) {
        Yoq yoq;
        Object objA0x;
        boolean z;
        02y r1;
        String str;
        Yoq yoq2;
        switch (this.$t) {
            case 0:
                7tr r7 = (7tr) veL;
                csz.A0q(r7, 0);
                7u1 r2 = r7.A01;
                if (r2 == 7u1.A07) {
                    ((AtomicBoolean) this.A00).set(true);
                } else if (r2.A00()) {
                    ((AtomicBoolean) this.A00).set(false);
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                csz.A0n(veL);
                C6614NOl.A04((2Vu) this.A00, veL, 28);
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                7tr r8 = (7tr) veL;
                csz.A0n(r8);
                int iOrdinal = r8.A01.ordinal();
                if (iOrdinal == 2) {
                    C5292Mlm c5292Mlm = (C5292Mlm) this.A00;
                    if (c5292Mlm.A0J.getValue() == EnumC4095MBp.LOADING) {
                        String str2 = c5292Mlm.A09;
                        int i = c5292Mlm.A01;
                        PlayerOrigin playerOrigin = c5292Mlm.A07;
                        NotesMusicGrootComponent.Companion.A04(playerOrigin, str2, i);
                        NotesMusicGrootComponent.Companion.A02(c5292Mlm.A06, playerOrigin, (Integer) null, str2);
                    }
                } else {
                    if (iOrdinal == 4) {
                        yoq = ((C5292Mlm) this.A00).A0J;
                        if (yoq.getValue() == EnumC4095MBp.LOADING) {
                            objA0x = EnumC4095MBp.PLAYING;
                        }
                    } else if (iOrdinal == 7) {
                        C5292Mlm c5292Mlm2 = (C5292Mlm) this.A00;
                        if (c5292Mlm2.A0J.getValue() == EnumC4095MBp.PLAYING) {
                            c5292Mlm2.A04();
                            Dhh.A1I(c5292Mlm2.A0J, EnumC4095MBp.PAUSED);
                            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = c5292Mlm2.A05;
                            if (statusElementModel$StatusAudioElementModel != null) {
                                C5292Mlm.A03(c5292Mlm2, statusElementModel$StatusAudioElementModel);
                            }
                        }
                    } else if (iOrdinal == 10) {
                        C5292Mlm c5292Mlm3 = (C5292Mlm) this.A00;
                        Yoq yoq3 = c5292Mlm3.A0J;
                        Object value = yoq3.getValue();
                        EnumC4095MBp enumC4095MBp = EnumC4095MBp.LOADING;
                        if (value != enumC4095MBp) {
                            z = yoq3.getValue() == EnumC4095MBp.PLAYING;
                        }
                        02y r3 = c5292Mlm3.A0A;
                        if (r3 != null && c5292Mlm3.A0J.getValue() == enumC4095MBp && csz.areEqual(c5292Mlm3.A0C, r3) && c5292Mlm3.A0B != null) {
                            C5066MgM.A00.A00((String) r3.first);
                            c5292Mlm3.A0U = true;
                            c5292Mlm3.A0C = c5292Mlm3.A0B;
                            c5292Mlm3.A0W = true;
                            C5292Mlm.A02(c5292Mlm3);
                        } else if (c5292Mlm3.A0R && !c5292Mlm3.A0S && c5292Mlm3.A0J.getValue() == enumC4095MBp && (r1 = c5292Mlm3.A0C) != null && r1.equals(c5292Mlm3.A0B)) {
                            c5292Mlm3.A0S = true;
                            c5292Mlm3.A0V = true;
                            Object objA0f = Dhh.A0f(c5292Mlm3.A0E, true);
                            C5292Mlm.A02(c5292Mlm3);
                            Yoq yoq4 = c5292Mlm3.A0I;
                            Dhg.A1K(yoq4, objA0f, AbstractC1600L6t.A0x(001.A00(yoq4.getValue())));
                        } else {
                            C5292Mlm.A02(c5292Mlm3);
                            if (z) {
                                yoq = c5292Mlm3.A0G;
                                objA0x = AbstractC1600L6t.A0x(001.A00(yoq.getValue()));
                            }
                        }
                    } else if (iOrdinal == 9) {
                        C5292Mlm.A02((C5292Mlm) this.A00);
                    }
                    Dhh.A1I(yoq, objA0x);
                }
                break;
            default:
                7tr r9 = (7tr) veL;
                csz.A0q(r9, 0);
                int iOrdinal2 = r9.A01.ordinal();
                if (iOrdinal2 != 2) {
                    if (iOrdinal2 == 4) {
                        MMI mmi = (MMI) this.A00;
                        Dhh.A1I(mmi.A0C, EnumC4096MBq.PLAYING);
                        C5326MmW c5326MmW = mmi.A05;
                        if (c5326MmW != null) {
                            if (!c5326MmW.A02) {
                                c5326MmW.A03 = true;
                            } else if (!c5326MmW.A00) {
                                c5326MmW.A00 = true;
                                c5326MmW.A0C("music_playback_started");
                            }
                        }
                    } else {
                        if (iOrdinal2 != 7) {
                            if (iOrdinal2 == 10) {
                                yoq2 = ((MMI) this.A00).A0C;
                            } else if (iOrdinal2 == 9) {
                                MMI mmi2 = (MMI) this.A00;
                                Dhh.A1I(mmi2.A0C, EnumC4096MBq.STOPPED);
                                Function0 function0 = mmi2.A0B;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                            }
                            break;
                        } else {
                            yoq2 = ((MMI) this.A00).A0C;
                            if (yoq2.getValue() == EnumC4096MBq.PAUSED) {
                            }
                        }
                        Dhh.A1I(yoq2, EnumC4096MBq.STOPPED);
                    }
                    break;
                } else {
                    MMI mmi3 = (MMI) this.A00;
                    if (mmi3.A0C.getValue() != EnumC4096MBq.PAUSED && (str = mmi3.A09) != null) {
                        Tk1.A07.A07(mmi3.A06, 0, str);
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M2O(Object obj, int i) {
        super(false);
        this.$t = i;
        this.A00 = obj;
    }
}
