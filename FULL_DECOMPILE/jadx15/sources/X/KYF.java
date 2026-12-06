package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingTeeHandshakeHandler;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KYF implements 655 {
    public final /* synthetic */ AdvancedSafeBrowsingUrlSyncHandler A00;
    public final /* synthetic */ InterfaceC0694Ko7 A01;
    public final /* synthetic */ Object A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ 1G5 A05;

    public KYF(AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler, InterfaceC0694Ko7 interfaceC0694Ko7, Object obj, String str, String str2, 1G5 r6) {
        this.A00 = advancedSafeBrowsingUrlSyncHandler;
        this.A03 = str;
        this.A04 = str2;
        this.A02 = obj;
        this.A01 = interfaceC0694Ko7;
        this.A05 = r6;
    }

    public void Edf(Throwable th) {
        csz.A0n(th);
        AdvancedSafeBrowsingUrlSyncHandler.A07(this.A00, this.A01, 002.A0N("LookupUrlSafetyFromTeeQuery graphql failed with error: ", th));
    }

    /* JADX WARN: Code duplicated, block: B:108:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0078 A[PHI: r9
      0x0078: PHI (r9v1 X.L4w) = (r9v0 X.L4w), (r9v2 X.L4w), (r9v2 X.L4w) binds: [B:17:0x004e, B:19:0x0054, B:21:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x0111  */
    /* JADX WARN: Code duplicated, block: B:68:0x0134  */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0170  */
    /* JADX WARN: Code duplicated, block: B:80:0x017a A[PHI: r14
      0x017a: PHI (r14v4 java.lang.String) = (r14v1 java.lang.String), (r14v5 java.lang.String) binds: [B:91:0x01b5, B:79:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0180  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b8 A[PHI: r14
      0x01b8: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:91:0x01b5, B:81:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x01ba  */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        InterfaceC1555L4w interfaceC1555L4wDEa;
        ArrayList arrayListA0z;
        ImmutableList immutableListDOv;
        boolean zA1Y;
        InterfaceC1364Kyx interfaceC1364Kyx;
        KQN kqn;
        String strCTk;
        String strDEc;
        ImmutableList immutableListA00;
        L62 l62C7n;
        L62 l62C7n2;
        int iOrdinal;
        String str;
        String strDEZ;
        ArrayList arrayListA0z2;
        String strDEb;
        8Ya r2;
        ImmutableList immutableListDOv2;
        L62 l62C7n3;
        InterfaceC1361Kyu interfaceC1361KyuCv1;
        L62 l62C7n4;
        ImmutableList immutableListDOv3;
        63B r20 = (63B) obj;
        AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = this.A00;
        if (r20 != null) {
            String str2 = this.A03;
            String str3 = this.A04;
            Object obj2 = this.A02;
            InterfaceC0694Ko7 interfaceC0694Ko7 = this.A01;
            JLZ jlz = (JLZ) this.A05.element;
            InterfaceC1364Kyx interfaceC1364Kyx2 = (InterfaceC1364Kyx) r20.Cue();
            JFO jfoCuz = null;
            if (interfaceC1364Kyx2 != null && (l62C7n4 = interfaceC1364Kyx2.C7n()) != null) {
                interfaceC1555L4wDEa = l62C7n4.DEa();
                if (interfaceC1555L4wDEa != null && (immutableListDOv3 = interfaceC1555L4wDEa.DOv()) != null) {
                    arrayListA0z = 001.A0z();
                    Iterator it = immutableListDOv3.iterator();
                    while (it.hasNext()) {
                        arrayListA0z.add(((InterfaceC1362Kyv) it.next()).APA());
                    }
                }
                advancedSafeBrowsingUrlSyncHandler.A0B();
                zA1Y = 18k.A1Y(1B2.A06(), 72340735463332838L);
                if (interfaceC1364Kyx2 != null) {
                    jfoCuz = interfaceC1361KyuCv1.Cuz();
                }
                if (!zA1Y) {
                    if (jfoCuz != null) {
                        iOrdinal = jfoCuz.ordinal();
                        if (iOrdinal != 4) {
                            if (iOrdinal == 1) {
                                if (arrayListA0z != null) {
                                }
                                str = "CLIENT_RULESET_OUTDATED with null or empty upsertRulesets, so terminating server lookup";
                            } else if (iOrdinal != 2) {
                                str = "SERVER_NO_DATA terminating server lookup";
                            } else if (iOrdinal == 3) {
                                str = "SERVER_NO_RULESET terminating server lookup";
                            }
                        } else if (zA1Y) {
                            7Yc r3 = advancedSafeBrowsingUrlSyncHandler.A06;
                            r3.A01("process_tee_handshake_data");
                            strDEZ = null;
                            if (interfaceC1555L4wDEa != null) {
                                arrayListA0z2 = null;
                            } else {
                                arrayListA0z2 = null;
                            }
                            FbUserSession fbUserSession = advancedSafeBrowsingUrlSyncHandler.A01;
                            AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler = new AdvancedSafeBrowsingTeeHandshakeHandler(fbUserSession);
                            J6C j6c = new J6C(7Bs.A0S(fbUserSession));
                            advancedSafeBrowsingUrlSyncHandler.A00++;
                            String strA0f = 18l.A0f();
                            r3.A03("process_handshake_response_trace_id", strA0f);
                            if (interfaceC1555L4wDEa != null) {
                                strDEb = interfaceC1555L4wDEa.DEb();
                                strDEZ = interfaceC1555L4wDEa.DEZ();
                            } else {
                                strDEb = null;
                            }
                            r2 = advancedSafeBrowsingTeeHandshakeHandler.A0E(j6c, strDEb, strDEZ, str2, strA0f, arrayListA0z2, ((Hru) advancedSafeBrowsingUrlSyncHandler).A00.nowNanos() / 1000000000);
                            if (r2 != null) {
                                19I.A0I(((Hru) advancedSafeBrowsingUrlSyncHandler).A01, new Hrb(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3), r2);
                                return;
                            }
                            str = "Failed to update TEE DB for outdated rulesets";
                        } else {
                            str = "TEE_INSTANCE_UNAVAILABLE but secure channel is not enabled";
                        }
                        AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str);
                        return;
                    }
                    advancedSafeBrowsingUrlSyncHandler.A0B();
                    AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler).A00(new KQM(kqn, advancedSafeBrowsingUrlSyncHandler), immutableListA00);
                    return;
                }
                if (jfoCuz != null) {
                    advancedSafeBrowsingUrlSyncHandler.A06.A01(0SF.A0b("receive_error_", 4HW.A15(jfoCuz.toString())));
                    iOrdinal = jfoCuz.ordinal();
                    if (iOrdinal != 4) {
                        if (iOrdinal == 1) {
                            if (arrayListA0z != null) {
                            }
                            str = "CLIENT_RULESET_OUTDATED with null or empty upsertRulesets, so terminating server lookup";
                        } else if (iOrdinal != 2) {
                            str = "SERVER_NO_DATA terminating server lookup";
                        } else if (iOrdinal == 3) {
                            str = "SERVER_NO_RULESET terminating server lookup";
                        }
                    } else if (zA1Y) {
                        str = "TEE_INSTANCE_UNAVAILABLE but secure channel is not enabled";
                    } else {
                        7Yc r4 = advancedSafeBrowsingUrlSyncHandler.A06;
                        r4.A01("process_tee_handshake_data");
                        strDEZ = null;
                        if (interfaceC1555L4wDEa != null) {
                            arrayListA0z2 = null;
                        } else {
                            arrayListA0z2 = null;
                        }
                        FbUserSession fbUserSession2 = advancedSafeBrowsingUrlSyncHandler.A01;
                        AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler2 = new AdvancedSafeBrowsingTeeHandshakeHandler(fbUserSession2);
                        J6C j6c2 = new J6C(7Bs.A0S(fbUserSession2));
                        advancedSafeBrowsingUrlSyncHandler.A00++;
                        String strA0f2 = 18l.A0f();
                        r4.A03("process_handshake_response_trace_id", strA0f2);
                        if (interfaceC1555L4wDEa != null) {
                            strDEb = interfaceC1555L4wDEa.DEb();
                            strDEZ = interfaceC1555L4wDEa.DEZ();
                        } else {
                            strDEb = null;
                        }
                        r2 = advancedSafeBrowsingTeeHandshakeHandler2.A0E(j6c2, strDEb, strDEZ, str2, strA0f2, arrayListA0z2, ((Hru) advancedSafeBrowsingUrlSyncHandler).A00.nowNanos() / 1000000000);
                        if (r2 != null) {
                            19I.A0I(((Hru) advancedSafeBrowsingUrlSyncHandler).A01, new Hrb(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3), r2);
                            return;
                        }
                        str = "Failed to update TEE DB for outdated rulesets";
                    }
                    AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str);
                    return;
                }
                advancedSafeBrowsingUrlSyncHandler.A0B();
                AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler).A00(new KQM(kqn, advancedSafeBrowsingUrlSyncHandler), immutableListA00);
                return;
                advancedSafeBrowsingUrlSyncHandler.A06.A01("start_handling_lookup_response");
                JVa jVaA00 = AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler);
                interfaceC1364Kyx = (InterfaceC1364Kyx) r20.Cue();
                kqn = null;
                if (interfaceC1364Kyx != null) {
                    strCTk = null;
                    if (interfaceC1364Kyx == null) {
                        l62C7n = interfaceC1364Kyx.C7n();
                        if (l62C7n != null) {
                            strDEc = l62C7n.DEc();
                        }
                    }
                    Jkc jkc = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
                    csz.A0q(obj2, 0);
                    J6C j6c3 = jVaA00.A02;
                    Hqd hqdA00 = Hqd.A00(jkc, 116);
                    5He r1 = 18k.A0a(j6c3, 0);
                    MailboxFutureImpl mailboxFutureImplA05 = 390.A05(r1, hqdA00);
                    18m.A15(mailboxFutureImplA05, r1, new KSS(j6c3, mailboxFutureImplA05, obj2, strDEc, strCTk, 2), false);
                    if (arrayListA0z != null) {
                    }
                }
                strCTk = null;
                if (interfaceC1364Kyx == null) {
                    l62C7n = interfaceC1364Kyx.C7n();
                    if (l62C7n != null) {
                        strDEc = l62C7n.DEc();
                    }
                }
                Jkc jkc2 = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
                csz.A0q(obj2, 0);
                J6C j6c4 = jVaA00.A02;
                Hqd hqdA01 = Hqd.A00(jkc2, 116);
                5He r5 = 18k.A0a(j6c4, 0);
                MailboxFutureImpl mailboxFutureImplA06 = 390.A05(r5, hqdA01);
                18m.A15(mailboxFutureImplA06, r5, new KSS(j6c4, mailboxFutureImplA06, obj2, strDEc, strCTk, 2), false);
                if (arrayListA0z != null) {
                }
                strDEc = null;
                Jkc jkc3 = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
                csz.A0q(obj2, 0);
                J6C j6c5 = jVaA00.A02;
                Hqd hqdA02 = Hqd.A00(jkc3, 116);
                5He r6 = 18k.A0a(j6c5, 0);
                MailboxFutureImpl mailboxFutureImplA07 = 390.A05(r6, hqdA02);
                18m.A15(mailboxFutureImplA07, r6, new KSS(j6c5, mailboxFutureImplA07, obj2, strDEc, strCTk, 2), false);
                if (arrayListA0z != null) {
                }
            }
            interfaceC1555L4wDEa = null;
            if (interfaceC1364Kyx2 == null) {
                arrayListA0z = null;
            }
            advancedSafeBrowsingUrlSyncHandler.A0B();
            zA1Y = 18k.A1Y(1B2.A06(), 72340735463332838L);
            if (interfaceC1364Kyx2 != null && (l62C7n3 = interfaceC1364Kyx2.C7n()) != null && (interfaceC1361KyuCv1 = l62C7n3.Cv1()) != null) {
                jfoCuz = interfaceC1361KyuCv1.Cuz();
            }
            if (!zA1Y) {
                if (jfoCuz != null) {
                    iOrdinal = jfoCuz.ordinal();
                    if (iOrdinal != 4) {
                        if (iOrdinal == 1) {
                            if (arrayListA0z != null) {
                            }
                            str = "CLIENT_RULESET_OUTDATED with null or empty upsertRulesets, so terminating server lookup";
                        } else if (iOrdinal != 2) {
                            str = "SERVER_NO_DATA terminating server lookup";
                        } else if (iOrdinal == 3) {
                            str = "SERVER_NO_RULESET terminating server lookup";
                        }
                    } else if (zA1Y) {
                        str = "TEE_INSTANCE_UNAVAILABLE but secure channel is not enabled";
                    } else {
                        7Yc r7 = advancedSafeBrowsingUrlSyncHandler.A06;
                        r7.A01("process_tee_handshake_data");
                        strDEZ = null;
                        if (interfaceC1555L4wDEa != null) {
                            arrayListA0z2 = null;
                        } else {
                            arrayListA0z2 = null;
                        }
                        FbUserSession fbUserSession3 = advancedSafeBrowsingUrlSyncHandler.A01;
                        AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler3 = new AdvancedSafeBrowsingTeeHandshakeHandler(fbUserSession3);
                        J6C j6c6 = new J6C(7Bs.A0S(fbUserSession3));
                        advancedSafeBrowsingUrlSyncHandler.A00++;
                        String strA0f3 = 18l.A0f();
                        r7.A03("process_handshake_response_trace_id", strA0f3);
                        if (interfaceC1555L4wDEa != null) {
                            strDEb = interfaceC1555L4wDEa.DEb();
                            strDEZ = interfaceC1555L4wDEa.DEZ();
                        } else {
                            strDEb = null;
                        }
                        r2 = advancedSafeBrowsingTeeHandshakeHandler3.A0E(j6c6, strDEb, strDEZ, str2, strA0f3, arrayListA0z2, ((Hru) advancedSafeBrowsingUrlSyncHandler).A00.nowNanos() / 1000000000);
                        if (r2 != null) {
                            19I.A0I(((Hru) advancedSafeBrowsingUrlSyncHandler).A01, new Hrb(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3), r2);
                            return;
                        }
                        str = "Failed to update TEE DB for outdated rulesets";
                    }
                    AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str);
                    return;
                }
                advancedSafeBrowsingUrlSyncHandler.A0B();
                AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler).A00(new KQM(kqn, advancedSafeBrowsingUrlSyncHandler), immutableListA00);
                return;
            }
            if (jfoCuz != null) {
                advancedSafeBrowsingUrlSyncHandler.A06.A01(0SF.A0b("receive_error_", 4HW.A15(jfoCuz.toString())));
                iOrdinal = jfoCuz.ordinal();
                if (iOrdinal != 4) {
                    if (iOrdinal == 1) {
                        if (iOrdinal != 2) {
                            str = "SERVER_NO_DATA terminating server lookup";
                        } else if (iOrdinal == 3) {
                            str = "SERVER_NO_RULESET terminating server lookup";
                        }
                    } else if (arrayListA0z != null || arrayListA0z.isEmpty()) {
                        str = "CLIENT_RULESET_OUTDATED with null or empty upsertRulesets, so terminating server lookup";
                    } else {
                        advancedSafeBrowsingUrlSyncHandler.A00++;
                        if (!zA1Y || interfaceC1555L4wDEa == null) {
                            immutableListA00 = 8zc.A00(arrayListA0z);
                            advancedSafeBrowsingUrlSyncHandler.A06.A01("start_outdated_ruleset_storing");
                            kqn = new KQN(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3);
                            if (immutableListA00 == null || immutableListA00.isEmpty()) {
                                kqn.F2M(false);
                                return;
                            }
                        }
                        7Yc r8 = advancedSafeBrowsingUrlSyncHandler.A06;
                        r8.A01("process_tee_handshake_data");
                        strDEZ = null;
                        if (interfaceC1555L4wDEa != null || (immutableListDOv2 = interfaceC1555L4wDEa.DOv()) == null) {
                            arrayListA0z2 = null;
                        } else {
                            arrayListA0z2 = 001.A0z();
                            Iterator it2 = immutableListDOv2.iterator();
                            while (it2.hasNext()) {
                                arrayListA0z2.add(((InterfaceC1362Kyv) it2.next()).APA());
                            }
                        }
                        FbUserSession fbUserSession4 = advancedSafeBrowsingUrlSyncHandler.A01;
                        AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler4 = new AdvancedSafeBrowsingTeeHandshakeHandler(fbUserSession4);
                        J6C j6c7 = new J6C(7Bs.A0S(fbUserSession4));
                        advancedSafeBrowsingUrlSyncHandler.A00++;
                        String strA0f4 = 18l.A0f();
                        r8.A03("process_handshake_response_trace_id", strA0f4);
                        if (interfaceC1555L4wDEa != null) {
                            strDEb = interfaceC1555L4wDEa.DEb();
                            strDEZ = interfaceC1555L4wDEa.DEZ();
                        } else {
                            strDEb = null;
                        }
                        r2 = advancedSafeBrowsingTeeHandshakeHandler4.A0E(j6c7, strDEb, strDEZ, str2, strA0f4, arrayListA0z2, ((Hru) advancedSafeBrowsingUrlSyncHandler).A00.nowNanos() / 1000000000);
                        if (r2 != null) {
                            19I.A0I(((Hru) advancedSafeBrowsingUrlSyncHandler).A01, new Hrb(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3), r2);
                            return;
                        }
                        str = "Failed to update TEE DB for outdated rulesets";
                    }
                } else if (zA1Y) {
                    str = "TEE_INSTANCE_UNAVAILABLE but secure channel is not enabled";
                } else {
                    7Yc r9 = advancedSafeBrowsingUrlSyncHandler.A06;
                    r9.A01("process_tee_handshake_data");
                    strDEZ = null;
                    if (interfaceC1555L4wDEa != null) {
                        arrayListA0z2 = null;
                    } else {
                        arrayListA0z2 = null;
                    }
                    FbUserSession fbUserSession5 = advancedSafeBrowsingUrlSyncHandler.A01;
                    AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler5 = new AdvancedSafeBrowsingTeeHandshakeHandler(fbUserSession5);
                    J6C j6c8 = new J6C(7Bs.A0S(fbUserSession5));
                    advancedSafeBrowsingUrlSyncHandler.A00++;
                    String strA0f5 = 18l.A0f();
                    r9.A03("process_handshake_response_trace_id", strA0f5);
                    if (interfaceC1555L4wDEa != null) {
                        strDEb = interfaceC1555L4wDEa.DEb();
                        strDEZ = interfaceC1555L4wDEa.DEZ();
                    } else {
                        strDEb = null;
                    }
                    r2 = advancedSafeBrowsingTeeHandshakeHandler5.A0E(j6c8, strDEb, strDEZ, str2, strA0f5, arrayListA0z2, ((Hru) advancedSafeBrowsingUrlSyncHandler).A00.nowNanos() / 1000000000);
                    if (r2 != null) {
                        19I.A0I(((Hru) advancedSafeBrowsingUrlSyncHandler).A01, new Hrb(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3), r2);
                        return;
                    }
                    str = "Failed to update TEE DB for outdated rulesets";
                }
                AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str);
                return;
            }
            advancedSafeBrowsingUrlSyncHandler.A0B();
            AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler).A00(new KQM(kqn, advancedSafeBrowsingUrlSyncHandler), immutableListA00);
            return;
            advancedSafeBrowsingUrlSyncHandler.A06.A01("start_handling_lookup_response");
            JVa jVaA01 = AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler);
            interfaceC1364Kyx = (InterfaceC1364Kyx) r20.Cue();
            kqn = null;
            if (interfaceC1364Kyx != null || (l62C7n2 = interfaceC1364Kyx.C7n()) == null) {
                strCTk = null;
                if (interfaceC1364Kyx == null) {
                    strDEc = null;
                }
                Jkc jkc4 = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
                csz.A0q(obj2, 0);
                J6C j6c9 = jVaA01.A02;
                Hqd hqdA03 = Hqd.A00(jkc4, 116);
                5He r10 = 18k.A0a(j6c9, 0);
                MailboxFutureImpl mailboxFutureImplA08 = 390.A05(r10, hqdA03);
                18m.A15(mailboxFutureImplA08, r10, new KSS(j6c9, mailboxFutureImplA08, obj2, strDEc, strCTk, 2), false);
                if (arrayListA0z != null || (immutableListA00 = 8zc.A00(arrayListA0z)) == null || immutableListA00.isEmpty()) {
                    return;
                }
                advancedSafeBrowsingUrlSyncHandler.A0B();
                AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler).A00(new KQM(kqn, advancedSafeBrowsingUrlSyncHandler), immutableListA00);
                return;
            }
            strCTk = l62C7n2.CTk();
            l62C7n = interfaceC1364Kyx.C7n();
            if (l62C7n != null) {
                strDEc = l62C7n.DEc();
            } else {
                strDEc = null;
            }
            Jkc jkc5 = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
            csz.A0q(obj2, 0);
            J6C j6c10 = jVaA01.A02;
            Hqd hqdA04 = Hqd.A00(jkc5, 116);
            5He r11 = 18k.A0a(j6c10, 0);
            MailboxFutureImpl mailboxFutureImplA09 = 390.A05(r11, hqdA04);
            18m.A15(mailboxFutureImplA09, r11, new KSS(j6c10, mailboxFutureImplA09, obj2, strDEc, strCTk, 2), false);
            if (arrayListA0z != null) {
            }
            L62 l62C7n5 = interfaceC1364Kyx2.C7n();
            if (l62C7n5 == null || (immutableListDOv = l62C7n5.DOv()) == null) {
                arrayListA0z = null;
            } else {
                arrayListA0z = 001.A0z();
                Iterator it3 = immutableListDOv.iterator();
                while (it3.hasNext()) {
                    arrayListA0z.add(((InterfaceC1363Kyw) it3.next()).APA());
                }
            }
            advancedSafeBrowsingUrlSyncHandler.A0B();
            zA1Y = 18k.A1Y(1B2.A06(), 72340735463332838L);
            if (interfaceC1364Kyx2 != null) {
                jfoCuz = interfaceC1361KyuCv1.Cuz();
            }
            if (!zA1Y) {
                if (jfoCuz != null) {
                    iOrdinal = jfoCuz.ordinal();
                    if (iOrdinal != 4) {
                        if (iOrdinal == 1) {
                            if (arrayListA0z != null) {
                            }
                            str = "CLIENT_RULESET_OUTDATED with null or empty upsertRulesets, so terminating server lookup";
                        } else if (iOrdinal != 2) {
                            str = "SERVER_NO_DATA terminating server lookup";
                        } else if (iOrdinal == 3) {
                            str = "SERVER_NO_RULESET terminating server lookup";
                        }
                    } else if (zA1Y) {
                        str = "TEE_INSTANCE_UNAVAILABLE but secure channel is not enabled";
                    } else {
                        7Yc r12 = advancedSafeBrowsingUrlSyncHandler.A06;
                        r12.A01("process_tee_handshake_data");
                        strDEZ = null;
                        if (interfaceC1555L4wDEa != null) {
                            arrayListA0z2 = null;
                        } else {
                            arrayListA0z2 = null;
                        }
                        FbUserSession fbUserSession6 = advancedSafeBrowsingUrlSyncHandler.A01;
                        AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler6 = new AdvancedSafeBrowsingTeeHandshakeHandler(fbUserSession6);
                        J6C j6c11 = new J6C(7Bs.A0S(fbUserSession6));
                        advancedSafeBrowsingUrlSyncHandler.A00++;
                        String strA0f6 = 18l.A0f();
                        r12.A03("process_handshake_response_trace_id", strA0f6);
                        if (interfaceC1555L4wDEa != null) {
                            strDEb = interfaceC1555L4wDEa.DEb();
                            strDEZ = interfaceC1555L4wDEa.DEZ();
                        } else {
                            strDEb = null;
                        }
                        r2 = advancedSafeBrowsingTeeHandshakeHandler6.A0E(j6c11, strDEb, strDEZ, str2, strA0f6, arrayListA0z2, ((Hru) advancedSafeBrowsingUrlSyncHandler).A00.nowNanos() / 1000000000);
                        if (r2 != null) {
                            19I.A0I(((Hru) advancedSafeBrowsingUrlSyncHandler).A01, new Hrb(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3), r2);
                            return;
                        }
                        str = "Failed to update TEE DB for outdated rulesets";
                    }
                    AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str);
                    return;
                }
                advancedSafeBrowsingUrlSyncHandler.A0B();
                AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler).A00(new KQM(kqn, advancedSafeBrowsingUrlSyncHandler), immutableListA00);
                return;
            }
            if (jfoCuz != null) {
                advancedSafeBrowsingUrlSyncHandler.A06.A01(0SF.A0b("receive_error_", 4HW.A15(jfoCuz.toString())));
                iOrdinal = jfoCuz.ordinal();
                if (iOrdinal != 4) {
                    if (iOrdinal == 1) {
                        if (arrayListA0z != null) {
                        }
                        str = "CLIENT_RULESET_OUTDATED with null or empty upsertRulesets, so terminating server lookup";
                    } else if (iOrdinal != 2) {
                        str = "SERVER_NO_DATA terminating server lookup";
                    } else if (iOrdinal == 3) {
                        str = "SERVER_NO_RULESET terminating server lookup";
                    }
                } else if (zA1Y) {
                    str = "TEE_INSTANCE_UNAVAILABLE but secure channel is not enabled";
                } else {
                    7Yc r13 = advancedSafeBrowsingUrlSyncHandler.A06;
                    r13.A01("process_tee_handshake_data");
                    strDEZ = null;
                    if (interfaceC1555L4wDEa != null) {
                        arrayListA0z2 = null;
                    } else {
                        arrayListA0z2 = null;
                    }
                    FbUserSession fbUserSession7 = advancedSafeBrowsingUrlSyncHandler.A01;
                    AdvancedSafeBrowsingTeeHandshakeHandler advancedSafeBrowsingTeeHandshakeHandler7 = new AdvancedSafeBrowsingTeeHandshakeHandler(fbUserSession7);
                    J6C j6c12 = new J6C(7Bs.A0S(fbUserSession7));
                    advancedSafeBrowsingUrlSyncHandler.A00++;
                    String strA0f7 = 18l.A0f();
                    r13.A03("process_handshake_response_trace_id", strA0f7);
                    if (interfaceC1555L4wDEa != null) {
                        strDEb = interfaceC1555L4wDEa.DEb();
                        strDEZ = interfaceC1555L4wDEa.DEZ();
                    } else {
                        strDEb = null;
                    }
                    r2 = advancedSafeBrowsingTeeHandshakeHandler7.A0E(j6c12, strDEb, strDEZ, str2, strA0f7, arrayListA0z2, ((Hru) advancedSafeBrowsingUrlSyncHandler).A00.nowNanos() / 1000000000);
                    if (r2 != null) {
                        19I.A0I(((Hru) advancedSafeBrowsingUrlSyncHandler).A01, new Hrb(jlz, advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str3), r2);
                        return;
                    }
                    str = "Failed to update TEE DB for outdated rulesets";
                }
                AdvancedSafeBrowsingUrlSyncHandler.A07(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7, str);
                return;
            }
            advancedSafeBrowsingUrlSyncHandler.A0B();
            AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler).A00(new KQM(kqn, advancedSafeBrowsingUrlSyncHandler), immutableListA00);
            return;
            advancedSafeBrowsingUrlSyncHandler.A06.A01("start_handling_lookup_response");
            JVa jVaA02 = AdvancedSafeBrowsingUrlSyncHandler.A00(advancedSafeBrowsingUrlSyncHandler);
            interfaceC1364Kyx = (InterfaceC1364Kyx) r20.Cue();
            kqn = null;
            if (interfaceC1364Kyx != null) {
                strCTk = null;
                if (interfaceC1364Kyx == null) {
                    l62C7n = interfaceC1364Kyx.C7n();
                    if (l62C7n != null) {
                        strDEc = l62C7n.DEc();
                    }
                }
                Jkc jkc6 = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
                csz.A0q(obj2, 0);
                J6C j6c13 = jVaA02.A02;
                Hqd hqdA05 = Hqd.A00(jkc6, 116);
                5He r14 = 18k.A0a(j6c13, 0);
                MailboxFutureImpl mailboxFutureImplA010 = 390.A05(r14, hqdA05);
                18m.A15(mailboxFutureImplA010, r14, new KSS(j6c13, mailboxFutureImplA010, obj2, strDEc, strCTk, 2), false);
                if (arrayListA0z != null) {
                }
            }
            strCTk = null;
            if (interfaceC1364Kyx == null) {
                l62C7n = interfaceC1364Kyx.C7n();
                if (l62C7n != null) {
                    strDEc = l62C7n.DEc();
                }
            }
            Jkc jkc7 = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
            csz.A0q(obj2, 0);
            J6C j6c14 = jVaA02.A02;
            Hqd hqdA06 = Hqd.A00(jkc7, 116);
            5He r15 = 18k.A0a(j6c14, 0);
            MailboxFutureImpl mailboxFutureImplA011 = 390.A05(r15, hqdA06);
            18m.A15(mailboxFutureImplA011, r15, new KSS(j6c14, mailboxFutureImplA011, obj2, strDEc, strCTk, 2), false);
            if (arrayListA0z != null) {
            }
            strDEc = null;
            Jkc jkc8 = new Jkc(advancedSafeBrowsingUrlSyncHandler, interfaceC0694Ko7);
            csz.A0q(obj2, 0);
            J6C j6c15 = jVaA02.A02;
            Hqd hqdA07 = Hqd.A00(jkc8, 116);
            5He r16 = 18k.A0a(j6c15, 0);
            MailboxFutureImpl mailboxFutureImplA012 = 390.A05(r16, hqdA07);
            18m.A15(mailboxFutureImplA012, r16, new KSS(j6c15, mailboxFutureImplA012, obj2, strDEc, strCTk, 2), false);
            if (arrayListA0z != null) {
            }
        }
    }
}
