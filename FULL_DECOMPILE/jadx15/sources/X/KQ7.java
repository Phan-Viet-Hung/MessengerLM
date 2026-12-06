package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.plugins.core.threadsettingsclickhandler.showgroupmembers.ThreadSettingsSeeGroupMembersGroupClickHandler;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQ7 implements InterfaceC0805Kpv {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public KQ7(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = obj4;
        this.A03 = obj3;
    }

    public static ThreadSettingsSeeGroupMembersGroupClickHandler A00(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC0753Kp4 interfaceC0753Kp4) {
        18m.A1A(fbUserSession, threadKey, interfaceC0753Kp4);
        ThreadSettingsSeeGroupMembersGroupClickHandler threadSettingsSeeGroupMembersGroupClickHandler = new ThreadSettingsSeeGroupMembersGroupClickHandler();
        threadSettingsSeeGroupMembersGroupClickHandler.A00 = fbUserSession;
        threadSettingsSeeGroupMembersGroupClickHandler.A02 = threadKey;
        threadSettingsSeeGroupMembersGroupClickHandler.A04 = interfaceC0753Kp4;
        threadSettingsSeeGroupMembersGroupClickHandler.A01 = 19h.A00(99514);
        threadSettingsSeeGroupMembersGroupClickHandler.A03 = (4pq) 195.A02(114691);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsSeeGroupMembersGroupClickHandler;
    }

    public static ThreadSettingsLeaveGroupClickHandler A01(Context context, 0YG r3, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC0752Kp3 interfaceC0752Kp3, InterfaceC0753Kp4 interfaceC0753Kp4) {
        csz.A0n(context);
        Fv8.A1R(threadKey, r3, interfaceC0753Kp4, interfaceC0752Kp3, fbUserSession);
        ThreadSettingsLeaveGroupClickHandler threadSettingsLeaveGroupClickHandler = new ThreadSettingsLeaveGroupClickHandler();
        threadSettingsLeaveGroupClickHandler.A00 = context;
        threadSettingsLeaveGroupClickHandler.A09 = threadKey;
        threadSettingsLeaveGroupClickHandler.A01 = r3;
        threadSettingsLeaveGroupClickHandler.A0B = interfaceC0753Kp4;
        threadSettingsLeaveGroupClickHandler.A0A = interfaceC0752Kp3;
        threadSettingsLeaveGroupClickHandler.A02 = fbUserSession;
        threadSettingsLeaveGroupClickHandler.A05 = 19h.A00(115640);
        threadSettingsLeaveGroupClickHandler.A03 = HqB.A0I(fbUserSession);
        threadSettingsLeaveGroupClickHandler.A08 = 19H.A00(115103);
        threadSettingsLeaveGroupClickHandler.A06 = 19h.A01(context, 115225);
        threadSettingsLeaveGroupClickHandler.A07 = HqB.A0B();
        threadSettingsLeaveGroupClickHandler.A04 = HqB.A0G();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return threadSettingsLeaveGroupClickHandler;
    }

    /* JADX WARN: Code duplicated, block: B:1018:0x1116 A[Catch: Exception -> 0x1120, all -> 0x1126, TRY_ENTER, TryCatch #37 {Exception -> 0x1120, blocks: (B:996:0x10ca, B:998:0x10ce, B:1000:0x10d4, B:1002:0x10da, B:1003:0x10e4, B:1019:0x1119, B:1020:0x111d, B:1018:0x1116, B:1004:0x10e7, B:1006:0x10eb, B:1008:0x10f1, B:1016:0x1107, B:1009:0x10f6, B:1011:0x10fc, B:1014:0x1101), top: B:1395:0x10ca, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:1064:0x11db A[Catch: Exception -> 0x11e0, all -> 0x11e6, TryCatch #9 {Exception -> 0x11e0, blocks: (B:1041:0x1179, B:1043:0x117d, B:1045:0x1183, B:1047:0x1189, B:1048:0x1199, B:1063:0x11d6, B:1065:0x11dd, B:1064:0x11db, B:1049:0x11a2, B:1051:0x11a6, B:1053:0x11ac, B:1061:0x11c2, B:1054:0x11b1, B:1056:0x11b7, B:1059:0x11bc), top: B:1404:0x1179, outer: #33 }] */
    /* JADX WARN: Code duplicated, block: B:1108:0x128e A[Catch: Exception -> 0x1298, all -> 0x129e, TRY_ENTER, TryCatch #17 {Exception -> 0x1298, blocks: (B:1086:0x1236, B:1088:0x123a, B:1090:0x1240, B:1092:0x1246, B:1093:0x1255, B:1109:0x1291, B:1110:0x1295, B:1108:0x128e, B:1094:0x125a, B:1096:0x125e, B:1098:0x1264, B:1106:0x127a, B:1099:0x1269, B:1101:0x126f, B:1104:0x1274), top: B:1415:0x1236, outer: #62 }] */
    /* JADX WARN: Code duplicated, block: B:1153:0x1347 A[Catch: Exception -> 0x1351, all -> 0x1357, TRY_ENTER, TryCatch #54 {Exception -> 0x1351, blocks: (B:1131:0x12ef, B:1133:0x12f3, B:1135:0x12f9, B:1137:0x12ff, B:1138:0x130e, B:1154:0x134a, B:1155:0x134e, B:1153:0x1347, B:1139:0x1313, B:1141:0x1317, B:1143:0x131d, B:1151:0x1333, B:1144:0x1322, B:1146:0x1328, B:1149:0x132d), top: B:1430:0x12ef, outer: #26 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x020c A[Catch: Exception -> 0x0216, all -> 0x021c, TRY_ENTER, TryCatch #19 {Exception -> 0x0216, blocks: (B:97:0x01c3, B:99:0x01c7, B:101:0x01cd, B:103:0x01d3, B:104:0x01dd, B:117:0x020f, B:118:0x0213, B:116:0x020c, B:105:0x01e0, B:107:0x01e4, B:109:0x01ea, B:114:0x01fd, B:110:0x01ef, B:112:0x01f7), top: B:1418:0x01c3, outer: #61 }] */
    /* JADX WARN: Code duplicated, block: B:1198:0x13f4 A[Catch: Exception -> 0x13fe, all -> 0x1404, TRY_ENTER, TryCatch #23 {Exception -> 0x13fe, blocks: (B:1176:0x13a8, B:1178:0x13ac, B:1180:0x13b2, B:1182:0x13b8, B:1183:0x13c2, B:1199:0x13f7, B:1200:0x13fb, B:1198:0x13f4, B:1184:0x13c5, B:1186:0x13c9, B:1188:0x13cf, B:1196:0x13e5, B:1189:0x13d4, B:1191:0x13da, B:1194:0x13df), top: B:1425:0x13a8, outer: #49 }] */
    /* JADX WARN: Code duplicated, block: B:1243:0x14a0 A[Catch: Exception -> 0x14aa, all -> 0x14b0, TRY_ENTER, TryCatch #32 {Exception -> 0x14aa, blocks: (B:1221:0x1454, B:1223:0x1458, B:1225:0x145e, B:1227:0x1464, B:1228:0x146e, B:1244:0x14a3, B:1245:0x14a7, B:1243:0x14a0, B:1229:0x1471, B:1231:0x1475, B:1233:0x147b, B:1241:0x1491, B:1234:0x1480, B:1236:0x1486, B:1239:0x148b), top: B:1403:0x1454, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02c3 A[Catch: Exception -> 0x02c6, all -> 0x02cc, TRY_LEAVE, TryCatch #59 {Exception -> 0x02c6, blocks: (B:139:0x026c, B:141:0x0270, B:143:0x0276, B:145:0x027c, B:146:0x028e, B:147:0x0290, B:158:0x02c3, B:148:0x0293, B:150:0x0297, B:152:0x029d, B:157:0x02b0, B:153:0x02a2, B:155:0x02aa), top: B:1420:0x026c, outer: #20 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x038e A[Catch: Exception -> 0x0391, all -> 0x0397, TRY_LEAVE, TryCatch #22 {Exception -> 0x0391, blocks: (B:179:0x031c, B:181:0x0320, B:183:0x0326, B:185:0x032c, B:186:0x0344, B:187:0x0355, B:198:0x038e, B:188:0x0358, B:190:0x035c, B:192:0x0362, B:197:0x0375, B:193:0x0367, B:195:0x036f), top: B:1423:0x031c, outer: #57 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x045a A[Catch: Exception -> 0x045d, all -> 0x0463, TRY_LEAVE, TryCatch #11 {Exception -> 0x045d, blocks: (B:219:0x03e8, B:221:0x03ec, B:223:0x03f2, B:225:0x03f8, B:226:0x0415, B:227:0x041c, B:238:0x045a, B:228:0x041f, B:230:0x0423, B:232:0x0429, B:237:0x043c, B:233:0x042e, B:235:0x0436), top: B:1407:0x03e8, outer: #31 }] */
    /* JADX WARN: Code duplicated, block: B:278:0x0517 A[Catch: Exception -> 0x051a, all -> 0x0520, TRY_LEAVE, TryCatch #40 {Exception -> 0x051a, blocks: (B:259:0x04b1, B:261:0x04b5, B:263:0x04bb, B:265:0x04c1, B:266:0x04d5, B:267:0x04e2, B:278:0x0517, B:268:0x04e5, B:270:0x04e9, B:272:0x04ef, B:277:0x0502, B:273:0x04f4, B:275:0x04fc), top: B:1390:0x04b1, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x05c6 A[Catch: Exception -> 0x05d0, all -> 0x05d6, TRY_ENTER, TryCatch #47 {Exception -> 0x05d0, blocks: (B:299:0x0571, B:301:0x0575, B:303:0x057b, B:305:0x0581, B:306:0x0590, B:319:0x05c9, B:320:0x05cd, B:318:0x05c6, B:307:0x0595, B:309:0x0599, B:311:0x059f, B:316:0x05b2, B:312:0x05a4, B:314:0x05ac), top: B:1429:0x0571, outer: #25 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8 A[Catch: Exception -> 0x00d2, all -> 0x00d8, TRY_ENTER, TryCatch #52 {Exception -> 0x00d2, blocks: (B:13:0x0069, B:15:0x006d, B:17:0x0073, B:19:0x0079, B:35:0x00cb, B:36:0x00cf, B:34:0x00c8, B:20:0x008f, B:22:0x0093, B:24:0x0099, B:32:0x00af, B:25:0x009e, B:27:0x00a4, B:30:0x00a9), top: B:1434:0x0069, outer: #28 }] */
    /* JADX WARN: Code duplicated, block: B:360:0x0672 A[Catch: Exception -> 0x0675, all -> 0x067b, TRY_LEAVE, TryCatch #6 {Exception -> 0x0675, blocks: (B:341:0x0627, B:343:0x062b, B:345:0x0631, B:347:0x0637, B:348:0x0643, B:349:0x0645, B:360:0x0672, B:350:0x0648, B:352:0x064c, B:354:0x0652, B:359:0x0665, B:355:0x0657, B:357:0x065f), top: B:1399:0x0627, outer: #43 }] */
    /* JADX WARN: Code duplicated, block: B:400:0x073a A[Catch: Exception -> 0x073d, all -> 0x0743, TRY_LEAVE, TryCatch #55 {Exception -> 0x073d, blocks: (B:381:0x06c8, B:383:0x06cc, B:385:0x06d2, B:387:0x06d8, B:388:0x06f0, B:389:0x0701, B:400:0x073a, B:390:0x0704, B:392:0x0708, B:394:0x070e, B:399:0x0721, B:395:0x0713, B:397:0x071b), top: B:1413:0x06c8, outer: #15 }] */
    /* JADX WARN: Code duplicated, block: B:440:0x07f9 A[Catch: Exception -> 0x07fc, all -> 0x0802, TRY_LEAVE, TryCatch #24 {Exception -> 0x07fc, blocks: (B:421:0x0793, B:423:0x0797, B:425:0x079d, B:427:0x07a3, B:428:0x07b7, B:429:0x07c4, B:440:0x07f9, B:430:0x07c7, B:432:0x07cb, B:434:0x07d1, B:439:0x07e4, B:435:0x07d6, B:437:0x07de), top: B:1427:0x0793, outer: #48 }] */
    /* JADX WARN: Code duplicated, block: B:600:0x0a5a A[Catch: Exception -> 0x0a64, all -> 0x0a6a, TRY_ENTER, TryCatch #13 {Exception -> 0x0a64, blocks: (B:578:0x0a02, B:580:0x0a06, B:582:0x0a0c, B:584:0x0a12, B:585:0x0a21, B:601:0x0a5d, B:602:0x0a61, B:600:0x0a5a, B:586:0x0a26, B:588:0x0a2a, B:590:0x0a30, B:598:0x0a46, B:591:0x0a35, B:593:0x0a3b, B:596:0x0a40), top: B:1410:0x0a02, outer: #35 }] */
    /* JADX WARN: Code duplicated, block: B:679:0x0b8f A[Catch: Exception -> 0x0b99, all -> 0x0b9f, TRY_ENTER, TryCatch #41 {Exception -> 0x0b99, blocks: (B:660:0x0b46, B:662:0x0b4a, B:664:0x0b50, B:666:0x0b56, B:667:0x0b60, B:680:0x0b92, B:681:0x0b96, B:679:0x0b8f, B:668:0x0b63, B:670:0x0b67, B:672:0x0b6d, B:677:0x0b80, B:673:0x0b72, B:675:0x0b7a), top: B:1449:0x0b46, outer: #64 }] */
    /* JADX WARN: Code duplicated, block: B:721:0x0c38 A[Catch: Exception -> 0x0c42, all -> 0x0c48, TRY_ENTER, TryCatch #63 {Exception -> 0x0c42, blocks: (B:702:0x0bef, B:704:0x0bf3, B:706:0x0bf9, B:708:0x0bff, B:709:0x0c09, B:722:0x0c3b, B:723:0x0c3f, B:721:0x0c38, B:710:0x0c0c, B:712:0x0c10, B:714:0x0c16, B:719:0x0c29, B:715:0x0c1b, B:717:0x0c23), top: B:1417:0x0bef, outer: #18 }] */
    /* JADX WARN: Code duplicated, block: B:763:0x0cf2 A[Catch: Exception -> 0x0cf7, all -> 0x0cfd, TryCatch #4 {Exception -> 0x0cf7, blocks: (B:744:0x0c98, B:746:0x0c9c, B:748:0x0ca2, B:750:0x0ca8, B:762:0x0ced, B:764:0x0cf4, B:763:0x0cf2, B:751:0x0cbb, B:753:0x0cbf, B:755:0x0cc5, B:760:0x0cd8, B:756:0x0cca, B:758:0x0cd2), top: B:1396:0x0c98, outer: #45 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x016a A[Catch: Exception -> 0x016d, all -> 0x0173, TRY_LEAVE, TryCatch #2 {Exception -> 0x016d, blocks: (B:54:0x0120, B:56:0x0124, B:58:0x012a, B:60:0x0130, B:61:0x0139, B:62:0x013d, B:76:0x016a, B:63:0x0140, B:65:0x0144, B:67:0x014a, B:75:0x0160, B:68:0x014f, B:70:0x0155, B:73:0x015a), top: B:1393:0x0120, outer: #38 }] */
    /* JADX WARN: Code duplicated, block: B:804:0x0d90 A[Catch: Exception -> 0x0d93, all -> 0x0d99, TRY_LEAVE, TryCatch #21 {Exception -> 0x0d93, blocks: (B:785:0x0d4d, B:787:0x0d51, B:789:0x0d57, B:791:0x0d5d, B:792:0x0d64, B:793:0x0d68, B:804:0x0d90, B:794:0x0d6b, B:796:0x0d6f, B:798:0x0d75, B:803:0x0d88, B:799:0x0d7a, B:801:0x0d82), top: B:1421:0x0d4d, outer: #58 }] */
    /* JADX WARN: Code duplicated, block: B:844:0x0e32 A[Catch: Exception -> 0x0e3c, all -> 0x0e42, TRY_ENTER, TryCatch #56 {Exception -> 0x0e3c, blocks: (B:825:0x0de9, B:827:0x0ded, B:829:0x0df3, B:831:0x0df9, B:832:0x0e03, B:845:0x0e35, B:846:0x0e39, B:844:0x0e32, B:833:0x0e06, B:835:0x0e0a, B:837:0x0e10, B:842:0x0e23, B:838:0x0e15, B:840:0x0e1d), top: B:1412:0x0de9, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:886:0x0f04 A[Catch: Exception -> 0x0f07, all -> 0x0f0d, TRY_LEAVE, TryCatch #29 {Exception -> 0x0f07, blocks: (B:867:0x0e92, B:869:0x0e96, B:871:0x0e9c, B:873:0x0ea2, B:874:0x0ebf, B:875:0x0ec6, B:886:0x0f04, B:876:0x0ec9, B:878:0x0ecd, B:880:0x0ed3, B:885:0x0ee6, B:881:0x0ed8, B:883:0x0ee0), top: B:1435:0x0e92, outer: #51 }] */
    /* JADX WARN: Code duplicated, block: B:929:0x0faa A[Catch: Exception -> 0x0fb4, all -> 0x0fba, TRY_ENTER, TryCatch #36 {Exception -> 0x0fb4, blocks: (B:907:0x0f5e, B:909:0x0f62, B:911:0x0f68, B:913:0x0f6e, B:914:0x0f78, B:930:0x0fad, B:931:0x0fb1, B:929:0x0faa, B:915:0x0f7b, B:917:0x0f7f, B:919:0x0f85, B:927:0x0f9b, B:920:0x0f8a, B:922:0x0f90, B:925:0x0f95), top: B:1409:0x0f5e, outer: #12 }] */
    /* JADX WARN: Code duplicated, block: B:973:0x106a A[Catch: Exception -> 0x1074, all -> 0x107a, TRY_ENTER, TryCatch #7 {Exception -> 0x1074, blocks: (B:952:0x100b, B:954:0x100f, B:956:0x1015, B:958:0x101b, B:974:0x106d, B:975:0x1071, B:973:0x106a, B:959:0x1031, B:961:0x1035, B:963:0x103b, B:971:0x1051, B:964:0x1040, B:966:0x1046, B:969:0x104b), top: B:1401:0x100b, outer: #42 }] */
    /* JADX WARN: Code restructure failed: missing block: B:1251:0x14b7, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(4) != false) goto L1252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1270:0x1502, code lost:
    
        if (com.facebook.systrace.Systrace.A0F(4) != false) goto L1271;
     */
    @Override // X.InterfaceC0805Kpv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r28) {
        /*
            Method dump skipped, instruction units count: 6838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.KQ7.onClick(android.view.View):void");
    }
}
