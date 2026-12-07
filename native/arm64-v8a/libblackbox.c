
/* 001212e0 _FINI_1 */

void _FINI_1(void)

{
  __cxa_finalize(&PTR_LOOP_0014f980);
  return;
}



/* 001212f0 FUN_001212f0 */

void FUN_001212f0(void)

{
  return;
}



/* 00121300 FUN_00121300 */

void FUN_00121300(code *UNRECOVERED_JUMPTABLE)

{
  if (UNRECOVERED_JUMPTABLE == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0012130c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*UNRECOVERED_JUMPTABLE)();
  return;
}



/* 00121314 FUN_00121314 */

void FUN_00121314(undefined8 param_1)

{
  __cxa_atexit(FUN_00121300,param_1,&PTR_LOOP_0014f980);
  return;
}



/* 00121330 FUN_00121330 */

void FUN_00121330(void)

{
  __register_atfork();
  return;
}



/* 00121340 FUN_00121340 */

void FUN_00121340(undefined8 param_1,undefined4 param_2)

{
  long lVar1;
  long local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  (**(code **)(*DAT_001583a0 + 0x30))(DAT_001583a0,&local_40,0x10006);
  if (local_40 == 0) {
    (**(code **)(*DAT_001583a0 + 0x20))(DAT_001583a0,&local_40,0);
  }
  FUN_001213ec(local_40,DAT_001583a8,DAT_001583b0,param_2);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 001213ec FUN_001213ec */

void FUN_001213ec(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  long lVar2;
  undefined1 auStack_a0 [8];
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined1 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = auStack_a0;
  lVar1 = tpidr_el0;
  lVar2 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffd8;
  local_98 = param_4;
  uStack_90 = param_5;
  local_88 = param_6;
  uStack_80 = param_7;
  local_78 = param_8;
  local_70 = (undefined1 *)register0x00000008;
  (**(code **)(*param_1 + 0x410))();
  if (*(long *)(lVar1 + 0x28) != lVar2) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 00121488 FUN_00121488 */

void FUN_00121488(undefined8 param_1,undefined8 param_2)

{
  long lVar1;
  long local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  (**(code **)(*DAT_001583a0 + 0x30))(DAT_001583a0,&local_40,0x10006);
  if (local_40 == 0) {
    (**(code **)(*DAT_001583a0 + 0x20))(DAT_001583a0,&local_40,0);
  }
  FUN_00121534(local_40,DAT_001583a8,DAT_001583b8,param_2);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 00121534 FUN_00121534 */

void FUN_00121534(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  long lVar2;
  undefined1 auStack_a0 [8];
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined1 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = auStack_a0;
  lVar1 = tpidr_el0;
  lVar2 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffd8;
  local_98 = param_4;
  uStack_90 = param_5;
  local_88 = param_6;
  uStack_80 = param_7;
  local_78 = param_8;
  local_70 = (undefined1 *)register0x00000008;
  (**(code **)(*param_1 + 0x398))();
  if (*(long *)(lVar1 + 0x28) != lVar2) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 001215d0 FUN_001215d0 */

void FUN_001215d0(undefined8 param_1,undefined8 param_2)

{
  long lVar1;
  long local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  (**(code **)(*DAT_001583a0 + 0x30))(DAT_001583a0,&local_40,0x10006);
  if (local_40 == 0) {
    (**(code **)(*DAT_001583a0 + 0x20))(DAT_001583a0,&local_40,0);
  }
  FUN_00121534(local_40,DAT_001583a8,DAT_001583c0,param_2);
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 0012167c FUN_0012167c */

undefined4 FUN_0012167c(void)

{
  return DAT_001583d0;
}



/* 001218c8 JNI_OnLoad */

undefined4 JNI_OnLoad(long *param_1)

{
  long lVar1;
  int iVar2;
  long lVar3;
  undefined4 uVar4;
  long *local_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  uVar4 = 0x10006;
  DAT_001583a0 = param_1;
  iVar2 = (**(code **)(*param_1 + 0x30))(param_1,&local_40,0x10006);
  if (iVar2 == 0) {
    lVar3 = (**(code **)(*local_40 + 0x30))(local_40,"top/niunaijun/blackbox/core/NativeCore");
    if (lVar3 != 0) {
      (**(code **)(*local_40 + 0x6b8))(local_40,lVar3,&PTR_s_disableHiddenApi_00158080,6);
    }
  }
  else {
    uVar4 = 0xfffffffd;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar4;
}



/* 00121988 FUN_00121988 */

void FUN_00121988(long *param_1)

{
  long lVar1;
  int iVar2;
  long lVar3;
  undefined8 uVar4;
  void *pvVar5;
  size_t sVar6;
  long lVar7;
  char *pcVar8;
  uint uVar9;
  size_t sVar10;
  byte *pbVar11;
  code *pcVar12;
  char *local_d8 [4];
  char acStack_b4 [92];
  long local_58;
  
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  iVar2 = __system_property_get("ro.build.version.sdk",acStack_b4);
  if (iVar2 == 0) {
    pcVar8 = "Failed to obtain SDK int";
LAB_00121a10:
    __android_log_print(6,"NativeCore",pcVar8);
  }
  else {
    lVar3 = strtol(acStack_b4,(char **)0x0,10);
    if (lVar3 < 0x1d) {
      pcVar8 = "HiddenAPI: Android version < 29, no need to disable";
LAB_001219f0:
      __android_log_print(3,"NativeCore",pcVar8);
      uVar4 = 1;
      goto LAB_00121a1c;
    }
    pvVar5 = operator_new(0x110);
                    /* try { // try from 00121a54 to 00121a63 has its CatchHandler @ 00121c68 */
    FUN_00121fa8(pvVar5,"libart.so",9);
    if (*(long *)((long)pvVar5 + 0x18) != 0) {
      pcVar8 = "_ZN3artL32VMRuntime_setHiddenApiExemptionsEP7_JNIEnvP7_jclassP13_jobjectArray";
      lVar3 = 0;
      local_d8[0] = "_ZN3artL32VMRuntime_setHiddenApiExemptionsEP7_JNIEnvP7_jclassP13_jobjectArray";
      local_d8[1] = "_ZN3art9VMRuntime22setHiddenApiExemptionsEP7_JNIEnvP7_jclassP13_jobjectArray";
      local_d8[2] = "art::VMRuntime::setHiddenApiExemptions(_JNIEnv*, _jclass*, _jobjectArray*)";
      local_d8[3] = (char *)0x0;
      do {
        sVar6 = strlen(pcVar8);
        if (sVar6 == 0) {
          uVar9 = 0;
          iVar2 = 0x1505;
        }
        else {
          iVar2 = 0x1505;
          sVar10 = sVar6;
          pbVar11 = (byte *)pcVar8;
          do {
            sVar10 = sVar10 - 1;
            iVar2 = iVar2 * 0x21 + (uint)*pbVar11;
            pbVar11 = pbVar11 + 1;
          } while (sVar10 != 0);
          uVar9 = 0;
          sVar10 = sVar6;
          pbVar11 = (byte *)pcVar8;
          do {
            sVar10 = sVar10 - 1;
            uVar9 = (uint)*pbVar11 + uVar9 * 0x10;
            uVar9 = uVar9 & 0xfffffff ^ (uVar9 >> 0x1c) << 4;
            pbVar11 = pbVar11 + 1;
          } while (sVar10 != 0);
        }
        lVar7 = FUN_00122b18(pvVar5,pcVar8,sVar6,iVar2,uVar9);
        if (((lVar7 != 0) && (*(long *)((long)pvVar5 + 0x18) != 0)) &&
           (pcVar12 = (code *)((lVar7 + *(long *)((long)pvVar5 + 0x18)) -
                              *(long *)((long)pvVar5 + 0x30)), pcVar12 != (code *)0x0)) {
          __android_log_print(3,"NativeCore","HiddenAPI: Found symbol %s at %p",pcVar8,pcVar12);
          goto LAB_00121b58;
        }
        lVar3 = lVar3 + 1;
        pcVar8 = local_d8[lVar3];
      } while ((byte *)pcVar8 != (byte *)0x0);
      pcVar12 = (code *)0x0;
LAB_00121b58:
      FUN_00122a98(pvVar5);
      operator_delete(pvVar5);
      if (pcVar12 == (code *)0x0) {
        pcVar8 = "HiddenAPI: Didn\'t find setHiddenApiExemptions in any form";
      }
      else {
        lVar3 = (**(code **)(*param_1 + 0x30))(param_1,"java/lang/String");
        if (lVar3 == 0) {
          pcVar8 = "HiddenAPI: Failed to find String class";
        }
        else {
          lVar7 = (**(code **)(*param_1 + 0x538))(param_1,&DAT_00113227);
          if (lVar7 == 0) {
            pcVar8 = "HiddenAPI: Failed to create wildcard string";
          }
          else {
            lVar7 = (**(code **)(*param_1 + 0x560))(param_1,1,lVar3,lVar7);
            if (lVar7 != 0) {
              (*pcVar12)(param_1,lVar3,lVar7);
              pcVar8 = "HiddenAPI: Successfully disabled hidden API restrictions";
              goto LAB_001219f0;
            }
            pcVar8 = "HiddenAPI: Failed to create args array";
          }
        }
      }
      goto LAB_00121a10;
    }
    __android_log_print(6,"NativeCore","HiddenAPI: Failed to load libart.so");
    FUN_00122a98(pvVar5);
    operator_delete(pvVar5);
  }
  uVar4 = 0;
LAB_00121a1c:
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return;
}



/* 00121c90 FUN_00121c90 */

undefined8 FUN_00121c90(void)

{
  long lVar1;
  long lVar2;
  
                    /* try { // try from 00121c9c to 00121cab has its CatchHandler @ 00121de0 */
  lVar1 = xdl_open("libandroid_runtime.so",0);
  if (lVar1 == 0) {
                    /* try { // try from 00121cec to 00121d03 has its CatchHandler @ 00121de0 */
    __android_log_print(3,"NativeCore","ResourceLoading: Could not open libandroid_runtime.so");
  }
  else {
                    /* try { // try from 00121cb4 to 00121ce7 has its CatchHandler @ 00121e14 */
    lVar2 = xdl_sym(lVar1,"_ZN7android8ApkAssets9nativeLoadEPKc",0);
    if (lVar2 == 0) {
                    /* try { // try from 00121d08 to 00121d27 has its CatchHandler @ 00121e14 */
      __android_log_print(3,"NativeCore",
                          "ResourceLoading: Could not find ApkAssets.nativeLoad symbol",0);
    }
    else {
      __android_log_print(3,"NativeCore","ResourceLoading: Found ApkAssets.nativeLoad at %p",lVar2);
    }
    xdl_close(lVar1);
  }
                    /* try { // try from 00121d28 to 00121d37 has its CatchHandler @ 00121ddc */
  lVar1 = xdl_open("libc.so",0);
  if (lVar1 == 0) {
                    /* try { // try from 00121d78 to 00121d8f has its CatchHandler @ 00121ddc */
    __android_log_print(3,"NativeCore","ResourceLoading: Could not open libc.so");
  }
  else {
                    /* try { // try from 00121d40 to 00121d73 has its CatchHandler @ 00121de4 */
    lVar2 = xdl_sym(lVar1,&DAT_0011237f,0);
    if (lVar2 == 0) {
                    /* try { // try from 00121d94 to 00121db3 has its CatchHandler @ 00121de4 */
      __android_log_print(3,"NativeCore","ResourceLoading: Could not find open function symbol",0);
    }
    else {
      __android_log_print(3,"NativeCore","ResourceLoading: Found open function at %p",lVar2);
    }
    xdl_close(lVar1);
  }
  __android_log_print(3,"NativeCore",
                      "ResourceLoading: Native resource loading hooks initialized (without system properties)"
                     );
  return 1;
}



/* 00121e4c FUN_00121e4c */

void FUN_00121e4c(void)

{
  __cxa_begin_catch();
                    /* WARNING: Subroutine does not return */
  std::terminate();
}



/* 00121ec0 FUN_00121ec0 */

void FUN_00121ec0(char *param_1,char *param_2)

{
  long *plVar1;
  long *plVar2;
  char *pcVar3;
  char *pcVar4;
  long *plVar5;
  
  if ((param_1 != (char *)0x0) && (param_2 != (char *)0x0)) {
    pcVar3 = strdup(param_1);
    pcVar4 = strdup(param_2);
    plVar5 = operator_new(0x20);
    plVar5[2] = (long)pcVar3;
    plVar5[3] = (long)pcVar4;
    plVar1 = DAT_001583e0;
    plVar2 = plVar5;
    *plVar5 = (long)DAT_001583e0;
    DAT_001583e0 = plVar2;
    plVar5[1] = (long)&DAT_001583e0;
    plVar1[1] = (long)plVar5;
    DAT_001583f0 = DAT_001583f0 + 1;
  }
  return;
}



/* 00121f28 FUN_00121f28 */

void FUN_00121f28(long *param_1)

{
  undefined8 uVar1;
  
  uVar1 = (**(code **)(*param_1 + 0x30))(param_1,"java/io/File");
  DAT_001583d8 = (**(code **)(*param_1 + 0x108))
                           (param_1,uVar1,"getAbsolutePath","()Ljava/lang/String;");
  return;
}



/* 00121f84 _INIT_2 */

void _INIT_2(void)

{
  DAT_001583e0 = &DAT_001583e0;
  DAT_001583e8 = &DAT_001583e0;
  DAT_001583f0 = 0;
  __cxa_atexit(&LAB_00121e5c,&DAT_001583e0,&PTR_LOOP_0014f980);
  return;
}



/* 00121fa8 FUN_00121fa8 */

ulong FUN_00121fa8(ulong *param_1,void *param_2,ulong param_3)

{
  uint *puVar1;
  ulong uVar2;
  ulong uVar3;
  uint uVar4;
  uint uVar5;
  uint uVar6;
  ushort uVar7;
  ulong uVar8;
  int __fd;
  uint uVar9;
  uint uVar10;
  ulong uVar11;
  size_t __len;
  int *piVar12;
  char *pcVar13;
  void *pvVar14;
  undefined8 uVar15;
  long lVar16;
  uint *puVar17;
  uint *puVar18;
  byte *pbVar19;
  uint *puVar20;
  ulong uVar21;
  uint *puVar22;
  byte *pbVar23;
  ulong uVar24;
  ulong uVar25;
  
  if (0xfffffffffffffff7 < param_3) {
    uVar15 = FUN_00122cdc(param_1);
                    /* catch() { ... } // from try @ 00122090 with catch @ 00122360 */
                    /* catch() { ... } // from try @ 001220ac with catch @ 00122364 */
    FUN_0012266c();
    if ((*param_1 & 1) != 0) {
      operator_delete((void *)param_1[2]);
    }
                    /* WARNING: Subroutine does not return */
    FUN_00146fcc(uVar15);
  }
  if (param_3 < 0x17) {
    pbVar19 = (byte *)((long)param_1 + 1);
    *(byte *)param_1 = (byte)((int)param_3 << 1);
    if (param_3 == 0) goto LAB_00122034;
  }
  else {
    uVar11 = (param_3 & 0xfffffffffffffff8) + 8;
    if ((param_3 | 7) != 0x17) {
      uVar11 = param_3 | 7;
    }
    pbVar19 = operator_new(uVar11 + 1);
    param_1[1] = param_3;
    param_1[2] = (ulong)pbVar19;
    *param_1 = uVar11 + 1 | 1;
  }
  memmove(pbVar19,param_2,param_3);
LAB_00122034:
  pbVar19[param_3] = 0;
  param_1[6] = 0xffffffffffffeed4;
  param_1[4] = 0;
  param_1[5] = 0;
  param_1[3] = 0;
  param_1[8] = 0;
  param_1[7] = 0;
  param_1[0x1e] = 0;
  param_1[0x1d] = 0;
  param_1[0x20] = 0;
  param_1[0x1f] = 0;
  param_1[10] = 0;
  param_1[9] = 0;
  param_1[0xc] = 0;
  param_1[0xb] = 0;
  param_1[0xe] = 0;
  param_1[0xd] = 0;
  param_1[0x10] = 0;
  param_1[0xf] = 0;
  param_1[0x12] = 0;
  param_1[0x11] = 0;
  param_1[0x14] = 0;
  param_1[0x13] = 0;
  *(undefined4 *)(param_1 + 0x15) = 0;
  param_1[0x17] = 0;
  param_1[0x18] = 0;
  param_1[0x16] = 0;
  *(undefined4 *)(param_1 + 0x21) = 0x3f800000;
                    /* try { // try from 00122090 to 00122097 has its CatchHandler @ 00122360 */
  uVar11 = FUN_00122388(param_1);
  if ((uVar11 & 1) == 0) {
    param_1[3] = 0;
  }
  else {
    pbVar19 = (byte *)param_1[2];
    if ((*param_1 & 1) == 0) {
      pbVar19 = (byte *)((long)param_1 + 1);
    }
                    /* try { // try from 001220ac to 0012233b has its CatchHandler @ 00122364 */
    __fd = __open_2(pbVar19,0);
    if (__fd < 0) {
      uVar11 = *param_1;
      pbVar23 = (byte *)param_1[2];
      piVar12 = (int *)__errno();
      pcVar13 = strerror(*piVar12);
      pbVar19 = (byte *)((long)param_1 + 1);
      if ((uVar11 & 1) != 0) {
        pbVar19 = pbVar23;
      }
      uVar11 = __android_log_print(6,"ELF_UTIL","open(%s) failed: %s",pbVar19,pcVar13);
    }
    else {
      __len = lseek(__fd,0,2);
      param_1[5] = __len;
      if ((long)__len < 1) {
        uVar11 = *param_1;
        pbVar23 = (byte *)param_1[2];
        piVar12 = (int *)__errno();
        pcVar13 = strerror(*piVar12);
        pbVar19 = (byte *)((long)param_1 + 1);
        if ((uVar11 & 1) != 0) {
          pbVar19 = pbVar23;
        }
        __android_log_print(6,"ELF_UTIL","open(%s) failed: %s",pbVar19,pcVar13);
        __len = param_1[5];
      }
      pvVar14 = mmap((void *)0x0,__len,1,1,__fd,0);
      param_1[7] = (ulong)pvVar14;
      uVar9 = close(__fd);
      uVar11 = (ulong)uVar9;
      uVar21 = param_1[7];
      uVar7 = *(ushort *)(uVar21 + 0x3c);
      uVar9 = (uint)uVar7;
      puVar22 = (uint *)(*(long *)(uVar21 + 0x28) + uVar21);
      param_1[8] = (ulong)puVar22;
      if (uVar7 != 0) {
        puVar20 = (uint *)param_1[10];
        puVar18 = (uint *)param_1[0xb];
        uVar25 = param_1[6];
        uVar7 = *(ushort *)(uVar21 + 0x3a);
        lVar16 = *(long *)(puVar22 + (ulong)*(ushort *)(uVar21 + 0x3e) * 0x10 + 6);
        do {
          uVar10 = puVar22[1];
          if ((int)uVar10 < 5) {
            if (uVar10 == 1) {
              if (((puVar20 != (uint *)0x0) && (puVar18 != (uint *)0x0)) &&
                 (uVar25 == 0xffffffffffffeed4)) {
                uVar25 = *(long *)(puVar22 + 4) - *(long *)(puVar22 + 6);
                param_1[6] = uVar25;
              }
            }
            else {
              uVar4 = *puVar22;
              if (uVar10 == 2) {
                uVar24 = *(ulong *)(puVar22 + 0xe);
                uVar10 = strcmp((char *)(lVar16 + uVar21 + (ulong)uVar4),".symtab");
                uVar11 = (ulong)uVar10;
                if (uVar10 == 0) {
                  uVar2 = *(ulong *)(puVar22 + 6);
                  uVar3 = *(ulong *)(puVar22 + 8);
                  param_1[9] = (ulong)puVar22;
                  uVar8 = 0;
                  if (uVar24 != 0) {
                    uVar8 = uVar3 / uVar24;
                  }
                  param_1[0x14] = uVar3;
                  param_1[0x12] = uVar2;
                  param_1[0xc] = uVar2 + uVar21;
                  param_1[0xf] = uVar8;
                }
              }
              else if (uVar10 == 3) {
                if (uVar25 == 0xffffffffffffeed4) {
                  uVar11 = *(ulong *)(puVar22 + 6);
                  param_1[10] = (ulong)puVar22;
                  param_1[0x10] = uVar11;
                  param_1[0xe] = uVar11 + uVar21;
                  puVar20 = puVar22;
                }
                uVar10 = strcmp((char *)(lVar16 + uVar21 + (ulong)uVar4),".strtab");
                uVar11 = (ulong)uVar10;
                if (uVar10 == 0) {
                  param_1[0x11] = *(ulong *)(puVar22 + 6);
                }
              }
            }
          }
          else if (uVar10 == 5) {
            puVar17 = (uint *)(*(long *)(puVar22 + 6) + uVar21) + 2;
            uVar10 = *(uint *)(*(long *)(puVar22 + 6) + uVar21);
            *(uint *)(param_1 + 0x15) = uVar10;
            param_1[0x16] = (ulong)puVar17;
            param_1[0x17] = (ulong)(puVar17 + uVar10);
          }
          else if (uVar10 == 0x6ffffff6) {
            puVar1 = (uint *)(*(long *)(puVar22 + 6) + uVar21);
            uVar10 = *puVar1;
            puVar17 = puVar1 + 4;
            *(uint *)(param_1 + 0x18) = uVar10;
            uVar4 = puVar1[1];
            *(uint *)((long)param_1 + 0xc4) = uVar4;
            uVar5 = puVar1[2];
            *(uint *)(param_1 + 0x19) = uVar5;
            uVar6 = puVar1[3];
            param_1[0x1a] = (ulong)puVar17;
            param_1[0x1b] = (ulong)(puVar17 + (ulong)uVar5 * 2);
            *(uint *)((long)param_1 + 0xcc) = uVar6;
            param_1[0x1c] = (ulong)(puVar17 + (ulong)uVar5 * 2 + ((ulong)uVar10 - (ulong)uVar4));
          }
          else if ((uVar10 == 0xb) && (uVar25 == 0xffffffffffffeed4)) {
            uVar24 = *(ulong *)(puVar22 + 6);
            param_1[0xb] = (ulong)puVar22;
            uVar25 = 0xffffffffffffeed4;
            param_1[0x13] = uVar24;
            param_1[0xd] = uVar24 + uVar21;
            puVar18 = puVar22;
          }
          uVar9 = uVar9 - 1;
          puVar22 = (uint *)((long)puVar22 + (ulong)uVar7);
        } while (uVar9 != 0);
      }
    }
  }
  return uVar11;
}



/* 00122388 FUN_00122388 */

void FUN_00122388(byte *param_1)

{
  byte *pbVar1;
  byte bVar2;
  long lVar3;
  FILE *__stream;
  char *pcVar4;
  size_t sVar5;
  ulong uVar6;
  byte *pbVar7;
  byte *pbVar8;
  long lVar9;
  undefined8 local_170;
  char acStack_168 [256];
  long local_68;
  
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  __stream = fopen("/proc/self/maps","r");
  pcVar4 = fgets(acStack_168,0x100,__stream);
  if (pcVar4 != (char *)0x0) {
    pbVar8 = param_1 + 1;
    do {
      pcVar4 = strstr(acStack_168,"r-xp");
      if ((pcVar4 != (char *)0x0) || (pcVar4 = strstr(acStack_168,"r--p"), pcVar4 != (char *)0x0)) {
        pbVar7 = pbVar8;
        if ((*param_1 & 1) != 0) {
          pbVar7 = *(byte **)(param_1 + 0x10);
        }
        pcVar4 = strstr(acStack_168,(char *)pbVar7);
        if (pcVar4 != (char *)0x0) {
          __android_log_print(3,"NativeCore","found: %s",acStack_168);
          sVar5 = strlen(acStack_168);
          if (sVar5 != 0) {
            uVar6 = 0;
            do {
              if (sVar5 + uVar6 == 0) goto LAB_00122414;
              lVar9 = uVar6 + sVar5;
              uVar6 = uVar6 - 1;
            } while (acStack_168[lVar9 + -1] != ' ');
            if ((sVar5 + uVar6 != -1) && (acStack_168[uVar6 + sVar5 + 1] == '/')) {
              if (!CARRY8(sVar5,uVar6)) {
                if (*(long *)(lVar3 + 0x28) == local_68) {
                  sVar5 = FUN_00122c5c("string_view::substr");
                }
                goto LAB_00122668;
              }
              FUN_001274b4(param_1,acStack_168 + uVar6 + sVar5 + 1,~uVar6);
              bVar2 = *param_1;
              pbVar7 = *(byte **)(param_1 + 0x10);
              uVar6 = (ulong)(bVar2 >> 1);
              pbVar1 = pbVar8;
              if ((bVar2 & 1) != 0) {
                uVar6 = *(ulong *)(param_1 + 8);
                pbVar1 = pbVar7;
              }
              if (pbVar1[uVar6 - 1] == 10) {
                lVar9 = uVar6 - 1;
                if ((bVar2 & 1) == 0) {
                  *param_1 = (byte)((int)lVar9 << 1);
                  pbVar7 = pbVar8;
                }
                else {
                  *(long *)(param_1 + 8) = lVar9;
                }
                pbVar7[lVar9] = 0;
                bVar2 = *param_1;
                pbVar7 = *(byte **)(param_1 + 0x10);
              }
              pbVar1 = pbVar8;
              if ((bVar2 & 1) != 0) {
                pbVar1 = pbVar7;
              }
              __android_log_print(3,"NativeCore","update path: %s",pbVar1);
              local_170 = acStack_168;
              uVar6 = strtoul(acStack_168,(char **)&local_170,0x10);
              if (local_170 == acStack_168) {
                pbVar7 = pbVar8;
                if ((*param_1 & 1) != 0) {
                  pbVar7 = *(byte **)(param_1 + 0x10);
                }
                __android_log_print(6,"NativeCore","failed to read load address for %s",pbVar7);
              }
              fclose(__stream);
              if ((*param_1 & 1) != 0) {
                pbVar8 = *(byte **)(param_1 + 0x10);
              }
              __android_log_print(3,"NativeCore","get module base %s: %lx",pbVar8,uVar6);
              *(ulong *)(param_1 + 0x18) = uVar6;
              sVar5 = 1;
              goto LAB_0012255c;
            }
          }
        }
      }
LAB_00122414:
      pcVar4 = fgets(acStack_168,0x100,__stream);
    } while (pcVar4 != (char *)0x0);
  }
  pbVar8 = *(byte **)(param_1 + 0x10);
  if ((*param_1 & 1) == 0) {
    pbVar8 = param_1 + 1;
  }
  __android_log_print(6,"NativeCore","failed to read load address for %s",pbVar8);
  fclose(__stream);
  sVar5 = 0;
LAB_0012255c:
  if (*(long *)(lVar3 + 0x28) == local_68) {
    return;
  }
LAB_00122668:
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail(sVar5);
}



/* 0012266c FUN_0012266c */

void FUN_0012266c(undefined8 *param_1)

{
  undefined8 *puVar1;
  void *pvVar2;
  
  puVar1 = (void *)param_1[2];
  while (puVar1 != (void *)0x0) {
    pvVar2 = (void *)*puVar1;
    operator_delete(puVar1);
    puVar1 = pvVar2;
  }
  pvVar2 = (void *)*param_1;
  *param_1 = 0;
  if (pvVar2 == (void *)0x0) {
    return;
  }
  operator_delete(pvVar2);
  return;
}



/* 001226b8 FUN_001226b8 */

undefined8 FUN_001226b8(long param_1,void *param_2,size_t param_3,uint param_4)

{
  long lVar1;
  long lVar2;
  uint uVar3;
  uint uVar4;
  int iVar5;
  size_t sVar6;
  uint uVar7;
  long lVar8;
  ulong uVar9;
  uint *puVar10;
  
  uVar7 = *(uint *)(param_1 + 0xc0);
  if ((uVar7 == 0) || (uVar3 = *(uint *)(param_1 + 200), uVar3 == 0)) {
    return 0;
  }
  uVar4 = 0;
  if (uVar3 != 0) {
    uVar4 = (param_4 >> 6) / uVar3;
  }
  if (((1L << ((ulong)(param_4 >> (ulong)(*(uint *)(param_1 + 0xcc) & 0x1f)) & 0x3f) |
       1L << ((ulong)param_4 & 0x3f)) &
      (*(ulong *)(*(long *)(param_1 + 0xd0) + (ulong)((param_4 >> 6) - uVar4 * uVar3) * 8) ^
      0xffffffffffffffff)) == 0) {
    uVar3 = 0;
    if (uVar7 != 0) {
      uVar3 = param_4 / uVar7;
    }
    uVar7 = *(uint *)(*(long *)(param_1 + 0xd8) + (ulong)(param_4 - uVar3 * uVar7) * 4);
    if (*(uint *)(param_1 + 0xc4) <= uVar7) {
      lVar1 = *(long *)(param_1 + 0x68);
      lVar2 = *(long *)(param_1 + 0x70);
      lVar8 = *(long *)(param_1 + 0xe0);
      do {
        uVar3 = *(uint *)(lVar8 + (ulong)uVar7 * 4);
        if ((uVar3 ^ param_4) < 2) {
          puVar10 = (uint *)(lVar1 + (ulong)uVar7 * 0x18);
          uVar9 = (ulong)*puVar10;
          sVar6 = strlen((char *)(lVar2 + uVar9));
          if ((param_3 == sVar6) &&
             (iVar5 = memcmp(param_2,(void *)(lVar2 + uVar9),param_3), iVar5 == 0)) {
            return *(undefined8 *)(puVar10 + 2);
          }
        }
        uVar7 = uVar7 + 1;
      } while ((uVar3 & 1) == 0);
    }
  }
  return 0;
}



/* 001227c4 FUN_001227c4 */

void FUN_001227c4(long param_1,undefined8 param_2,undefined8 param_3)

{
  uint *puVar1;
  long lVar2;
  long lVar3;
  undefined8 uVar4;
  ulong uVar5;
  ulong uVar6;
  uint *local_58;
  long local_50;
  undefined8 local_48;
  undefined8 uStack_40;
  long local_38;
  
  lVar2 = tpidr_el0;
  local_38 = *(long *)(lVar2 + 0x28);
  local_48 = param_2;
  uStack_40 = param_3;
  if (*(long *)(param_1 + 0x100) == 0) {
    FUN_00122da4(param_1 + 0xe8,*(undefined8 *)(param_1 + 0x78));
    if (((*(long *)(param_1 + 0x60) != 0) && (*(long *)(param_1 + 0x88) != 0)) &&
       (uVar5 = *(ulong *)(param_1 + 0x78), uVar5 != 0)) {
      lVar3 = 0;
      uVar6 = 0;
      do {
        puVar1 = (uint *)(*(long *)(param_1 + 0x60) + lVar3);
        local_50 = *(long *)(param_1 + 0x88) + *(long *)(param_1 + 0x38) + (ulong)*puVar1;
        if ((((byte)puVar1[1] & 0xf) - 1 < 2) && (*(long *)(puVar1 + 4) != 0)) {
          local_58 = puVar1;
          FUN_00122ffc(param_1 + 0xe8,&local_50,&local_58);
          uVar5 = *(ulong *)(param_1 + 0x78);
        }
        uVar6 = uVar6 + 1;
        lVar3 = lVar3 + 0x18;
      } while (uVar6 < uVar5);
    }
  }
  lVar3 = FUN_0012386c(param_1 + 0xe8,&local_48);
  uVar4 = 0;
  if (lVar3 != 0) {
    uVar4 = *(undefined8 *)(*(long *)(lVar3 + 0x20) + 8);
  }
  if (*(long *)(lVar2 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return;
}



/* 001228cc FUN_001228cc */

void FUN_001228cc(long param_1,byte *param_2,size_t param_3)

{
  void *pvVar1;
  uint *puVar2;
  byte bVar3;
  long lVar4;
  int iVar5;
  void *pvVar6;
  undefined8 uVar7;
  long lVar8;
  ulong uVar9;
  void *pvVar10;
  ulong uVar11;
  long *plVar12;
  long *plVar13;
  uint *local_78;
  long local_70;
  long local_68;
  
  lVar4 = tpidr_el0;
  local_68 = *(long *)(lVar4 + 0x28);
  if ((((*(long *)(param_1 + 0x100) == 0) &&
       (FUN_00122da4(param_1 + 0xe8,*(undefined8 *)(param_1 + 0x78)), *(long *)(param_1 + 0x60) != 0
       )) && (*(long *)(param_1 + 0x88) != 0)) && (uVar9 = *(ulong *)(param_1 + 0x78), uVar9 != 0))
  {
    lVar8 = 0;
    uVar11 = 0;
    do {
      puVar2 = (uint *)(*(long *)(param_1 + 0x60) + lVar8);
      local_70 = *(long *)(param_1 + 0x88) + *(long *)(param_1 + 0x38) + (ulong)*puVar2;
      if ((((byte)puVar2[1] & 0xf) - 1 < 2) && (*(long *)(puVar2 + 4) != 0)) {
        local_78 = puVar2;
        FUN_00122ffc(param_1 + 0xe8,&local_70,&local_78);
        uVar9 = *(ulong *)(param_1 + 0x78);
      }
      uVar11 = uVar11 + 1;
      lVar8 = lVar8 + 0x18;
    } while (uVar11 < uVar9);
  }
  plVar12 = *(long **)(param_1 + 0xf8);
  if (plVar12 != (long *)0x0) {
    plVar13 = plVar12;
    do {
      pvVar10 = (void *)plVar13[2];
      if (param_3 == 0) {
LAB_0012299c:
        lVar8 = plVar12[4];
        __android_log_print(6,"NativeCore","found symbol %s by short %s",pvVar10,param_2);
        uVar7 = *(undefined8 *)(lVar8 + 8);
        goto LAB_001229cc;
      }
      lVar8 = plVar13[3];
      if ((long)param_3 <= lVar8) {
        bVar3 = *param_2;
        pvVar1 = (void *)((long)pvVar10 + lVar8);
        pvVar6 = pvVar10;
        do {
          if ((0xfffffffffffffffe < lVar8 - param_3) ||
             (pvVar6 = memchr(pvVar6,(uint)bVar3,(lVar8 - param_3) + 1), pvVar6 == (void *)0x0))
          break;
          iVar5 = memcmp(pvVar6,param_2,param_3);
          if (iVar5 == 0) {
            if ((pvVar6 != pvVar1) && ((long)pvVar6 - (long)pvVar10 != -1)) {
              plVar12 = plVar13;
              goto LAB_0012299c;
            }
            break;
          }
          pvVar6 = (void *)((long)pvVar6 + 1);
          lVar8 = (long)pvVar1 - (long)pvVar6;
        } while ((long)param_3 <= lVar8);
      }
      plVar13 = (long *)*plVar13;
    } while (plVar13 != (long *)0x0);
  }
  uVar7 = 0;
LAB_001229cc:
  if (*(long *)(lVar4 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar7);
  }
  return;
}



/* 00122a98 FUN_00122a98 */

void FUN_00122a98(byte *param_1)

{
  undefined8 *puVar1;
  void *pvVar2;
  
  if (*(void **)(param_1 + 0x20) != (void *)0x0) {
    free(*(void **)(param_1 + 0x20));
    param_1[0x20] = 0;
    param_1[0x21] = 0;
    param_1[0x22] = 0;
    param_1[0x23] = 0;
    param_1[0x24] = 0;
    param_1[0x25] = 0;
    param_1[0x26] = 0;
    param_1[0x27] = 0;
  }
  if (*(void **)(param_1 + 0x38) != (void *)0x0) {
                    /* try { // try from 00122ac4 to 00122ac7 has its CatchHandler @ 00122b14 */
    munmap(*(void **)(param_1 + 0x38),*(size_t *)(param_1 + 0x28));
  }
  puVar1 = *(void **)(param_1 + 0xf8);
  while (puVar1 != (void *)0x0) {
    pvVar2 = (void *)*puVar1;
    operator_delete(puVar1);
    puVar1 = pvVar2;
  }
  pvVar2 = *(void **)(param_1 + 0xe8);
  param_1[0xe8] = 0;
  param_1[0xe9] = 0;
  param_1[0xea] = 0;
  param_1[0xeb] = 0;
  param_1[0xec] = 0;
  param_1[0xed] = 0;
  param_1[0xee] = 0;
  param_1[0xef] = 0;
  if (pvVar2 != (void *)0x0) {
    operator_delete(pvVar2);
  }
  if ((*param_1 & 1) == 0) {
    return;
  }
  operator_delete(*(void **)(param_1 + 0x10));
  return;
}



/* 00122b18 FUN_00122b18 */

long FUN_00122b18(byte *param_1,void *param_2,size_t param_3,undefined8 param_4,uint param_5)

{
  long lVar1;
  uint uVar2;
  uint uVar3;
  int iVar4;
  long lVar5;
  size_t sVar6;
  char *pcVar7;
  byte *pbVar8;
  long lVar9;
  uint *puVar10;
  ulong uVar11;
  
  lVar5 = FUN_001226b8();
  if (lVar5 == 0) {
    uVar2 = *(uint *)(param_1 + 0xa8);
    if (uVar2 != 0) {
      uVar3 = 0;
      if (uVar2 != 0) {
        uVar3 = param_5 / uVar2;
      }
      uVar2 = *(uint *)(*(long *)(param_1 + 0xb0) + (ulong)(param_5 - uVar3 * uVar2) * 4);
      if (uVar2 != 0) {
        lVar5 = *(long *)(param_1 + 0x68);
        lVar1 = *(long *)(param_1 + 0x70);
        lVar9 = *(long *)(param_1 + 0xb8);
        do {
          puVar10 = (uint *)(lVar5 + (ulong)uVar2 * 0x18);
          uVar11 = (ulong)*puVar10;
          sVar6 = strlen((char *)(lVar1 + uVar11));
          if ((param_3 == sVar6) &&
             (iVar4 = memcmp(param_2,(void *)(lVar1 + uVar11),param_3), iVar4 == 0)) {
            lVar5 = *(long *)(puVar10 + 2);
            if (lVar5 != 0) {
              pcVar7 = "found %s %p in %s in dynsym by elfhash";
              goto LAB_00122c14;
            }
            break;
          }
          uVar2 = *(uint *)(lVar9 + (ulong)uVar2 * 4);
        } while (uVar2 != 0);
      }
    }
    lVar5 = FUN_001227c4(param_1,param_2,param_3);
    if (lVar5 == 0) {
      lVar5 = FUN_001228cc(param_1,param_2,param_3);
      if (lVar5 == 0) {
        return 0;
      }
      pcVar7 = "found %s %p in %s in symtab by linear lookup short";
    }
    else {
      pcVar7 = "found %s %p in %s in symtab by linear lookup";
    }
  }
  else {
    pcVar7 = "found %s %p in %s in dynsym by gnuhash";
  }
LAB_00122c14:
  pbVar8 = *(byte **)(param_1 + 0x10);
  if ((*param_1 & 1) == 0) {
    pbVar8 = param_1 + 1;
  }
  __android_log_print(3,"NativeCore",pcVar7,param_2,lVar5,pbVar8);
  return lVar5;
}



/* 00122c5c FUN_00122c5c */

void FUN_00122c5c(undefined8 param_1)

{
  undefined8 uVar1;
  
  uVar1 = __cxa_allocate_exception(0x10);
                    /* try { // try from 00122c78 to 00122c7f has its CatchHandler @ 00122c98 */
  FUN_00122cac(uVar1,param_1);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(uVar1,PTR_typeinfo_00153a80,PTR__invalid_argument_00153a88);
}



/* 00122cac FUN_00122cac */

void FUN_00122cac(logic_error *param_1,char *param_2)

{
  std::logic_error::logic_error(param_1,param_2);
  *(undefined **)param_1 = PTR_vtable_00153a90 + 0x10;
  return;
}



/* 00122cdc FUN_00122cdc */

void FUN_00122cdc(void)

{
                    /* WARNING: Subroutine does not return */
  FUN_00122cf0("basic_string");
}



/* 00122cf0 FUN_00122cf0 */

void FUN_00122cf0(undefined8 param_1)

{
  undefined8 uVar1;
  
  uVar1 = __cxa_allocate_exception(0x10);
                    /* try { // try from 00122d0c to 00122d13 has its CatchHandler @ 00122d2c */
  FUN_00122d40(uVar1,param_1);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(uVar1,PTR_typeinfo_00153a98,PTR__invalid_argument_00153aa0);
}



/* 00122d40 FUN_00122d40 */

void FUN_00122d40(logic_error *param_1,char *param_2)

{
  std::logic_error::logic_error(param_1,param_2);
  *(undefined **)param_1 = PTR_vtable_00153aa8 + 0x10;
  return;
}



/* 00122d70 FUN_00122d70 */

void FUN_00122d70(void)

{
  bad_array_new_length *this;
  
  this = (bad_array_new_length *)__cxa_allocate_exception(8);
  std::bad_array_new_length::bad_array_new_length(this);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(this,PTR_typeinfo_00153ab0,PTR__bad_array_new_length_00153ab8);
}



/* 00122da4 FUN_00122da4 */

void FUN_00122da4(long param_1,ulong param_2)

{
  ulong uVar1;
  ulong uVar2;
  ulong uVar3;
  undefined2 uVar4;
  undefined8 uVar5;
  
  uVar1 = (ulong)((float)param_2 / *(float *)(param_1 + 0x20));
  if (uVar1 - 1 == 0) {
    uVar1 = 2;
  }
  else if ((uVar1 & uVar1 - 1) != 0) {
    uVar1 = std::__ndk1::__next_prime(uVar1);
  }
  uVar3 = *(ulong *)(param_1 + 8);
  if (uVar1 <= uVar3) {
    if (uVar3 <= uVar1) {
      return;
    }
    uVar2 = (ulong)((float)*(ulong *)(param_1 + 0x18) / *(float *)(param_1 + 0x20));
    if ((uVar3 < 3) ||
       (uVar5 = CONCAT17(POPCOUNT((char)(uVar3 >> 0x38)),
                         CONCAT16(POPCOUNT((char)(uVar3 >> 0x30)),
                                  CONCAT15(POPCOUNT((char)(uVar3 >> 0x28)),
                                           CONCAT14(POPCOUNT((char)(uVar3 >> 0x20)),
                                                    CONCAT13(POPCOUNT((char)(uVar3 >> 0x18)),
                                                             CONCAT12(POPCOUNT((char)(uVar3 >> 0x10)
                                                                              ),
                                                                      CONCAT11(POPCOUNT((char)(uVar3
                                                                                              >> 8))
                                                                               ,POPCOUNT((char)uVar3
                                                                                        )))))))),
       uVar4 = NEON_uaddlv(uVar5,1), 1 < (uint)CONCAT62((int6)((ulong)uVar5 >> 0x10),uVar4))) {
      uVar2 = std::__ndk1::__next_prime(uVar2);
    }
    else if (1 < uVar2) {
      uVar2 = 1L << (-LZCOUNT(uVar2 - 1) & 0x3fU);
    }
    if (uVar1 <= uVar2) {
      uVar1 = uVar2;
    }
    if (uVar3 <= uVar1) {
      return;
    }
  }
  FUN_00122ea0(param_1);
  return;
}



/* 00122ea0 FUN_00122ea0 */

void FUN_00122ea0(long *param_1,ulong param_2)

{
  ulong uVar1;
  void *pvVar2;
  void *pvVar3;
  ulong uVar4;
  long *plVar5;
  ulong uVar6;
  long *plVar7;
  ulong uVar8;
  undefined2 uVar9;
  undefined8 uVar10;
  
  if (param_2 == 0) {
    pvVar2 = (void *)*param_1;
    *param_1 = 0;
    if (pvVar2 != (void *)0x0) {
      operator_delete(pvVar2);
    }
    param_1[1] = 0;
  }
  else {
    if (param_2 >> 0x3d != 0) {
                    /* WARNING: Subroutine does not return */
      FUN_00122d70();
    }
    pvVar2 = operator_new(param_2 << 3);
    pvVar3 = (void *)*param_1;
    *param_1 = (long)pvVar2;
    if (pvVar3 != (void *)0x0) {
      operator_delete(pvVar3);
    }
    uVar4 = 0;
    param_1[1] = param_2;
    do {
      *(undefined8 *)(*param_1 + uVar4 * 8) = 0;
      uVar4 = uVar4 + 1;
    } while (param_2 != uVar4);
    plVar5 = (long *)param_1[2];
    if (plVar5 != (long *)0x0) {
      uVar4 = plVar5[1];
      uVar10 = CONCAT17(POPCOUNT((char)(param_2 >> 0x38)),
                        CONCAT16(POPCOUNT((char)(param_2 >> 0x30)),
                                 CONCAT15(POPCOUNT((char)(param_2 >> 0x28)),
                                          CONCAT14(POPCOUNT((char)(param_2 >> 0x20)),
                                                   CONCAT13(POPCOUNT((char)(param_2 >> 0x18)),
                                                            CONCAT12(POPCOUNT((char)(param_2 >> 0x10
                                                                                    )),
                                                                     CONCAT11(POPCOUNT((char)(
                                                  param_2 >> 8)),POPCOUNT((char)param_2))))))));
      uVar9 = NEON_uaddlv(uVar10,1);
      uVar6 = CONCAT62((int6)((ulong)uVar10 >> 0x10),uVar9) & 0xffffffff;
      if (uVar6 < 2) {
        uVar4 = uVar4 & param_2 - 1;
      }
      else if (param_2 <= uVar4) {
        uVar8 = 0;
        if (param_2 != 0) {
          uVar8 = uVar4 / param_2;
        }
        uVar4 = uVar4 - uVar8 * param_2;
      }
      *(long **)(*param_1 + uVar4 * 8) = param_1 + 2;
      plVar7 = (long *)*plVar5;
      if (plVar7 != (long *)0x0) {
        do {
          uVar8 = plVar7[1];
          if (uVar6 < 2) {
            uVar8 = uVar8 & param_2 - 1;
          }
          else if (param_2 <= uVar8) {
            uVar1 = 0;
            if (param_2 != 0) {
              uVar1 = uVar8 / param_2;
            }
            uVar8 = uVar8 - uVar1 * param_2;
          }
          if (uVar8 == uVar4) {
LAB_00122f98:
            plVar5 = plVar7;
          }
          else {
            if (*(long *)(*param_1 + uVar8 * 8) != 0) {
              *plVar5 = *plVar7;
              *plVar7 = **(long **)(*param_1 + uVar8 * 8);
              **(undefined8 **)(*param_1 + uVar8 * 8) = plVar7;
              plVar7 = plVar5;
              goto LAB_00122f98;
            }
            *(long **)(*param_1 + uVar8 * 8) = plVar5;
            plVar5 = plVar7;
            uVar4 = uVar8;
          }
          plVar7 = (long *)*plVar5;
        } while (plVar7 != (long *)0x0);
      }
    }
  }
  return;
}



/* 00122ffc FUN_00122ffc */

void FUN_00122ffc(undefined8 param_1,undefined8 *param_2,undefined8 *param_3)

{
  long lVar1;
  undefined8 *puVar2;
  size_t sVar3;
  undefined8 uVar4;
  char *__s;
  undefined1 auVar5 [16];
  undefined1 uStack_49;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  puVar2 = operator_new(0x28);
  __s = (char *)*param_2;
  *puVar2 = 0;
  puVar2[1] = 0;
  puVar2[2] = __s;
  sVar3 = strlen(__s);
  uVar4 = *param_3;
  puVar2[3] = sVar3;
  puVar2[4] = uVar4;
                    /* try { // try from 00123058 to 00123063 has its CatchHandler @ 001230e0 */
  uVar4 = FUN_00123228(&uStack_49,__s,sVar3);
  puVar2[1] = uVar4;
                    /* try { // try from 00123068 to 00123073 has its CatchHandler @ 001230b8 */
  auVar5 = FUN_001230e4(param_1,puVar2);
  if ((auVar5._8_8_ & 1) == 0) {
    operator_delete(puVar2);
  }
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(auVar5._0_8_,auVar5._8_8_);
  }
  return;
}



/* 001230e4 FUN_001230e4 */

long * FUN_001230e4(long *param_1,long *param_2)

{
  ulong uVar1;
  long lVar2;
  long lVar3;
  long *plVar4;
  undefined8 uVar5;
  ulong uVar6;
  ulong uVar7;
  ulong uVar8;
  long *plVar9;
  undefined2 uVar10;
  undefined1 uStack_39;
  long local_38;
  
  lVar2 = tpidr_el0;
  local_38 = *(long *)(lVar2 + 0x28);
                    /* try { // try from 00123114 to 0012311f has its CatchHandler @ 00123224 */
  lVar3 = FUN_00123228(&uStack_39,param_2[2],param_2[3]);
  param_2[1] = lVar3;
  plVar4 = (long *)FUN_00123660(param_1,lVar3,param_2 + 2);
  if (plVar4 != (long *)0x0) {
    uVar5 = 0;
    param_2 = plVar4;
    goto LAB_001231f8;
  }
  uVar6 = param_1[1];
  uVar8 = param_2[1];
  uVar5 = CONCAT17(POPCOUNT((char)(uVar6 >> 0x38)),
                   CONCAT16(POPCOUNT((char)(uVar6 >> 0x30)),
                            CONCAT15(POPCOUNT((char)(uVar6 >> 0x28)),
                                     CONCAT14(POPCOUNT((char)(uVar6 >> 0x20)),
                                              CONCAT13(POPCOUNT((char)(uVar6 >> 0x18)),
                                                       CONCAT12(POPCOUNT((char)(uVar6 >> 0x10)),
                                                                CONCAT11(POPCOUNT((char)(uVar6 >> 8)
                                                                                 ),
                                                                         POPCOUNT((char)uVar6)))))))
                  );
  uVar10 = NEON_uaddlv(uVar5,1);
  uVar7 = CONCAT62((int6)((ulong)uVar5 >> 0x10),uVar10) & 0xffffffff;
  if (uVar7 < 2) {
    uVar8 = uVar6 - 1 & uVar8;
  }
  else if (uVar6 <= uVar8) {
    uVar1 = 0;
    if (uVar6 != 0) {
      uVar1 = uVar8 / uVar6;
    }
    uVar8 = uVar8 - uVar1 * uVar6;
  }
  plVar9 = *(long **)(*param_1 + uVar8 * 8);
  if (plVar9 == (long *)0x0) {
    plVar9 = param_1 + 2;
    *param_2 = *plVar9;
    *plVar9 = (long)param_2;
    *(long **)(*param_1 + uVar8 * 8) = plVar9;
    if (*param_2 != 0) {
      uVar8 = *(ulong *)(*param_2 + 8);
      if (uVar7 < 2) {
        uVar8 = uVar8 & uVar6 - 1;
      }
      else if (uVar6 <= uVar8) {
        uVar7 = 0;
        if (uVar6 != 0) {
          uVar7 = uVar8 / uVar6;
        }
        uVar8 = uVar8 - uVar7 * uVar6;
      }
      plVar9 = (long *)(*param_1 + uVar8 * 8);
      goto LAB_001231e4;
    }
  }
  else {
    *param_2 = *plVar9;
LAB_001231e4:
    *plVar9 = (long)param_2;
  }
  uVar5 = 1;
  param_1[3] = param_1[3] + 1;
LAB_001231f8:
  if (*(long *)(lVar2 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(plVar4,uVar5);
  }
  return param_2;
}



/* 00123228 FUN_00123228 */

ulong FUN_00123228(undefined8 param_1,ulong *param_2,ulong param_3)

{
  ulong *puVar1;
  ulong *puVar2;
  ulong uVar3;
  long lVar4;
  ulong *puVar5;
  ulong *puVar6;
  ulong *puVar7;
  ulong *puVar8;
  long lVar9;
  ulong *puVar10;
  long lVar11;
  ulong uVar12;
  ulong uVar13;
  ulong uVar14;
  long lVar15;
  long lVar16;
  ulong uVar17;
  ulong uVar18;
  long lVar19;
  ulong uVar20;
  ulong uVar21;
  
  if (param_3 < 0x21) {
    if (param_3 < 0x11) {
      if (8 < param_3) {
        uVar12 = *(ulong *)((long)param_2 + (param_3 - 8));
        uVar13 = uVar12 + param_3;
        uVar13 = uVar13 >> (param_3 & 0x3f) | uVar13 << 0x40 - (param_3 & 0x3f);
        uVar14 = (uVar13 ^ *param_2) * -0x622015f714c7d297;
        uVar13 = (uVar13 ^ uVar14 >> 0x2f ^ uVar14) * -0x622015f714c7d297;
        return (uVar13 ^ uVar13 >> 0x2f) * -0x622015f714c7d297 ^ uVar12;
      }
      if (param_3 < 4) {
        if (param_3 == 0) {
          return 0x9ae16a3b2f90404f;
        }
        uVar13 = (param_3 | (ulong)*(byte *)((long)param_2 + (param_3 - 1)) << 2) *
                 -0x36b62838af619aa9 ^
                 (ulong)CONCAT11(*(undefined1 *)((long)param_2 + (param_3 >> 1)),(char)*param_2) *
                 -0x651e95c4d06fbfb1;
        return (uVar13 ^ uVar13 >> 0x2f) * -0x651e95c4d06fbfb1;
      }
      uVar12 = (ulong)*(uint *)((long)param_2 + (param_3 - 4));
      uVar13 = ((uint)((int)*param_2 << 3) + param_3 ^ uVar12) * -0x622015f714c7d297;
      uVar13 = uVar12 ^ uVar13 >> 0x2f ^ uVar13;
    }
    else {
      lVar19 = *(long *)((long)param_2 + (param_3 - 8));
      uVar13 = lVar19 * -0x651e95c4d06fbfb1;
      uVar14 = *param_2 * -0x4b6d499041670d8d - param_2[1];
      uVar12 = param_2[1] ^ 0xc949d7c7509e6557;
      uVar12 = *param_2 * -0x4b6d499041670d8d + param_3 + (uVar12 >> 0x14 | uVar12 << 0x2c) +
               lVar19 * 0x651e95c4d06fbfb1;
      uVar13 = ((uVar13 >> 0x1e | uVar13 << 0x22) + (uVar14 >> 0x2b | uVar14 * 0x200000) +
                *(long *)((long)param_2 + (param_3 - 0x10)) * -0x3c5a37a36834ced9 ^ uVar12) *
               -0x622015f714c7d297;
      uVar13 = uVar12 ^ uVar13 >> 0x2f ^ uVar13;
    }
    lVar15 = -0x622015f714c7d297;
    uVar13 = uVar13 * -0x622015f714c7d297;
  }
  else {
    if (0x40 < param_3) {
      lVar4 = *(long *)((long)param_2 + (param_3 - 0x38));
      lVar16 = *(long *)((long)param_2 + (param_3 - 0x30));
      uVar14 = *(ulong *)((long)param_2 + (param_3 - 0x18));
      lVar11 = *(long *)((long)param_2 + (param_3 - 0x28));
      lVar15 = *(long *)((long)param_2 + (param_3 - 0x10));
      lVar9 = *(long *)((long)param_2 + (param_3 - 8));
      uVar13 = (uVar14 ^ lVar16 + param_3) * -0x622015f714c7d297;
      lVar19 = *(long *)((long)param_2 + (param_3 - 0x40)) + param_3;
      puVar10 = param_2 + 4;
      uVar13 = (uVar14 ^ uVar13 >> 0x2f ^ uVar13) * -0x622015f714c7d297;
      uVar21 = (uVar13 ^ uVar13 >> 0x2f) * -0x622015f714c7d297;
      uVar13 = lVar4 + lVar15;
      uVar12 = lVar19 + lVar4 + lVar16;
      lVar4 = uVar13 + *(long *)((long)param_2 + (param_3 - 0x20)) + -0x4b6d499041670d8d;
      lVar16 = *param_2 + lVar11 * -0x4b6d499041670d8d;
      uVar14 = lVar4 + uVar14 + lVar15;
      uVar18 = uVar12 + lVar11;
      uVar3 = lVar4 + lVar11 + lVar9;
      uVar20 = lVar11 + lVar19 + uVar21;
      uVar12 = (uVar12 >> 0x2c | uVar12 * 0x100000) + lVar19 + (uVar20 >> 0x15 | uVar20 << 0x2b);
      uVar20 = uVar14 + lVar9;
      uVar14 = (uVar14 >> 0x2c | uVar14 * 0x100000) + lVar4 + (uVar3 >> 0x15 | uVar3 << 0x2b);
      lVar19 = -(param_3 - 1 & 0xffffffffffffffc0);
      do {
        puVar5 = puVar10 + -3;
        lVar15 = puVar10[-4] + uVar12 * -0x4b6d499041670d8d;
        lVar19 = lVar19 + 0x40;
        uVar3 = lVar16 + uVar18 + uVar13 + *puVar5;
        puVar6 = puVar10 + 1;
        lVar16 = (uVar21 + uVar20 >> 0x21 | (uVar21 + uVar20) * 0x80000000) * -0x4b6d499041670d8d;
        puVar1 = puVar10 + 2;
        puVar7 = puVar10 + 3;
        uVar13 = uVar13 + uVar12 + *puVar1;
        lVar4 = lVar16 + uVar14 + *puVar10;
        uVar13 = *puVar6 + uVar18 + (uVar13 >> 0x2a | uVar13 * 0x400000) * -0x4b6d499041670d8d;
        puVar2 = puVar10 + -2;
        puVar8 = puVar10 + -1;
        puVar10 = puVar10 + 8;
        uVar12 = lVar15 + *puVar5 + *puVar2;
        uVar18 = uVar12 + *puVar8;
        uVar21 = (uVar3 >> 0x25 | uVar3 * 0x8000000) * -0x4b6d499041670d8d ^ uVar14;
        uVar14 = lVar4 + *puVar6 + *puVar1;
        uVar3 = lVar15 + uVar20 + *puVar8 + uVar21;
        uVar17 = uVar13 + *puVar2 + lVar4 + *puVar7;
        uVar20 = uVar14 + *puVar7;
        uVar12 = (uVar12 >> 0x2c | uVar12 * 0x100000) + lVar15 + (uVar3 >> 0x15 | uVar3 << 0x2b);
        uVar14 = (uVar14 >> 0x2c | uVar14 * 0x100000) + lVar4 + (uVar17 >> 0x15 | uVar17 << 0x2b);
      } while (lVar19 != 0);
      uVar18 = (uVar20 ^ uVar18) * -0x622015f714c7d297;
      uVar12 = (uVar14 ^ uVar12) * -0x622015f714c7d297;
      uVar18 = (uVar20 ^ uVar18 >> 0x2f ^ uVar18) * -0x622015f714c7d297;
      uVar12 = (uVar14 ^ uVar12 >> 0x2f ^ uVar12) * -0x622015f714c7d297;
      uVar12 = lVar16 + (uVar12 ^ uVar12 >> 0x2f) * -0x622015f714c7d297;
      uVar13 = (uVar12 ^ uVar21 + (uVar13 ^ uVar13 >> 0x2f) * -0x4b6d499041670d8d +
                         (uVar18 ^ uVar18 >> 0x2f) * -0x622015f714c7d297) * -0x622015f714c7d297;
      uVar13 = (uVar12 ^ uVar13 >> 0x2f ^ uVar13) * -0x622015f714c7d297;
      return (uVar13 ^ uVar13 >> 0x2f) * -0x622015f714c7d297;
    }
    lVar4 = *(long *)((long)param_2 + (param_3 - 0x10));
    uVar17 = *param_2 + (lVar4 + param_3) * -0x3c5a37a36834ced9;
    uVar21 = param_2[3];
    uVar13 = *(long *)((long)param_2 + (param_3 - 0x20)) + param_2[2];
    lVar19 = *(long *)((long)param_2 + (param_3 - 8)) + uVar21;
    uVar12 = *(long *)((long)param_2 + (param_3 - 0x18)) + uVar13;
    uVar14 = uVar17 + param_2[1];
    uVar18 = uVar14 + param_2[2];
    uVar3 = uVar12 + lVar4;
    uVar20 = lVar19 + uVar13;
    lVar4 = (uVar14 >> 7 | uVar14 << 0x39) + (uVar17 >> 0x25 | uVar17 * 0x8000000) +
            (uVar17 + uVar21 >> 0x34 | (uVar17 + uVar21) * 0x1000) +
            (uVar18 >> 0x1f | uVar18 << 0x21);
    lVar15 = -0x651e95c4d06fbfb1;
    uVar13 = (uVar3 + lVar19 + lVar4) * -0x3c5a37a36834ced9 +
             (uVar18 + uVar21 + (uVar13 >> 0x25 | uVar13 * 0x8000000) +
                       (uVar12 >> 7 | uVar12 << 0x39) + (uVar20 >> 0x34 | uVar20 * 0x1000) +
                       (uVar3 >> 0x1f | uVar3 << 0x21)) * -0x651e95c4d06fbfb1;
    uVar13 = lVar4 + (uVar13 ^ uVar13 >> 0x2f) * -0x3c5a37a36834ced9;
  }
  return (uVar13 ^ uVar13 >> 0x2f) * lVar15;
}



/* 00123660 FUN_00123660 */

long * FUN_00123660(long *param_1,ulong param_2,undefined8 *param_3)

{
  void *__s2;
  size_t __n;
  ulong uVar1;
  int iVar2;
  long *plVar3;
  ulong uVar4;
  ulong uVar5;
  ulong uVar6;
  ulong uVar7;
  undefined2 uVar8;
  undefined8 uVar9;
  
  uVar7 = param_1[1];
  if (uVar7 != 0) {
    uVar9 = CONCAT17(POPCOUNT((char)(uVar7 >> 0x38)),
                     CONCAT16(POPCOUNT((char)(uVar7 >> 0x30)),
                              CONCAT15(POPCOUNT((char)(uVar7 >> 0x28)),
                                       CONCAT14(POPCOUNT((char)(uVar7 >> 0x20)),
                                                CONCAT13(POPCOUNT((char)(uVar7 >> 0x18)),
                                                         CONCAT12(POPCOUNT((char)(uVar7 >> 0x10)),
                                                                  CONCAT11(POPCOUNT((char)(uVar7 >> 
                                                  8)),POPCOUNT((char)uVar7))))))));
    uVar8 = NEON_uaddlv(uVar9,1);
    uVar6 = CONCAT62((int6)((ulong)uVar9 >> 0x10),uVar8) & 0xffffffff;
    if (uVar6 < 2) {
      uVar5 = uVar7 - 1 & param_2;
    }
    else {
      uVar5 = param_2;
      if (uVar7 <= param_2) {
        uVar5 = 0;
        if (uVar7 != 0) {
          uVar5 = param_2 / uVar7;
        }
        uVar5 = param_2 - uVar5 * uVar7;
      }
    }
    plVar3 = *(long **)(*param_1 + uVar5 * 8);
    if ((plVar3 != (long *)0x0) && (plVar3 = (long *)*plVar3, plVar3 != (long *)0x0)) {
      __s2 = (void *)*param_3;
      __n = param_3[1];
      do {
        uVar4 = plVar3[1];
        if (uVar4 == param_2) {
          if ((plVar3[3] == __n) && (iVar2 = memcmp((void *)plVar3[2],__s2,__n), iVar2 == 0)) {
            return plVar3;
          }
        }
        else {
          if (uVar6 < 2) {
            uVar4 = uVar4 & uVar7 - 1;
          }
          else if (uVar7 <= uVar4) {
            uVar1 = 0;
            if (uVar7 != 0) {
              uVar1 = uVar4 / uVar7;
            }
            uVar4 = uVar4 - uVar1 * uVar7;
          }
          if (uVar4 != uVar5) break;
        }
        plVar3 = (long *)*plVar3;
      } while (plVar3 != (long *)0x0);
    }
  }
  if ((uVar7 != 0) && ((float)(param_1[3] + 1) <= *(float *)(param_1 + 4) * (float)uVar7)) {
    return (long *)0x0;
  }
  uVar6 = 1;
  if (2 < uVar7) {
    uVar6 = (ulong)((uVar7 & uVar7 - 1) != 0);
  }
  uVar6 = uVar6 | uVar7 << 1;
  uVar5 = (ulong)((float)(param_1[3] + 1) / *(float *)(param_1 + 4));
  if (uVar6 <= uVar5) {
    uVar6 = uVar5;
  }
  if (uVar6 - 1 == 0) {
    uVar6 = 2;
  }
  else if ((uVar6 & uVar6 - 1) != 0) {
    uVar6 = std::__ndk1::__next_prime(uVar6);
    uVar7 = param_1[1];
  }
  if (uVar7 > uVar6 || uVar6 == uVar7) {
    if (uVar7 <= uVar6) {
      return (long *)0x0;
    }
    uVar5 = (ulong)((float)(ulong)param_1[3] / *(float *)(param_1 + 4));
    if ((uVar7 < 3) ||
       (uVar9 = CONCAT17(POPCOUNT((char)(uVar7 >> 0x38)),
                         CONCAT16(POPCOUNT((char)(uVar7 >> 0x30)),
                                  CONCAT15(POPCOUNT((char)(uVar7 >> 0x28)),
                                           CONCAT14(POPCOUNT((char)(uVar7 >> 0x20)),
                                                    CONCAT13(POPCOUNT((char)(uVar7 >> 0x18)),
                                                             CONCAT12(POPCOUNT((char)(uVar7 >> 0x10)
                                                                              ),
                                                                      CONCAT11(POPCOUNT((char)(uVar7
                                                                                              >> 8))
                                                                               ,POPCOUNT((char)uVar7
                                                                                        )))))))),
       uVar8 = NEON_uaddlv(uVar9,1), 1 < (uint)CONCAT62((int6)((ulong)uVar9 >> 0x10),uVar8))) {
      uVar5 = std::__ndk1::__next_prime(uVar5);
    }
    else if (1 < uVar5) {
      uVar5 = 1L << (-LZCOUNT(uVar5 - 1) & 0x3fU);
    }
    if (uVar6 <= uVar5) {
      uVar6 = uVar5;
    }
    if (uVar7 <= uVar6) {
      return (long *)0x0;
    }
  }
  FUN_00122ea0(param_1);
  return (long *)0x0;
}



/* 0012386c FUN_0012386c */

long * FUN_0012386c(long *param_1,undefined8 *param_2)

{
  void *__s2;
  size_t __n;
  ulong uVar1;
  long lVar2;
  int iVar3;
  ulong uVar4;
  long *plVar5;
  ulong uVar6;
  ulong uVar7;
  ulong uVar8;
  ulong uVar9;
  undefined2 uVar10;
  undefined8 uVar11;
  undefined1 uStack_69;
  long local_68;
  
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
                    /* try { // try from 001238a8 to 001238af has its CatchHandler @ 001239b0 */
  uVar4 = FUN_00123228(&uStack_69,*param_2,param_2[1]);
  uVar7 = param_1[1];
  if (uVar7 != 0) {
    uVar11 = CONCAT17(POPCOUNT((char)(uVar7 >> 0x38)),
                      CONCAT16(POPCOUNT((char)(uVar7 >> 0x30)),
                               CONCAT15(POPCOUNT((char)(uVar7 >> 0x28)),
                                        CONCAT14(POPCOUNT((char)(uVar7 >> 0x20)),
                                                 CONCAT13(POPCOUNT((char)(uVar7 >> 0x18)),
                                                          CONCAT12(POPCOUNT((char)(uVar7 >> 0x10)),
                                                                   CONCAT11(POPCOUNT((char)(uVar7 >>
                                                                                           8)),
                                                                            POPCOUNT((char)uVar7))))
                                                ))));
    uVar10 = NEON_uaddlv(uVar11,1);
    uVar8 = CONCAT62((int6)((ulong)uVar11 >> 0x10),uVar10) & 0xffffffff;
    if (uVar8 < 2) {
      uVar9 = uVar7 - 1 & uVar4;
    }
    else {
      uVar9 = uVar4;
      if (uVar7 <= uVar4) {
        uVar9 = 0;
        if (uVar7 != 0) {
          uVar9 = uVar4 / uVar7;
        }
        uVar9 = uVar4 - uVar9 * uVar7;
      }
    }
    plVar5 = *(long **)(*param_1 + uVar9 * 8);
    if (plVar5 != (long *)0x0) {
      plVar5 = (long *)*plVar5;
      if (plVar5 != (long *)0x0) {
        __s2 = (void *)*param_2;
        __n = param_2[1];
        do {
          uVar6 = plVar5[1];
          if (uVar6 == uVar4) {
            if ((plVar5[3] == __n) && (iVar3 = memcmp((void *)plVar5[2],__s2,__n), iVar3 == 0))
            break;
          }
          else {
            if (uVar8 < 2) {
              uVar6 = uVar6 & uVar7 - 1;
            }
            else if (uVar7 <= uVar6) {
              uVar1 = 0;
              if (uVar7 != 0) {
                uVar1 = uVar6 / uVar7;
              }
              uVar6 = uVar6 - uVar1 * uVar7;
            }
            if (uVar6 != uVar9) goto LAB_00123974;
          }
          plVar5 = (long *)*plVar5;
        } while (plVar5 != (long *)0x0);
      }
      goto LAB_00123978;
    }
  }
LAB_00123974:
  plVar5 = (long *)0x0;
LAB_00123978:
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return plVar5;
}



/* 00123b14 FUN_00123b14 */

void FUN_00123b14(undefined8 param_1)

{
  int iVar1;
  
  iVar1 = FUN_0012167c();
  if (iVar1 < 0x22) {
    return;
  }
  FUN_001246a8(param_1,"dalvik/system/DexFile","openDexFileNative",
               "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/ClassLoader;[Ldalvik/system/DexPathList$Element;)Ljava/lang/Object;"
               ,&LAB_001239b4,&DAT_001583f8,1);
  return;
}



/* 00123b78 FUN_00123b78 */

void FUN_00123b78(void)

{
  return;
}



/* 00123b7c FUN_00123b7c */

size_t FUN_00123b7c(char *param_1,char *param_2)

{
  int iVar1;
  size_t sVar2;
  undefined **ppuVar3;
  
  if (PTR_s_ro_product_model_00158118 == (undefined *)0x0) {
LAB_00123c04:
    if (DAT_00158400 != (code *)0x0) {
                    /* WARNING: Could not recover jumptable at 0x00123c24. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      sVar2 = (*DAT_00158400)(param_1,param_2);
      return sVar2;
    }
    sVar2 = 0;
    *param_2 = '\0';
  }
  else {
    iVar1 = strcmp(param_1,PTR_s_ro_product_model_00158118);
    ppuVar3 = &PTR_s_ro_product_model_00158118;
    while (iVar1 != 0) {
      if (ppuVar3[2] == (char *)0x0) goto LAB_00123c04;
      iVar1 = strcmp(param_1,ppuVar3[2]);
      ppuVar3 = ppuVar3 + 2;
    }
    strcpy(param_2,ppuVar3[1]);
    __android_log_print(3,"VirtualSpoof","[spoof] %s = %s",param_1,param_2);
    sVar2 = strlen(param_2);
  }
  return sVar2;
}



/* 00123c40 _INIT_3 */

void _INIT_3(void)

{
  char *pcVar1;
  int iVar2;
  undefined8 uVar3;
  long lVar4;
  
  uVar3 = xdl_open("libc.so",0);
  lVar4 = xdl_dsym(uVar3,"__system_property_get",0);
  if (lVar4 != 0) {
    iVar2 = DobbyHook(lVar4,FUN_00123b7c,&DAT_00158400);
    pcVar1 = "Spoof installed successfully";
    if (iVar2 != 0) {
      pcVar1 = "Spoof hook failed";
    }
    __android_log_print(3,"VirtualSpoof",pcVar1);
  }
  xdl_close(uVar3);
  __android_log_print(3,"VirtualSpoof","VirtualSpoof: __system_property_get hook loaded");
  return;
}



/* 00123cd8 _INIT_4 */

void _INIT_4(void)

{
  long lVar1;
  char *pcVar2;
  
  __android_log_print(3,"AntiDetection","Installing anti-detection hooks...");
  lVar1 = xdl_open("libc.so",0);
  if (lVar1 == 0) {
    pcVar2 = "xdl_open failed for libc.so";
  }
  else {
    xdl_close();
    pcVar2 = "File system hooks installed";
  }
  __android_log_print(3,"AntiDetection",pcVar2);
  __android_log_print(3,"AntiDetection","Anti-detection hooks installation complete");
  return;
}



/* 00123d58 FUN_00123d58 */

undefined8 FUN_00123d58(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  char *__haystack;
  char *pcVar1;
  undefined8 uVar2;
  
  __haystack = (char *)(**(code **)(*param_1 + 0x548))(param_1,param_4,0);
  if ((DAT_00158410 == '\x01') &&
     ((((pcVar1 = strstr(__haystack,"de/robv/android/xposed/"), pcVar1 != (char *)0x0 ||
        (pcVar1 = strstr(__haystack,"me/weishu/epic"), pcVar1 != (char *)0x0)) ||
       (pcVar1 = strstr(__haystack,"me/weishu/exposed"), pcVar1 != (char *)0x0)) ||
      (((pcVar1 = strstr(__haystack,"de.robv.android"), pcVar1 != (char *)0x0 ||
        (pcVar1 = strstr(__haystack,"me.weishu.epic"), pcVar1 != (char *)0x0)) ||
       (pcVar1 = strstr(__haystack,"me.weishu.exposed"), pcVar1 != (char *)0x0)))))) {
    uVar2 = 0;
  }
  else {
    uVar2 = (*DAT_00158408)(param_1,param_2,param_3,param_4);
  }
  (**(code **)(*param_1 + 0x550))(param_1,param_4,__haystack);
  return uVar2;
}



/* 00123e74 FUN_00123e74 */

void FUN_00123e74(undefined8 param_1)

{
  FUN_001246a8(param_1,"java/lang/VMClassLoader","findLoadedClass",
               "(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;",FUN_00123d58,
               &DAT_00158408,1);
  return;
}



/* 00123ea4 FUN_00123ea4 */

void FUN_00123ea4(void)

{
  DAT_00158410 = 1;
  return;
}



/* 00123eb4 FUN_00123eb4 */

void FUN_00123eb4(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  uVar1 = thunk_FUN_00121488(param_1,param_3);
                    /* WARNING: Could not recover jumptable at 0x00123eec. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*DAT_00158418)(param_1,param_2,uVar1);
  return;
}



/* 00123ef0 FUN_00123ef0 */

void FUN_00123ef0(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  uVar1 = thunk_FUN_001215d0(param_1,param_3);
                    /* WARNING: Could not recover jumptable at 0x00123f28. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*DAT_00158420)(param_1,param_2,uVar1);
  return;
}



/* 00123f2c FUN_00123f2c */

void FUN_00123f2c(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined4 param_4,
                 undefined4 param_5,undefined4 param_6)

{
  undefined8 uVar1;
  
  uVar1 = thunk_FUN_001215d0(param_1,param_3);
                    /* WARNING: Could not recover jumptable at 0x00123f8c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*DAT_00158428)(param_1,param_2,uVar1,param_4,param_5,param_6);
  return;
}



/* 00124158 FUN_00124158 */

void FUN_00124158(undefined8 param_1)

{
                    /* try { // try from 00124168 to 00124197 has its CatchHandler @ 0012452c */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","canonicalize0",
               "(Ljava/lang/String;)Ljava/lang/String;",FUN_00123eb4,&DAT_00158418,0);
                    /* try { // try from 00124198 to 001241cb has its CatchHandler @ 001244fc */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","getLastModifiedTime0","(Ljava/io/File;)J",
               FUN_00123ef0,&DAT_00158420,0);
                    /* try { // try from 001241cc to 001241ff has its CatchHandler @ 001244cc */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","setPermission0","(Ljava/io/File;IZZ)Z",FUN_00123f2c
               ,&DAT_00158428,0);
                    /* try { // try from 00124200 to 00124233 has its CatchHandler @ 0012449c */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","createFileExclusively0","(Ljava/lang/String;)Z",
               &LAB_00123f90,&DAT_00158430,0);
                    /* try { // try from 00124234 to 00124267 has its CatchHandler @ 0012446c */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","list0","(Ljava/io/File;)[Ljava/lang/String;",
               &LAB_00123fcc,&DAT_00158438,0);
                    /* try { // try from 00124268 to 0012429b has its CatchHandler @ 0012443c */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","createDirectory0","(Ljava/io/File;)Z",&LAB_00124008
               ,&DAT_00158440,0);
                    /* try { // try from 0012429c to 001242cf has its CatchHandler @ 0012440c */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","setLastModifiedTime0","(Ljava/io/File;J)Z",
               &LAB_00124044,&DAT_00158448,0);
                    /* try { // try from 001242d0 to 00124303 has its CatchHandler @ 001243dc */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","setReadOnly0","(Ljava/io/File;)Z",&LAB_00124090,
               &DAT_00158450,0);
                    /* try { // try from 00124304 to 00124337 has its CatchHandler @ 001243ac */
  FUN_001246a8(param_1,"java/io/UnixFileSystem","getSpace0","(Ljava/io/File;I)J",&LAB_001240cc,
               &DAT_00158458,0);
                    /* try { // try from 00124338 to 0012436b has its CatchHandler @ 00124378 */
  FUN_001246a8(param_1,"libcore/io/Linux","statvfs",
               "(Ljava/lang/String;)Landroid/system/StructStatVfs;",&LAB_00124118,&DAT_00158460,0);
  return;
}



/* 00124594 FUN_00124594 */

void FUN_00124594(undefined8 param_1)

{
  FUN_001246a8(param_1,"android/os/Binder","getCallingUid",&DAT_0011404f,&LAB_00124564,&DAT_00158468
               ,1);
  return;
}



/* 001245c4 FUN_001245c4 */

void FUN_001245c4(void)

{
  return;
}



/* 001245c8 FUN_001245c8 */

undefined8 FUN_001245c8(long param_1)

{
  uint uVar1;
  uint uVar2;
  
  if (-1 < (int)DAT_00158488) {
    uVar1 = *(uint *)(param_1 + (ulong)DAT_00158488);
                    /* try { // try from 001245ec to 00124627 has its CatchHandler @ 00124670 */
    __android_log_print(3,"NativeCore","AccessFlag:flags = 0x%x,flag = 0x%x",uVar1,0x100);
    if ((uVar1 >> 8 & 1) == 0) {
      __android_log_print(3,"NativeCore","Method is not native, skipping hook");
      return 0;
    }
    if (((DAT_00158470 < 0x1c) && (-1 < (int)DAT_00158488)) &&
       (uVar2 = *(uint *)(param_1 + (ulong)DAT_00158488), uVar1 = uVar2 & 0xfff7ffff, uVar1 != uVar2
       )) {
      *(uint *)(param_1 + (ulong)DAT_00158488) = uVar1;
    }
  }
  return 1;
}



/* 001246a8 FUN_001246a8 */

void FUN_001246a8(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 *param_6,uint param_7)

{
  uint uVar1;
  uint uVar2;
  long lVar3;
  int iVar4;
  long lVar5;
  long lVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  ulong uVar9;
  char *pcVar10;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 local_70;
  long local_68;
  
  lVar3 = tpidr_el0;
  local_68 = *(long *)(lVar3 + 0x28);
  if (DAT_00158490 != 0) {
    lVar5 = (**(code **)(*param_1 + 0x30))();
    if (lVar5 == 0) {
      __android_log_print(3,"NativeCore","findClass fail: %s %s",param_2,param_3);
      if (*(long *)(lVar3 + 0x28) == local_68) {
                    /* WARNING: Could not recover jumptable at 0x001248ac. Too many branches */
                    /* WARNING: Treating indirect jump as call */
        (**(code **)(*param_1 + 0x88))(param_1);
        return;
      }
      goto LAB_00124974;
    }
    lVar6 = 0x388;
    if ((param_7 & 1) == 0) {
      lVar6 = 0x108;
    }
    lVar6 = (**(code **)(*param_1 + lVar6))(param_1,lVar5,param_3,param_4);
    if (lVar6 == 0) {
      (**(code **)(*param_1 + 0x88))(param_1);
      if (*(long *)(lVar3 + 0x28) == local_68) {
        __android_log_print(3,"NativeCore","get method id fail: %s %s",param_2,param_3);
        return;
      }
      goto LAB_00124974;
    }
    local_80 = param_3;
    uStack_78 = param_4;
    local_70 = param_5;
    if (0x1c < (int)DAT_00158470) {
      uVar7 = (**(code **)(*param_1 + 0x30))(param_1,"java/lang/reflect/Executable");
      uVar7 = (**(code **)(*param_1 + 0x2f0))(param_1,uVar7,"artMethod",&DAT_001142f1);
      uVar8 = (**(code **)(*param_1 + 0x48))(param_1,lVar5,lVar6,1);
      lVar6 = (**(code **)(*param_1 + 0x328))(param_1,uVar8,uVar7);
    }
    uVar9 = FUN_001245c8(lVar6);
    if ((uVar9 & 1) == 0) {
      pcVar10 = "Skipping hook for non-native method: %s.%s";
LAB_0012491c:
      uVar7 = 3;
    }
    else {
      *param_6 = *(undefined8 *)(lVar6 + (long)DAT_00158490 * 8);
      iVar4 = (**(code **)(*param_1 + 0x6b8))(param_1,lVar5,&local_80,1);
      if (-1 < iVar4) {
        if ((((DAT_00158470 & 0xfffffffe) == 0x1a) && (-1 < (int)DAT_00158488)) &&
           (uVar1 = *(uint *)(lVar6 + (ulong)DAT_00158488), uVar2 = uVar1 | 0x80000, uVar2 != uVar1)
           ) {
          *(uint *)(lVar6 + (ulong)DAT_00158488) = uVar2;
        }
        pcVar10 = &DAT_00111eea;
        goto LAB_0012491c;
      }
      pcVar10 = &DAT_00114500;
      uVar7 = 6;
    }
    __android_log_print(uVar7,"NativeCore",pcVar10,param_2,param_3);
  }
  if (*(long *)(lVar3 + 0x28) == local_68) {
    return;
  }
LAB_00124974:
                    /* WARNING: Subroutine does not return */
  __stack_chk_fail();
}



/* 00124978 FUN_00124978 */

/* WARNING: Removing unreachable block (ram,0x00124d48) */

void FUN_00124978(long *param_1,int param_2)

{
  uint uVar1;
  long lVar2;
  int iVar3;
  undefined8 uVar4;
  long lVar5;
  long lVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  long lVar10;
  char *pcVar11;
  uint uVar12;
  ulong uVar13;
  uint uVar14;
  ulong uVar15;
  long lVar16;
  undefined *local_d0;
  undefined *puStack_c8;
  undefined *puStack_c0;
  undefined *puStack_b8;
  undefined *local_b0;
  undefined *puStack_a8;
  undefined *puStack_a0;
  undefined *puStack_98;
  undefined *local_90;
  undefined *puStack_88;
  undefined *puStack_80;
  undefined *puStack_78;
  long local_68;
  
  lVar2 = tpidr_el0;
  local_68 = *(long *)(lVar2 + 0x28);
  uVar4 = (**(code **)(*param_1 + 0x30))(param_1,"top/niunaijun/jnihook/jni/JniHook");
  puStack_a8 = PTR_LAB_0014f9b0;
  local_b0 = PTR_DAT_0014f9a8;
  puStack_98 = PTR_s__Ljava_lang_Class_Ljava_lang_ref_0014f9c0;
  puStack_a0 = PTR_s_setAccessible_0014f9b8;
  puStack_88 = PTR_s_setAccessible_0014f9d0;
  local_90 = PTR_LAB_0014f9c8;
  puStack_78 = PTR_LAB_0014f9e0;
  puStack_80 = PTR_s__Ljava_lang_Class_Ljava_lang_ref_0014f9d8;
  puStack_c8 = PTR_DAT_0014f990;
  local_d0 = PTR_s_nativeOffset_0014f988;
  puStack_b8 = PTR_s_nativeOffset2_0014f9a0;
  puStack_c0 = PTR_LAB_0014f998;
  iVar3 = (**(code **)(*param_1 + 0x6b8))(param_1,uVar4,&local_d0,4);
  if (iVar3 < 0) {
    __android_log_print(6,"NativeCore","jni register error.");
  }
  DAT_00158470 = param_2;
  uVar4 = (**(code **)(*param_1 + 0x30))(param_1,"top/niunaijun/jnihook/jni/JniHook");
  lVar5 = (**(code **)(*param_1 + 0x388))(param_1,uVar4,"nativeOffset",&DAT_0011237b);
  lVar6 = (**(code **)(*param_1 + 0x388))(param_1,uVar4,"nativeOffset2",&DAT_0011237b);
  uVar7 = (**(code **)(*param_1 + 0x480))(param_1,uVar4,"NATIVE_OFFSET",&DAT_001148e2);
  uVar8 = (**(code **)(*param_1 + 0x480))(param_1,uVar4,"NATIVE_OFFSET_2",&DAT_001148e2);
  uVar7 = (**(code **)(*param_1 + 0x60))(param_1,uVar4,uVar7,1);
  if (DAT_00158470 < 0x1d) {
    lVar10 = (**(code **)(*param_1 + 0x40))(param_1,uVar7);
  }
  else {
    uVar9 = (**(code **)(*param_1 + 0x30))(param_1,"java/lang/reflect/Field");
    uVar9 = (**(code **)(*param_1 + 0x108))(param_1,uVar9,"getArtField",&DAT_00112e6d);
    lVar10 = FUN_00124f54(param_1,uVar7,uVar9);
  }
  uVar7 = (**(code **)(*param_1 + 0x60))(param_1,uVar4,uVar8,1);
  if (DAT_00158470 < 0x1d) {
    iVar3 = (**(code **)(*param_1 + 0x40))(param_1,uVar7);
  }
  else {
    uVar8 = (**(code **)(*param_1 + 0x30))(param_1,"java/lang/reflect/Field");
    uVar8 = (**(code **)(*param_1 + 0x108))(param_1,uVar8,"getArtField",&DAT_00112e6d);
    iVar3 = FUN_00124f54(param_1,uVar7,uVar8);
  }
  DAT_00158478 = iVar3 - (int)lVar10;
  if (0x1c < DAT_00158470) {
    uVar7 = (**(code **)(*param_1 + 0x30))(param_1,"java/lang/reflect/Executable");
    uVar7 = (**(code **)(*param_1 + 0x2f0))(param_1,uVar7,"artMethod",&DAT_001142f1);
    uVar8 = (**(code **)(*param_1 + 0x48))(param_1,uVar4,lVar5,1);
    lVar5 = (**(code **)(*param_1 + 0x328))(param_1,uVar8,uVar7);
    if (0x1c < DAT_00158470) {
      uVar7 = (**(code **)(*param_1 + 0x30))(param_1,"java/lang/reflect/Executable");
      uVar7 = (**(code **)(*param_1 + 0x2f0))(param_1,uVar7,"artMethod",&DAT_001142f1);
      uVar4 = (**(code **)(*param_1 + 0x48))(param_1,uVar4,lVar6,1);
      lVar6 = (**(code **)(*param_1 + 0x328))(param_1,uVar4,uVar7);
    }
  }
  uVar13 = lVar6 - lVar5;
  uVar12 = (uint)uVar13;
  if (uVar12 != 0) {
    uVar15 = 0;
    do {
      if (*(undefined1 **)(lVar5 + uVar15 * 8) == &LAB_0014ad54) {
        DAT_00158490 = (uint)uVar15;
        if (DAT_00158490 != uVar12) {
          iVar3 = 0x10000019;
          uVar14 = 0x10000119;
          if (param_2 < 0x1d) {
            uVar14 = 0x119;
          }
          uVar1 = uVar14 | 0x200000;
          if (param_2 < 0x1f) {
            uVar1 = uVar14;
          }
          DAT_00158488 = -1;
          if (uVar12 < 2) goto code_r0x00124df0;
          lVar16 = (uVar13 & 0xffffffff) - 1;
          lVar6 = 4;
          goto LAB_00124dc0;
        }
        break;
      }
      uVar15 = uVar15 + 1;
    } while ((uVar13 & 0xffffffff) != uVar15);
  }
  pcVar11 = "init jni hook error. art_method_native_offset not found!";
  goto LAB_00124e64;
  while( true ) {
    lVar16 = lVar16 + -1;
    lVar6 = lVar6 + 4;
    if (lVar16 == 0) break;
LAB_00124dc0:
    if ((*(uint *)(lVar5 + lVar6) == uVar1) || (*(uint *)(lVar5 + lVar6) == uVar14)) {
      DAT_00158488 = (int)lVar6;
      if (-1 < DAT_00158488) goto LAB_00124e04;
      break;
    }
  }
code_r0x00124df0:
  __android_log_print(6,"NativeCore",
                      "init jni hook error. art_method_flags_offset not found! (lanjut tanpa flags method)"
                     );
LAB_00124e04:
  if (param_2 < 0x1d) {
    iVar3 = 0x19;
  }
  if (DAT_00158478 < 2) {
    if (DAT_00158478 != 1) {
LAB_00124eac:
      DAT_00158498 = (**(code **)(*param_1 + 0x30))(param_1,"top/niunaijun/jnihook/MethodUtils");
      DAT_001584a0 = (**(code **)(*param_1 + 0x388))
                               (param_1,DAT_00158498,"getDesc",
                                "(Ljava/lang/reflect/Method;)Ljava/lang/String;");
      DAT_001584a8 = (**(code **)(*param_1 + 0x388))
                               (param_1,DAT_00158498,"getDeclaringClass",
                                "(Ljava/lang/reflect/Method;)Ljava/lang/String;");
      DAT_001584b0 = (**(code **)(*param_1 + 0x388))
                               (param_1,DAT_00158498,"getMethodName",
                                "(Ljava/lang/reflect/Method;)Ljava/lang/String;");
      goto LAB_00124e6c;
    }
  }
  else {
    uVar12 = 1;
    lVar5 = 4;
    do {
      if (*(int *)(lVar10 + lVar5) == iVar3) {
        DAT_00158480 = (undefined4)lVar5;
        if (uVar12 != DAT_00158478) goto LAB_00124eac;
        break;
      }
      lVar5 = lVar5 + 4;
      uVar12 = uVar12 + 1;
    } while ((ulong)DAT_00158478 * 4 != lVar5);
  }
  pcVar11 = "init jni hook error. art_field_flags_offset not found!";
LAB_00124e64:
  __android_log_print(6,"NativeCore",pcVar11);
LAB_00124e6c:
  if (*(long *)(lVar2 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 00124f54 FUN_00124f54 */

void FUN_00124f54(long *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  long lVar1;
  long lVar2;
  undefined1 auStack_a0 [8];
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined1 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = auStack_a0;
  lVar1 = tpidr_el0;
  lVar2 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffd8;
  local_98 = param_4;
  uStack_90 = param_5;
  local_88 = param_6;
  uStack_80 = param_7;
  local_78 = param_8;
  local_70 = (undefined1 *)register0x00000008;
  (**(code **)(*param_1 + 0x1a8))();
  if (*(long *)(lVar1 + 0x28) != lVar2) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 00124ff0 DobbyHook */

undefined8 DobbyHook(long param_1,long param_2,undefined8 *param_3)

{
  undefined *puVar1;
  undefined4 uVar2;
  undefined8 uVar3;
  long lVar4;
  undefined4 *__s;
  undefined8 *puVar5;
  
  if (param_1 == 0) {
    uVar3 = 0xffffffff;
    log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                      "/Users/runner/work/Dobby/Dobby/source/InterceptRouting/Routing/FunctionInlineReplace/FunctionInlineReplaceExport.cc"
                      ,9,"DobbyHook");
    log_internal_impl(0xffffffff,"[!] function address is 0x0\n");
  }
  else {
    uVar3 = FUN_00126888();
    lVar4 = FUN_001268b8(uVar3,param_1);
    if ((lVar4 == 0) || (*(long *)(*(long *)(lVar4 + 0x10) + 0x30) != param_2)) {
      __s = operator_new(0x70);
      memset(__s,0,0x70);
      FUN_00126888();
      uVar2 = FUN_0012692c();
      *__s = uVar2;
      __s[1] = 1;
      *(long *)(__s + 2) = param_1;
      puVar5 = operator_new(0x40);
      *(undefined8 **)(__s + 4) = puVar5;
      puVar5[4] = 0;
      puVar5[5] = 0;
      puVar5[6] = 0;
      puVar5[7] = param_2;
      puVar1 = PTR_FUN_0014fbf0;
      *puVar5 = &PTR_FUN_0014fbe8;
      puVar5[1] = __s;
      (*(code *)puVar1)();
      (**(code **)*puVar5)(puVar5);
      uVar3 = FUN_00126888();
      FUN_001268f4(uVar3,__s);
      *param_3 = *(undefined8 *)(__s + 6);
      FUN_001252ac(puVar5);
      uVar3 = 0;
    }
    else {
      uVar3 = 0xffffffff;
      log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                        "/Users/runner/work/Dobby/Dobby/source/InterceptRouting/Routing/FunctionInlineReplace/FunctionInlineReplaceExport.cc"
                        ,0x14,"DobbyHook");
      log_internal_impl(0xffffffff,"[!] function %p already been hooked.\n",param_1);
    }
  }
  return uVar3;
}



/* 00125148 FUN_00125148 */

void FUN_00125148(void)

{
  return;
}



/* 0012514c FUN_0012514c */

undefined8 FUN_0012514c(long param_1)

{
  long lVar1;
  undefined8 uVar2;
  long *plVar3;
  
  uVar2 = FUN_0012609c(*(undefined8 *)(*(long *)(param_1 + 8) + 8));
  *(undefined8 *)(param_1 + 0x10) = uVar2;
  plVar3 = (long *)FUN_0012609c(0,0);
  *(long **)(param_1 + 0x18) = plVar3;
  FUN_001252b8(*(undefined8 *)(*(long *)(param_1 + 8) + 8),uVar2,plVar3);
  if (*plVar3 == 0) {
    return 0;
  }
  *(long *)(*(long *)(param_1 + 8) + 0x18) = *plVar3;
  memcpy((void *)(*(long *)(param_1 + 8) + 0x30),(void *)**(undefined8 **)(param_1 + 0x10),
         (*(undefined8 **)(param_1 + 0x10))[1]);
  lVar1 = *(long *)(param_1 + 8);
  uVar2 = **(undefined8 **)(param_1 + 0x10);
  *(undefined8 *)(lVar1 + 0x28) = (*(undefined8 **)(param_1 + 0x10))[1];
  *(undefined8 *)(lVar1 + 0x20) = uVar2;
  return 1;
}



/* 001251e0 FUN_001251e0 */

undefined8 FUN_001251e0(long param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  if (DAT_001584c0 != (long *)0x0) {
    (**(code **)(*DAT_001584c0 + 0x10))(DAT_001584c0,param_1,param_2,param_3);
  }
  if (*(long *)(param_1 + 0x28) == 0) {
    uVar1 = FUN_00126518(param_2,param_3);
    *(undefined8 *)(param_1 + 0x28) = uVar1;
    return 1;
  }
  return 1;
}



/* 001252ac FUN_001252ac */

void FUN_001252ac(long *param_1)

{
                    /* WARNING: Could not recover jumptable at 0x001252b4. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_1 + 0x10))();
  return;
}



/* 001252b8 FUN_001252b8 */

void FUN_001252b8(uint *param_1,ulong *param_2,undefined8 *param_3)

{
  uint *puVar1;
  uint uVar2;
  uint uVar3;
  int iVar4;
  undefined *puVar5;
  undefined8 *puVar6;
  long *plVar7;
  long lVar8;
  ulong uVar9;
  ulong uVar10;
  undefined ***local_e8;
  undefined **local_e0;
  undefined4 local_d8;
  undefined8 local_d4;
  undefined **local_c8;
  undefined4 local_c0;
  undefined8 local_bc;
  undefined **local_b0;
  undefined4 local_a8;
  undefined8 local_a4;
  undefined **local_98;
  undefined4 local_90;
  undefined8 local_8c;
  undefined **local_80;
  undefined8 *puStack_78;
  long *local_68;
  
  FUN_001263d0(&local_80,0);
  local_80 = &PTR_LAB_0014fa68;
                    /* try { // try from 001252fc to 00125303 has its CatchHandler @ 00125934 */
  puVar6 = operator_new(0x20);
  puVar5 = PTR_FUN_0014fcc8;
  *puVar6 = &PTR_LAB_0014fcb8;
                    /* try { // try from 0012531c to 00125323 has its CatchHandler @ 00125918 */
  (*(code *)puVar5)(puVar6,0x20);
  *puVar6 = &PTR_LAB_0014fa88;
  local_80 = &PTR_LAB_0014fa08;
  local_68 = (long *)0x0;
  uVar9 = *param_2;
  puVar1 = (uint *)((long)(int)param_2[1] + (long)param_1);
  puStack_78 = puVar6;
  do {
    if (puVar1 <= param_1) {
      local_e8 = &local_80;
                    /* try { // try from 00125878 to 0012588b has its CatchHandler @ 00125948 */
      FUN_00126424(&local_e8,uVar9);
      FUN_00125b18(&local_80);
                    /* try { // try from 0012588c to 00125893 has its CatchHandler @ 00125914 */
      puVar6 = (undefined8 *)FUN_001260c8(&local_80);
      iVar4 = *(int *)(puVar6 + 1);
      *param_3 = *puVar6;
      param_3[1] = (long)iVar4;
      if (puVar6 != (undefined8 *)0x0) {
        operator_delete(puVar6);
      }
      FUN_00125bcc(&local_80);
      return;
    }
    uVar3 = *param_1;
                    /* try { // try from 00125380 to 00125393 has its CatchHandler @ 001259c0 */
    plVar7 = (long *)FUN_0012640c(&local_80);
    (**(code **)(*plVar7 + 0x20))();
    if ((uVar3 & 0x3b000000) == 0x18000000) {
      uVar2 = uVar3 >> 3 & 0x1ffffc;
      uVar10 = uVar9 + (uint)((int)(uVar2 << 0xb) >> 0xb);
                    /* try { // try from 001253c0 to 0012541f has its CatchHandler @ 001259bc */
      FUN_00126508(&local_80,((uint)uVar10 & 0xffff) << 5 | 0xd2800011);
      FUN_00126508(&local_80,(uint)(uVar10 >> 0xb) & 0x1fffe0 | 0xf2a00011);
      uVar10 = uVar9 + ((long)((ulong)uVar2 << 0x2b) >> 0x2b);
      FUN_00126508(&local_80,(uint)(uVar10 >> 0x1b) & 0x1fffe0 | 0xf2c00011);
      FUN_00126508(&local_80,(uint)(uVar10 >> 0x2b) & 0x1fffe0 | 0xf2e00011);
      if (uVar3 >> 0x1e == 1) {
                    /* try { // try from 00125548 to 0012554f has its CatchHandler @ 001259b0 */
        FUN_00126508(&local_80,uVar3 & 0x1f | 0xf9400220);
      }
      else {
        if (uVar3 >> 0x1e != 0) {
                    /* try { // try from 001258d0 to 0012590f has its CatchHandler @ 00125910 */
          log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                            "/Users/runner/work/Dobby/Dobby/source/InstructionRelocation/arm64/ARM64InstructionRelocation.cc"
                            ,0x99,"GenRelocateCodeAndBranch");
          log_internal_impl(0xffffffff,"[!] %s\n\n","unimplemented code!!!");
                    /* WARNING: Subroutine does not return */
          abort();
        }
                    /* try { // try from 00125440 to 00125447 has its CatchHandler @ 001259ac */
        FUN_00126508(&local_80,uVar3 & 0x1f | 0xf9400220);
      }
    }
    else if ((uVar3 & 0x1f000000) == 0x10000000) {
      uVar2 = uVar3 & 0x1f;
      lVar8 = (ulong)(uVar3 >> 3 & 0x1ffffc | uVar3 >> 0x1d & 3) << 0x2b;
      if ((uVar3 & 0x9f000000) == 0x10000000) {
        uVar10 = uVar9 + (lVar8 >> 0x2b);
      }
      else {
        uVar10 = (uVar9 & 0xfffffffffffff000) + (lVar8 >> 0x1f);
      }
                    /* try { // try from 0012556c to 001255c3 has its CatchHandler @ 001259b8 */
      FUN_00126508(&local_80,uVar2 | ((uint)uVar10 & 0xffff) << 5 | 0xd2800000);
      FUN_00126508(&local_80,uVar2 | (uint)uVar10 >> 0xb & 0x1fffe0 | 0xf2a00000);
      FUN_00126508(&local_80,uVar2 | (uint)(uVar10 >> 0x1b) & 0x1fffe0 | 0xf2c00000);
      FUN_00126508(&local_80,uVar2 | (uint)(uVar10 >> 0x2b) & 0x1fffe0 | 0xf2e00000);
    }
    else if ((uVar3 & 0x7c000000) == 0x14000000) {
                    /* try { // try from 00125494 to 0012549b has its CatchHandler @ 001259b4 */
      puVar6 = operator_new(0x38);
      *puVar6 = 0;
                    /* try { // try from 001254a4 to 001254ab has its CatchHandler @ 0012598c */
      FUN_00127198(puVar6 + 1,8);
      *(undefined4 *)(puVar6 + 6) = 0;
      puVar6[5] = uVar9 + ((long)((ulong)uVar3 << 0x26) >> 0x24);
      if (local_68 == (long *)0x0) {
                    /* try { // try from 001254c4 to 001254cb has its CatchHandler @ 001259b4 */
        plVar7 = operator_new(0x20);
                    /* try { // try from 001254d0 to 001254d7 has its CatchHandler @ 00125964 */
        FUN_00127198(plVar7,8);
        local_68 = plVar7;
      }
                    /* try { // try from 001254e4 to 00125537 has its CatchHandler @ 001259b4 */
      (**(code **)(*local_68 + 0x40))(local_68,puVar6);
      local_90 = 0x11;
      local_98 = &PTR_LAB_0014faf8;
      local_8c = 0x4000000001;
      FUN_001259d4(&local_80,&local_98,puVar6);
      if (uVar3 >> 0x1a == 0x25) {
        FUN_00126508(&local_80,0xd63f0220);
      }
      else {
                    /* try { // try from 001256bc to 001256cb has its CatchHandler @ 001259b4 */
        FUN_00126508(&local_80,0xd61f0220);
      }
    }
    else if ((uVar3 & 0x7e000000) == 0x34000000) {
                    /* try { // try from 001256d0 to 001256d7 has its CatchHandler @ 001259a8 */
      puVar6 = operator_new(0x38);
      *puVar6 = 0;
                    /* try { // try from 001256e0 to 001256e7 has its CatchHandler @ 0012595c */
      FUN_00127198(puVar6 + 1,8);
      *(undefined4 *)(puVar6 + 6) = 0;
      puVar6[5] = uVar9 + ((long)((ulong)(uVar3 >> 3 & 0x1ffffc) << 0x2b) >> 0x2b);
      if (local_68 == (long *)0x0) {
                    /* try { // try from 00125708 to 0012570f has its CatchHandler @ 001259a8 */
        plVar7 = operator_new(0x20);
                    /* try { // try from 00125714 to 0012571b has its CatchHandler @ 00125954 */
        FUN_00127198(plVar7,8);
        local_68 = plVar7;
      }
                    /* try { // try from 00125728 to 0012578f has its CatchHandler @ 001259a8 */
      (**(code **)(*local_68 + 0x40))(local_68,puVar6);
      FUN_00126508(&local_80,uVar3 & 0xff00001f ^ 0x1000060);
      local_c0 = 0x11;
      local_c8 = &PTR_LAB_0014faf8;
      local_bc = 0x4000000001;
      FUN_001259d4(&local_80,&local_c8,puVar6);
      FUN_00126508(&local_80,0xd61f0220);
    }
    else if ((uVar3 & 0x7e000000) == 0x36000000) {
                    /* try { // try from 001255fc to 00125603 has its CatchHandler @ 00125980 */
      puVar6 = operator_new(0x38);
      *puVar6 = 0;
                    /* try { // try from 0012560c to 00125613 has its CatchHandler @ 00125960 */
      FUN_00127198(puVar6 + 1,8);
      *(undefined4 *)(puVar6 + 6) = 0;
      puVar6[5] = uVar9 + (long)(short)((ushort)(uVar3 >> 3) & 0xfffc);
      if (local_68 == (long *)0x0) {
                    /* try { // try from 00125630 to 00125637 has its CatchHandler @ 00125980 */
        plVar7 = operator_new(0x20);
                    /* try { // try from 0012563c to 00125643 has its CatchHandler @ 00125950 */
        FUN_00127198(plVar7,8);
        local_68 = plVar7;
      }
                    /* try { // try from 00125650 to 0012565b has its CatchHandler @ 00125980 */
      (**(code **)(*local_68 + 0x40))(local_68,puVar6);
                    /* try { // try from 0012566c to 001256b7 has its CatchHandler @ 00125988 */
      FUN_00126508(&local_80,uVar3 & 0xfff8001f ^ 0x1000060);
      local_a8 = 0x11;
      local_b0 = &PTR_LAB_0014faf8;
      local_a4 = 0x4000000001;
      FUN_001259d4(&local_80,&local_b0,puVar6);
      FUN_00126508(&local_80,0xd61f0220);
    }
    else if (uVar3 >> 0x19 == 0x2a) {
                    /* try { // try from 001257a0 to 001257a7 has its CatchHandler @ 00125984 */
      puVar6 = operator_new(0x38);
      *puVar6 = 0;
                    /* try { // try from 001257b0 to 001257b7 has its CatchHandler @ 00125958 */
      FUN_00127198(puVar6 + 1,8);
      *(undefined4 *)(puVar6 + 6) = 0;
      puVar6[5] = uVar9 + ((long)((ulong)(uVar3 >> 3 & 0x1ffffc) << 0x2b) >> 0x2b);
      if (local_68 == (long *)0x0) {
                    /* try { // try from 001257d8 to 001257df has its CatchHandler @ 00125984 */
        plVar7 = operator_new(0x20);
                    /* try { // try from 001257e4 to 001257eb has its CatchHandler @ 0012594c */
        FUN_00127198(plVar7,8);
        local_68 = plVar7;
      }
                    /* try { // try from 001257f8 to 0012585b has its CatchHandler @ 00125984 */
      (**(code **)(*local_68 + 0x40))(local_68,puVar6);
      FUN_00126508(&local_80,uVar3 & 0xff00001f ^ 0x61);
      local_d8 = 0x11;
      local_e0 = &PTR_LAB_0014faf8;
      local_d4 = 0x4000000001;
      FUN_001259d4(&local_80,&local_e0,puVar6);
      FUN_00126508(&local_80,0xd61f0220);
    }
    else {
                    /* try { // try from 00125860 to 0012586b has its CatchHandler @ 001259c0 */
      FUN_00126508(&local_80,uVar3);
    }
                    /* try { // try from 001255c4 to 001255cb has its CatchHandler @ 001259c0 */
    FUN_001263fc(&local_80);
    param_1 = param_1 + 1;
    uVar9 = uVar9 + 4;
  } while( true );
}



/* 001259d4 FUN_001259d4 */

void FUN_001259d4(long param_1,long param_2,long param_3)

{
  uint uVar1;
  int iVar2;
  int iVar3;
  undefined4 uVar4;
  ulong uVar5;
  undefined4 *puVar6;
  
  uVar5 = FUN_00126398(param_3);
  if ((uVar5 & 1) == 0) {
    uVar4 = (**(code **)(**(long **)(param_1 + 8) + 0x20))();
    puVar6 = operator_new(8);
    *puVar6 = uVar4;
    puVar6[1] = 0;
    FUN_00127234(param_3 + 8,puVar6);
    uVar5 = *(ulong *)(param_2 + 0xc);
    if ((8 < (uint)uVar5) || ((0x1c3U >> (ulong)((uint)uVar5 & 0x1f) & 1) == 0)) goto LAB_00125ad8;
    uVar1 = *(uint *)(&LAB_00114f70 +
                     (-(uVar5 >> 0x1f & 1) & 0xfffffffc00000000 | (uVar5 & 0xffffffff) << 2)) |
            *(uint *)(param_2 + 8);
  }
  else {
    iVar2 = FUN_001263a4(param_3);
    iVar3 = (**(code **)(**(long **)(param_1 + 8) + 0x20))(*(long **)(param_1 + 8));
    uVar5 = *(ulong *)(param_2 + 0xc);
    if ((8 < (uint)uVar5) || ((0x1c3U >> (ulong)((uint)uVar5 & 0x1f) & 1) == 0)) {
LAB_00125ad8:
      log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                        "/Users/runner/work/Dobby/Dobby/./source/core/modules/assembler/assembler-arm64.h"
                        ,0x1d2,&DAT_00112a7a);
      log_internal_impl(0xffffffff,"[!] %s\n\n","unreachable code!!!");
                    /* WARNING: Subroutine does not return */
      abort();
    }
    uVar1 = (iVar2 - iVar3) * 0x20 & 0x67ffffe0U | *(uint *)(param_2 + 8) |
            *(uint *)(&LAB_00114f70 +
                     (-(uVar5 >> 0x1f & 1) & 0xfffffffc00000000 | (uVar5 & 0xffffffff) << 2));
  }
  FUN_00126508(param_1,uVar1);
  return;
}



/* 00125b18 FUN_00125b18 */

void FUN_00125b18(long param_1)

{
  int iVar1;
  undefined4 uVar2;
  long lVar3;
  undefined8 uVar4;
  ulong uVar5;
  ulong uVar6;
  
  if ((*(long **)(param_1 + 0x18) != (long *)0x0) &&
     (iVar1 = (**(code **)(**(long **)(param_1 + 0x18) + 0x10))(), iVar1 != 0)) {
    uVar6 = 0;
    do {
      lVar3 = (**(code **)(**(long **)(param_1 + 0x18) + 0x38))
                        (*(long **)(param_1 + 0x18),uVar6 & 0xffffffff);
      uVar2 = (**(code **)(**(long **)(param_1 + 8) + 0x20))(*(long **)(param_1 + 8));
      FUN_001263c4(lVar3,uVar2);
      iVar1 = FUN_00127298(lVar3 + 8);
      if (iVar1 != 0) {
        uVar4 = FUN_0012640c(param_1);
        FUN_00125d08(lVar3,uVar4);
      }
      FUN_00126510(param_1,*(undefined8 *)(lVar3 + 0x28));
      uVar6 = uVar6 + 1;
      uVar5 = (**(code **)(**(long **)(param_1 + 0x18) + 0x10))();
    } while (uVar6 < (uVar5 & 0xffffffff));
  }
  return;
}



/* 00125bcc FUN_00125bcc */

void FUN_00125bcc(undefined8 *param_1)

{
  undefined *puVar1;
  long *plVar2;
  ulong uVar3;
  void *pvVar4;
  ulong uVar5;
  undefined8 *puVar6;
  
  plVar2 = (long *)param_1[3];
  *param_1 = &PTR_LAB_0014fa08;
  if (plVar2 != (long *)0x0) {
    uVar5 = 0;
    while( true ) {
                    /* try { // try from 00125c08 to 00125c0b has its CatchHandler @ 00125cb4 */
      uVar3 = (**(code **)(*plVar2 + 0x10))();
      plVar2 = (long *)param_1[3];
      if ((uVar3 & 0xffffffff) <= uVar5) break;
                    /* try { // try from 00125c20 to 00125c2b has its CatchHandler @ 00125cb0 */
      pvVar4 = (void *)(**(code **)(*plVar2 + 0x38))(plVar2,uVar5 & 0xffffffff);
      if (pvVar4 != (void *)0x0) {
        FUN_00125e14(pvVar4);
        operator_delete(pvVar4);
      }
      plVar2 = (long *)param_1[3];
      uVar5 = uVar5 + 1;
    }
    if (plVar2 != (long *)0x0) {
      FUN_001271e0(plVar2);
      operator_delete(plVar2);
    }
  }
  puVar6 = (undefined8 *)param_1[1];
  *param_1 = &PTR_LAB_0014fa68;
  puVar1 = PTR_FUN_0014fcc0;
  if (puVar6 != (undefined8 *)0x0) {
    *puVar6 = &PTR_LAB_0014fcb8;
                    /* try { // try from 00125c88 to 00125c8f has its CatchHandler @ 00125cac */
    (*(code *)puVar1)(puVar6);
    operator_delete(puVar6);
  }
  param_1[1] = 0;
  FUN_001263e8(param_1);
  return;
}



/* 00125ccc FUN_00125ccc */

int FUN_00125ccc(long param_1)

{
  return *(int *)(param_1 + 0x10) - *(int *)(param_1 + 8);
}



/* 00125d08 FUN_00125d08 */

void FUN_00125d08(long param_1,long param_2)

{
  long lVar1;
  int iVar2;
  int iVar3;
  uint uVar4;
  int *piVar5;
  ulong uVar6;
  undefined8 uVar7;
  ulong uVar8;
  
  if (param_2 == 0) {
    uVar7 = 0x4a;
LAB_00125dd0:
    log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                      "/Users/runner/work/Dobby/Dobby/./source/core/modules/assembler/assembler-arm64.h"
                      ,uVar7,"link_confused_instructions");
    log_internal_impl(0xffffffff,"[!] %s\n\n","unreachable code!!!");
                    /* WARNING: Subroutine does not return */
    abort();
  }
  lVar1 = param_1 + 8;
  iVar2 = FUN_00127298(lVar1);
  if (iVar2 != 0) {
    uVar8 = 0;
    do {
      piVar5 = (int *)FUN_00127228(lVar1,uVar8 & 0xffffffff);
      iVar3 = FUN_001263a4(param_1);
      iVar2 = *piVar5;
      uVar4 = FUN_00125ee8(param_2,iVar2);
      if (piVar5[1] != 0) {
        uVar7 = 0x5a;
        goto LAB_00125dd0;
      }
      FUN_00125ef4(param_2,*piVar5,
                   uVar4 & 0xff000000 | uVar4 & 0x1f | ((uint)(iVar3 - iVar2) >> 2 & 0x7ffff) << 5);
      uVar8 = uVar8 + 1;
      uVar6 = FUN_00127298(lVar1);
    } while (uVar8 < (uVar6 & 0xffffffff));
  }
  return;
}



/* 00125e14 FUN_00125e14 */

void FUN_00125e14(long param_1)

{
  ulong uVar1;
  void *pvVar2;
  ulong uVar3;
  
  param_1 = param_1 + 8;
                    /* try { // try from 00125e2c to 00125e33 has its CatchHandler @ 00125e74 */
  for (uVar3 = 0; uVar1 = FUN_00127298(param_1), uVar3 < (uVar1 & 0xffffffff); uVar3 = uVar3 + 1) {
                    /* try { // try from 00125e3c to 00125e47 has its CatchHandler @ 00125e70 */
    pvVar2 = (void *)FUN_00127228(param_1,uVar3 & 0xffffffff);
    if (pvVar2 != (void *)0x0) {
      operator_delete(pvVar2);
    }
  }
                    /* try { // try from 00125e54 to 00125e5b has its CatchHandler @ 00125e6c */
  FUN_001273bc(param_1);
  FUN_001271e0(param_1);
  return;
}



/* 00125e88 FUN_00125e88 */

void FUN_00125e88(undefined8 *param_1)

{
  undefined *puVar1;
  undefined8 *puVar2;
  
  puVar2 = (undefined8 *)param_1[1];
  *param_1 = &PTR_LAB_0014fa68;
  puVar1 = PTR_FUN_0014fcc0;
  if (puVar2 != (undefined8 *)0x0) {
    *puVar2 = &PTR_LAB_0014fcb8;
                    /* try { // try from 00125ec0 to 00125ec7 has its CatchHandler @ 00125ee4 */
    (*(code *)puVar1)(puVar2);
    operator_delete(puVar2);
  }
  param_1[1] = 0;
  FUN_001263e8(param_1);
  return;
}



/* 00125ee8 FUN_00125ee8 */

undefined4 FUN_00125ee8(long param_1,int param_2)

{
  return *(undefined4 *)(*(long *)(param_1 + 8) + (long)param_2);
}



/* 00125ef4 FUN_00125ef4 */

void FUN_00125ef4(long param_1,int param_2,undefined4 param_3)

{
  *(undefined4 *)(*(long *)(param_1 + 8) + (long)param_2) = param_3;
  return;
}



/* 00125f00 FUN_00125f00 */

void FUN_00125f00(long *param_1,undefined4 param_2)

{
  int iVar1;
  undefined4 *puVar2;
  
  iVar1 = (**(code **)(*param_1 + 0x20))();
  (**(code **)(*param_1 + 0x18))(param_1,iVar1 + 4);
  puVar2 = (undefined4 *)(**(code **)(*param_1 + 0x30))(param_1);
  *puVar2 = param_2;
  param_1[2] = param_1[2] + 4;
  return;
}



/* 00125f5c FUN_00125f5c */

void FUN_00125f5c(long *param_1,undefined8 param_2)

{
  int iVar1;
  undefined8 *puVar2;
  
  iVar1 = (**(code **)(*param_1 + 0x20))();
  (**(code **)(*param_1 + 0x18))(param_1,iVar1 + 8);
  puVar2 = (undefined8 *)(**(code **)(*param_1 + 0x30))(param_1);
  *puVar2 = param_2;
  param_1[2] = param_1[2] + 8;
  return;
}



/* 00125fb8 FUN_00125fb8 */

long * FUN_00125fb8(long *param_1)

{
  undefined *puVar1;
  undefined4 uVar2;
  int iVar3;
  int iVar4;
  long *plVar5;
  undefined8 uVar6;
  
  plVar5 = operator_new(0x20);
                    /* try { // try from 00125fd8 to 00125fff has its CatchHandler @ 00126088 */
  uVar2 = (**(code **)(*param_1 + 0x28))(param_1);
  puVar1 = PTR_FUN_0014fcc8;
  *plVar5 = (long)&PTR_LAB_0014fcb8;
  (*(code *)puVar1)(plVar5,uVar2);
  *plVar5 = (long)&PTR_LAB_0014fb48;
  uVar6 = (**(code **)(*param_1 + 0x38))(param_1);
  iVar3 = (**(code **)(*param_1 + 0x20))(param_1);
  iVar4 = (**(code **)(*plVar5 + 0x20))(plVar5);
  (**(code **)(*plVar5 + 0x18))(plVar5,iVar4 + iVar3);
  FUN_00126ff0(plVar5[2],uVar6,iVar3);
  plVar5[2] = plVar5[2] + (long)iVar3;
  return plVar5;
}



/* 0012609c FUN_0012609c */

void FUN_0012609c(undefined8 param_1,int param_2)

{
  undefined8 *puVar1;
  
  puVar1 = operator_new(0x10);
  *puVar1 = param_1;
  puVar1[1] = (long)param_2;
  return;
}



/* 001260c8 FUN_001260c8 */

long * FUN_001260c8(long *param_1)

{
  int iVar1;
  undefined4 uVar2;
  long *plVar3;
  long lVar4;
  long *plVar5;
  undefined8 uVar6;
  
  plVar3 = (long *)FUN_0012640c();
  lVar4 = (**(code **)*param_1)(param_1);
  iVar1 = (**(code **)(*plVar3 + 0x20))(plVar3);
  if (lVar4 == 0) {
    plVar5 = (long *)FUN_00126390(iVar1 + 4);
    if (plVar5 == (long *)0x0) {
      return (long *)0x0;
    }
    lVar4 = *plVar5;
    (**(code **)(*param_1 + 8))(param_1,lVar4);
  }
  else {
    plVar5 = operator_new(0x10);
    *plVar5 = lVar4;
    plVar5[1] = (long)iVar1;
  }
  uVar6 = (**(code **)(*plVar3 + 0x38))(plVar3);
  uVar2 = (**(code **)(*plVar3 + 0x20))(plVar3);
  CodePatch(lVar4,uVar6,uVar2);
  return plVar5;
}



/* 00126194 FUN_00126194 */

long * FUN_00126194(int param_1,int param_2)

{
  int iVar1;
  long *plVar2;
  long lVar3;
  void *pvVar4;
  long *plVar5;
  long lVar6;
  undefined **local_58 [3];
  
  if (DAT_001584b8 == (long *)0x0) {
    plVar2 = operator_new(0x20);
                    /* try { // try from 001261c8 to 001261cf has its CatchHandler @ 00126348 */
    FUN_00127198(plVar2,8);
    DAT_001584b8 = plVar2;
  }
  local_58[0] = &PTR_LAB_0014fc48;
  FUN_00127024(local_58,DAT_001584b8);
  lVar6 = (long)param_1;
  do {
                    /* try { // try from 001261f4 to 001261fb has its CatchHandler @ 0012636c */
    plVar2 = (long *)FUN_00127068(local_58);
    if (plVar2 == (long *)0x0) {
                    /* try { // try from 0012622c to 00126233 has its CatchHandler @ 00126344 */
      iVar1 = FUN_001266d8();
                    /* try { // try from 00126234 to 00126243 has its CatchHandler @ 00126360 */
      lVar3 = FUN_001266ec(0,iVar1,param_2);
      if (lVar3 == 0) {
                    /* try { // try from 001262cc to 001262ff has its CatchHandler @ 00126360 */
        log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                          "/Users/runner/work/Dobby/Dobby/source/MemoryAllocator/MemoryArena.cc",
                          0x22,"AllocateChunk");
        log_internal_impl(0xffffffff,"[!] Failed to alloc page\n");
        plVar5 = (long *)0x0;
        goto LAB_00126304;
      }
                    /* try { // try from 0012624c to 0012626f has its CatchHandler @ 00126364 */
      plVar2 = operator_new(0x28);
      plVar2[1] = (long)iVar1;
      plVar2[2] = lVar3;
      *plVar2 = lVar3;
      *(int *)(plVar2 + 3) = param_2;
      pvVar4 = operator_new(0x20);
                    /* try { // try from 00126274 to 0012627b has its CatchHandler @ 00126334 */
      FUN_00127198(pvVar4,8);
      plVar5 = DAT_001584b8;
      plVar2[4] = (long)pvVar4;
                    /* try { // try from 0012628c to 00126293 has its CatchHandler @ 00126364 */
      (**(code **)(*plVar5 + 0x40))(plVar5,plVar2);
      break;
    }
  } while (((int)plVar2[3] != param_2) ||
          ((ulong)(plVar2[1] + *plVar2) <= (ulong)(plVar2[2] + lVar6)));
                    /* try { // try from 00126294 to 001262bb has its CatchHandler @ 00126368 */
  plVar5 = operator_new(0x10);
  *plVar5 = plVar2[2];
  plVar5[1] = lVar6;
  (**(code **)(*(long *)plVar2[4] + 0x40))((long *)plVar2[4],plVar5);
  plVar2[2] = plVar2[2] + lVar6;
LAB_00126304:
  local_58[0] = &PTR_LAB_0014fc48;
                    /* try { // try from 00126310 to 00126317 has its CatchHandler @ 0012635c */
  (*(code *)PTR_FUN_0014fc50)(local_58);
  return plVar5;
}



/* 00126390 FUN_00126390 */

void FUN_00126390(undefined8 param_1)

{
  FUN_00126194(param_1,4);
  return;
}



/* 00126398 FUN_00126398 */

uint FUN_00126398(uint *param_1)

{
  return *param_1 >> 0x1f;
}



/* 001263a4 FUN_001263a4 */

uint FUN_001263a4(uint *param_1)

{
  uint uVar1;
  uint uVar2;
  
  uVar2 = *param_1;
  if ((int)uVar2 < 0) {
    return ~uVar2;
  }
  uVar1 = 0;
  if (uVar2 != 0) {
    uVar1 = uVar2 - 1;
  }
  return uVar1;
}



/* 001263c4 FUN_001263c4 */

void FUN_001263c4(uint *param_1,uint param_2)

{
  *param_1 = ~param_2;
  return;
}



/* 001263d0 FUN_001263d0 */

void FUN_001263d0(undefined8 *param_1,undefined8 param_2)

{
  param_1[1] = 0;
  param_1[2] = param_2;
  *param_1 = &PTR_LAB_0014fbb8;
  return;
}



/* 001263e8 FUN_001263e8 */

void FUN_001263e8(undefined8 *param_1)

{
  *param_1 = &PTR_LAB_0014fbb8;
  param_1[1] = 0;
  return;
}



/* 001263fc FUN_001263fc */

void FUN_001263fc(long param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00126408. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(**(long **)(param_1 + 8) + 0x20))();
  return;
}



/* 0012640c FUN_0012640c */

undefined8 FUN_0012640c(long param_1)

{
  return *(undefined8 *)(param_1 + 8);
}



/* 00126414 FUN_00126414 */

void FUN_00126414(long param_1,undefined8 param_2)

{
  *(undefined8 *)(param_1 + 0x10) = param_2;
  return;
}



/* 00126424 FUN_00126424 */

void FUN_00126424(long *param_1,undefined8 param_2)

{
  undefined4 uVar1;
  int iVar2;
  undefined8 uVar3;
  long lVar4;
  undefined **local_60;
  undefined4 local_58;
  undefined8 local_54;
  undefined8 local_48;
  undefined1 auStack_40 [32];
  
  lVar4 = *param_1;
  local_48 = 0;
  FUN_00127198(auStack_40,8);
  local_58 = 0x11;
  local_60 = &PTR_LAB_0014faf8;
  local_54 = 0x4000000001;
                    /* try { // try from 00126474 to 001264db has its CatchHandler @ 001264f4 */
  FUN_001259d4(lVar4,&local_60,&local_48);
  FUN_00126508(lVar4,0xd61f0220);
  uVar1 = (**(code **)(**(long **)(lVar4 + 8) + 0x20))();
  FUN_001263c4(&local_48,uVar1);
  iVar2 = FUN_00127298(auStack_40);
  if (iVar2 != 0) {
    uVar3 = FUN_0012640c(lVar4);
    FUN_00125d08(&local_48,uVar3);
  }
  FUN_00126510(lVar4,param_2);
  FUN_00125e14(&local_48);
  return;
}



/* 00126508 FUN_00126508 */

void FUN_00126508(long param_1)

{
  FUN_00125f00(*(undefined8 *)(param_1 + 8));
  return;
}



/* 00126510 FUN_00126510 */

void FUN_00126510(long param_1)

{
  FUN_00125f5c(*(undefined8 *)(param_1 + 8));
  return;
}



/* 00126518 FUN_00126518 */

undefined8 FUN_00126518(ulong param_1,ulong param_2)

{
  ulong uVar1;
  undefined *puVar2;
  undefined8 *puVar3;
  long *plVar4;
  undefined8 uVar5;
  ulong uVar6;
  undefined ***local_48;
  undefined **local_40;
  undefined8 *puStack_38;
  undefined8 local_28;
  
  FUN_001263d0(&local_40,param_1);
  local_40 = &PTR_LAB_0014fa68;
                    /* try { // try from 00126548 to 0012654f has its CatchHandler @ 00126664 */
  puVar3 = operator_new(0x20);
  puVar2 = PTR_FUN_0014fcc8;
  *puVar3 = &PTR_LAB_0014fcb8;
                    /* try { // try from 00126568 to 0012656f has its CatchHandler @ 00126648 */
  (*(code *)puVar2)(puVar3,0x20);
  uVar1 = param_1 - param_2;
  uVar6 = -uVar1;
  if (-1 < (long)uVar1) {
    uVar6 = uVar1;
  }
  *puVar3 = &PTR_LAB_0014fa88;
  local_40 = &PTR_LAB_0014fa08;
  local_28 = 0;
  puStack_38 = puVar3;
  if (uVar6 >> 0x20 == 0) {
    uVar6 = (param_2 & 0xfffffffffffff000) - (param_1 & 0xfffffffffffff000);
                    /* try { // try from 001265cc to 001265f7 has its CatchHandler @ 00126678 */
    FUN_00126508(&local_40,(uint)(uVar6 >> 9) & 0xffffe0 | (int)(uVar6 >> 0xc) << 0x1d | 0x90000011)
    ;
    FUN_00126508(&local_40,((uint)param_2 & 0xfff) << 10 | 0x91000231);
    FUN_00126508(&local_40,0xd61f0220);
  }
  else {
    local_48 = &local_40;
                    /* try { // try from 00126604 to 0012660f has its CatchHandler @ 00126644 */
    FUN_00126424(&local_48,param_2);
  }
                    /* try { // try from 00126610 to 00126623 has its CatchHandler @ 0012667c */
  plVar4 = (long *)FUN_0012640c(&local_40);
  uVar5 = (**(code **)(*plVar4 + 0x40))();
  FUN_00125bcc(&local_40);
  return uVar5;
}



/* 00126690 FUN_00126690 */

void FUN_00126690(long *param_1)

{
  undefined4 uVar1;
  
  (**(code **)(*param_1 + 0x18))();
  uVar1 = (**(code **)(*(long *)param_1[5] + 0x20))();
  FUN_0012514c(param_1,uVar1);
  return;
}



/* 001266d8 FUN_001266d8 */

void FUN_001266d8(void)

{
  sysconf(0x27);
  return;
}



/* 001266ec FUN_001266ec */

void * FUN_001266ec(void *param_1,int param_2,uint param_3)

{
  void *pvVar1;
  void *pvVar2;
  int __flags;
  
  if (4 < param_3) {
    log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                      "/Users/runner/work/Dobby/Dobby/source/UserMode/UnifiedInterface/platform-posix.cc"
                      ,0x79,"GetProtectionFromMemoryPermission");
    log_internal_impl(0xffffffff,"[!] %s\n\n","unreachable code!!!");
                    /* WARNING: Subroutine does not return */
    abort();
  }
  __flags = 0x22;
  if (param_1 != (void *)0x0) {
    __flags = 0x32;
  }
  pvVar2 = mmap(param_1,(long)param_2,*(int *)(&DAT_00115000 + (long)(int)param_3 * 4),__flags,-1,0)
  ;
  pvVar1 = (void *)0x0;
  if (pvVar2 != (void *)0xffffffffffffffff) {
    pvVar1 = pvVar2;
  }
  return pvVar1;
}



/* 00126774 CodePatch */

undefined8 CodePatch(ulong param_1,void *param_2,uint param_3)

{
  void *__dest;
  long lVar1;
  size_t __len;
  void *__addr;
  
  lVar1 = sysconf(0x27);
  __len = (size_t)(int)lVar1;
  __addr = (void *)(-__len & param_1);
  mprotect(__addr,__len,7);
  __dest = (void *)((long)__addr + (long)((int)param_1 - (int)__addr));
  memcpy(__dest,param_2,(ulong)param_3);
  mprotect(__addr,__len,5);
  FUN_001267fc(__dest,(long)__dest + (ulong)param_3);
  return 0;
}



/* 001267fc FUN_001267fc */

void FUN_001267fc(ulong param_1,ulong param_2)

{
  ulong uVar1;
  uint uVar2;
  uint uVar3;
  ulong uVar4;
  
  if (DAT_001584c8 == 0) {
    DAT_001584c8 = ctr_el0;
    uVar2 = (uint)DAT_001584c8;
  }
  else {
    uVar2 = (uint)DAT_001584c8;
  }
  uVar3 = (uint)DAT_001584c8;
  if ((uVar2 >> 0x1c & 1) == 0) {
    uVar4 = (ulong)(uint)(4 << (ulong)(uVar3 >> 0x10 & 0xf));
    for (uVar1 = -uVar4 & param_1; uVar1 < param_2; uVar1 = uVar1 + uVar4) {
      DC_CVAU(uVar1);
    }
  }
  DataSynchronizationBarrier(2,3,0);
  if ((uVar3 >> 0x1d & 1) == 0) {
    uVar1 = (ulong)(uint)(4 << (ulong)(uVar3 & 0xf));
    for (param_1 = -uVar1 & param_1; param_1 < param_2; param_1 = param_1 + uVar1) {
      IC_IVAU(param_1);
    }
  }
  InstructionSynchronizationBarrier();
  return;
}



/* 00126888 FUN_00126888 */

void FUN_00126888(void)

{
  void *pvVar1;
  
  if (DAT_001584d0 == (void *)0x0) {
    pvVar1 = operator_new(0x10);
    DAT_001584d0 = pvVar1;
    *(void **)pvVar1 = pvVar1;
    *(void **)((long)pvVar1 + 8) = pvVar1;
    return;
  }
  return;
}



/* 001268b8 FUN_001268b8 */

long FUN_001268b8(long *param_1,long param_2)

{
  long lVar1;
  long *plVar2;
  
  plVar2 = (long *)*param_1;
  while( true ) {
    if (plVar2 == param_1) {
      return 0;
    }
    if (*(long *)(plVar2[2] + 8) == param_2) break;
    plVar2 = (long *)*plVar2;
  }
  lVar1 = 0;
  if (plVar2 != (long *)0x0) {
    lVar1 = plVar2[2];
  }
  return lVar1;
}



/* 001268f4 FUN_001268f4 */

void FUN_001268f4(long *param_1,long param_2)

{
  long *plVar1;
  long lVar2;
  
  plVar1 = operator_new(0x18);
  plVar1[2] = param_2;
  lVar2 = *param_1;
  *(long **)(lVar2 + 8) = plVar1;
  *plVar1 = lVar2;
  plVar1[1] = (long)param_1;
  *param_1 = (long)plVar1;
  return;
}



/* 0012692c FUN_0012692c */

int FUN_0012692c(long *param_1)

{
  int iVar1;
  long *plVar2;
  
  plVar2 = (long *)*param_1;
  if (plVar2 == param_1) {
    return 0;
  }
  iVar1 = 0;
  do {
    plVar2 = (long *)*plVar2;
    iVar1 = iVar1 + 1;
  } while (plVar2 != param_1);
  return iVar1;
}



/* 0012695c FUN_0012695c */

int FUN_0012695c(undefined8 *param_1)

{
  ulong uVar1;
  char *__s;
  char cVar2;
  int iVar3;
  FILE *__stream;
  void *pvVar4;
  size_t sVar5;
  undefined8 uVar6;
  long lVar7;
  ulong uVar8;
  void *__src;
  ulong uVar9;
  void *__dest;
  void *__dest_00;
  char acStack_ca8 [1024];
  int *local_8a8;
  int local_89c;
  long local_898;
  uchar local_890 [4];
  uchar local_88c [4];
  undefined4 local_888;
  undefined1 local_884;
  ulong uStack_880;
  ulong uStack_878;
  int *local_870;
  char acStack_865 [2049];
  char local_64;
  
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  __stream = fopen("/proc/self/maps","r");
  iVar3 = 0;
  if (__stream != (FILE *)0x0) {
    iVar3 = feof(__stream);
    if (iVar3 == 0) {
      do {
        while( true ) {
          fgets(acStack_865 + 1,0x800,__stream);
          sVar5 = strlen(acStack_865 + 1);
          if ((sVar5 == 0x800) && (local_64 != '\n')) {
            while (iVar3 = getc(__stream), iVar3 != 10) {
              if (iVar3 == -1) goto LAB_00126c4c;
            }
          }
          local_884 = 0;
          local_888 = 0;
          local_88c[0] = '\0';
          local_890[0] = '\0';
          local_898 = 0;
          local_89c = 0;
          iVar3 = sscanf(acStack_865 + 1,"%lx-%lx %4c %lx %hhx:%hhx %ld %n",(ulong *)&local_870,
                         &uStack_878,(uchar *)&local_888,&uStack_880,local_88c,local_890,&local_898,
                         &local_89c);
          if (iVar3 < 7) {
                    /* try { // try from 00126c74 to 00126cab has its CatchHandler @ 00126cc4 */
            log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                              "/Users/runner/work/Dobby/Dobby/source/UserMode/PlatformUtil/Linux/ProcessRuntimeUtility.cc"
                              ,0x8d,"get_process_map_with_proc_maps");
            log_internal_impl(0xffffffff,"[!] /proc/self/maps parse failed!\n");
                    /* WARNING: Subroutine does not return */
            abort();
          }
          iVar3 = strcmp((char *)&local_888,"r--p");
          if (((iVar3 == 0) || (iVar3 = strcmp((char *)&local_888,"r-xp"), iVar3 == 0)) &&
             (*local_870 == 0x464c457f)) break;
LAB_00126c40:
          iVar3 = feof(__stream);
joined_r0x00126b70:
          if (iVar3 != 0) goto LAB_00126c4c;
        }
        __s = acStack_865 + (long)local_89c + 1;
        cVar2 = *__s;
        if (((cVar2 == '\0') || (cVar2 == '\n')) || (cVar2 == '[')) goto LAB_00126c40;
        sVar5 = strlen(__s);
        if (__s[sVar5 - 1] == '\n') {
          __s[sVar5 - 1] = '\0';
        }
        strncpy(acStack_ca8,__s,0x400);
        pvVar4 = (void *)param_1[1];
        local_8a8 = local_870;
        if (pvVar4 == (void *)param_1[2]) {
          __src = (void *)*param_1;
          sVar5 = (long)pvVar4 - (long)__src;
          uVar9 = 0x3f80fe03f80fe0;
          uVar1 = ((long)sVar5 >> 3) * -0x7f01fc07f01fc07f + 1;
          if (0x3f80fe03f80fe0 < uVar1) {
                    /* try { // try from 00126cac to 00126cb3 has its CatchHandler @ 00126cb4 */
            uVar6 = FUN_00126d80(param_1);
                    /* catch() { ... } // from try @ 00126cac with catch @ 00126cb4 */
            pvVar4 = (void *)*param_1;
            if (pvVar4 != (void *)0x0) {
              param_1[1] = pvVar4;
              operator_delete(pvVar4);
            }
                    /* WARNING: Subroutine does not return */
            FUN_00146fcc(uVar6);
          }
          lVar7 = (long)param_1[2] - (long)__src >> 3;
          if ((ulong)(lVar7 * -0x7f01fc07f01fc07f) < 0x1fc07f01fc07f0) {
            uVar8 = lVar7 * 0x1fc07f01fc07f02;
            uVar9 = uVar1;
            if (uVar1 <= uVar8) {
              uVar9 = uVar8;
            }
            if (uVar9 != 0) goto LAB_00126ad4;
            pvVar4 = (void *)0x0;
          }
          else {
LAB_00126ad4:
                    /* try { // try from 00126adc to 00126adf has its CatchHandler @ 00126cd4 */
            pvVar4 = operator_new(uVar9 * 0x408);
          }
          __dest = (void *)((long)pvVar4 + ((long)sVar5 >> 3) * 8);
          memcpy(__dest,acStack_ca8,0x408);
          lVar7 = SUB168(SEXT816((long)sVar5) * SEXT816(-0xfe03f80fe03f81),8);
          __dest_00 = (void *)((long)__dest + ((lVar7 >> 2) - (lVar7 >> 0x3f)) * 0x408);
          if (0 < (long)sVar5) {
            memcpy(__dest_00,__src,sVar5);
          }
          *param_1 = __dest_00;
          param_1[1] = (long)__dest + 0x408;
          param_1[2] = (void *)((long)pvVar4 + uVar9 * 0x408);
          if (__src == (void *)0x0) goto LAB_00126c40;
          operator_delete(__src);
          iVar3 = feof(__stream);
          goto joined_r0x00126b70;
        }
        memcpy(pvVar4,acStack_ca8,0x408);
        param_1[1] = param_1[1] + 0x408;
        iVar3 = feof(__stream);
      } while (iVar3 == 0);
    }
LAB_00126c4c:
    iVar3 = fclose(__stream);
  }
  return iVar3;
}



/* 00126cf0 FUN_00126cf0 */

void FUN_00126cf0(char *param_1,char *param_2)

{
  char *pcVar1;
  void *__src;
  void *local_48;
  void *local_40;
  
  FUN_0012695c(&local_48);
  if (local_48 != local_40) {
    __src = local_48;
    do {
      memcpy(param_1,__src,0x408);
      pcVar1 = strstr(param_1,param_2);
      if (pcVar1 != (char *)0x0) goto LAB_00126d5c;
      __src = (void *)((long)__src + 0x408);
    } while (local_40 != __src);
  }
  memset(param_1,0,0x408);
LAB_00126d5c:
  if (local_48 != (void *)0x0) {
    local_40 = local_48;
    operator_delete(local_48);
  }
  return;
}



/* 00126d80 FUN_00126d80 */

void FUN_00126d80(void)

{
  logic_error *this;
  
  this = (logic_error *)__cxa_allocate_exception(0x10);
                    /* try { // try from 00126d94 to 00126d9f has its CatchHandler @ 00126dc8 */
  std::logic_error::logic_error(this,"vector");
  *(undefined **)this = PTR_vtable_00153aa8 + 0x10;
                    /* WARNING: Subroutine does not return */
  __cxa_throw(this,PTR_typeinfo_00153a98,PTR__invalid_argument_00153aa0);
}



/* 00126ddc log_set_level */

void log_set_level(undefined4 param_1)

{
  DAT_00158248 = param_1;
  return;
}



/* 00126de8 log_switch_to_syslog */

void log_switch_to_syslog(void)

{
  DAT_001584d8 = 1;
  return;
}



/* 00126df8 log_switch_to_file */

void log_switch_to_file(char *param_1)

{
  DAT_001584dc = 1;
  DAT_001584e0 = strdup(param_1);
  DAT_001584e8 = fopen(DAT_001584e0,"a+");
  return;
}



/* 00126e30 log_internal_impl */

undefined8
log_internal_impl(uint param_1,char *param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  size_t sVar1;
  FILE *__s;
  undefined8 local_4e0;
  undefined8 uStack_4d8;
  undefined8 local_4d0;
  undefined8 uStack_4c8;
  undefined8 local_4c0;
  undefined8 uStack_4b8;
  undefined1 *local_4b0;
  undefined1 **ppuStack_4a8;
  undefined8 *puStack_4a0;
  undefined8 uStack_498;
  undefined1 *local_490;
  undefined1 **ppuStack_488;
  undefined8 *puStack_480;
  undefined8 uStack_478;
  undefined1 *local_470;
  undefined1 **ppuStack_468;
  undefined8 *puStack_460;
  undefined8 uStack_458;
  char acStack_450 [1024];
  
  if (DAT_00158248 <= param_1) {
    local_4e0 = param_3;
    uStack_4d8 = param_4;
    local_4d0 = param_5;
    uStack_4c8 = param_6;
    local_4c0 = param_7;
    uStack_4b8 = param_8;
    if (DAT_001584dc == 1) {
      if ((DAT_001584e8 == (FILE *)0x0) &&
         ((DAT_001584e0 == (char *)0x0 ||
          (DAT_001584e8 = fopen(DAT_001584e0,"a+"), DAT_001584e8 == (FILE *)0x0)))) {
        uStack_478 = 0xffffff80ffffffd0;
        local_490 = (undefined1 *)register0x00000008;
        ppuStack_488 = &local_4b0;
        puStack_480 = &local_4e0;
        vprintf(param_2,&local_490);
      }
      else {
        memset(acStack_450,0,0x400);
        uStack_458 = 0xffffff80ffffffd0;
        local_470 = (undefined1 *)register0x00000008;
        ppuStack_468 = &local_4b0;
        puStack_460 = &local_4e0;
        vsnprintf(acStack_450,0x3ff,param_2,&local_470);
        sVar1 = strlen(acStack_450);
        sVar1 = fwrite(acStack_450,1,sVar1 + 1,DAT_001584e8);
        if ((sVar1 == 0xffffffffffffffff) &&
           ((DAT_001584e8 = (FILE *)0x0, DAT_001584e0 != (char *)0x0 &&
            (__s = fopen(DAT_001584e0,"a+"), DAT_001584e8 = __s, __s != (FILE *)0x0)))) {
          sVar1 = strlen(acStack_450);
          fwrite(acStack_450,1,sVar1 + 1,__s);
        }
        fflush(DAT_001584e8);
      }
    }
    if (((DAT_001584d8 & 1) == 0) && ((DAT_001584dc & 1) == 0)) {
      uStack_498 = 0xffffff80ffffffd0;
      local_4b0 = (undefined1 *)register0x00000008;
      ppuStack_4a8 = &local_4b0;
      puStack_4a0 = &local_4e0;
      __android_log_vprint(4,"Dobby",param_2,&local_4b0);
    }
  }
  return 0;
}



/* 00126ff0 FUN_00126ff0 */

void FUN_00126ff0(void *param_1,void *param_2,int param_3)

{
  memcpy(param_1,param_2,(long)param_3);
  return;
}



/* 00126ff8 FUN_00126ff8 */

void FUN_00126ff8(void *param_1,int param_2,int param_3)

{
  memset(param_1,param_2,(long)param_3);
  return;
}



/* 00127000 FUN_00127000 */

void FUN_00127000(int param_1)

{
  malloc((long)param_1);
  return;
}



/* 00127024 FUN_00127024 */

undefined8 FUN_00127024(long param_1,long *param_2)

{
  undefined8 uVar1;
  
  uVar1 = FUN_00127000(4);
  *(undefined8 *)(param_1 + 0x10) = uVar1;
  (**(code **)(*param_2 + 0x28))(param_2,uVar1);
  *(long **)(param_1 + 8) = param_2;
  return 1;
}



/* 00127068 FUN_00127068 */

undefined8 FUN_00127068(long param_1)

{
  undefined8 local_8;
  
  (**(code **)(**(long **)(param_1 + 8) + 0x30))
            (*(long **)(param_1 + 8),*(undefined8 *)(param_1 + 0x10),&local_8);
  return local_8;
}



/* 00127090 FUN_00127090 */

void FUN_00127090(long param_1)

{
  if (*(void **)(param_1 + 0x10) != (void *)0x0) {
    free(*(void **)(param_1 + 0x10));
    *(undefined8 *)(param_1 + 0x10) = 0;
  }
  return;
}



/* 001270b4 FUN_001270b4 */

undefined8 FUN_001270b4(long param_1,int param_2)

{
  undefined8 uVar1;
  
  if (param_2 == 0) {
    return 0;
  }
  uVar1 = FUN_00127000(param_2);
  *(undefined8 *)(param_1 + 8) = uVar1;
  *(undefined8 *)(param_1 + 0x10) = uVar1;
  *(int *)(param_1 + 0x18) = param_2;
  return 1;
}



/* 001270f0 FUN_001270f0 */

uint FUN_001270f0(long param_1,uint param_2)

{
  long lVar1;
  uint uVar2;
  ulong uVar3;
  
  uVar2 = *(uint *)(param_1 + 0x18);
  if (uVar2 < param_2) {
    uVar2 = param_2 + (param_2 >> 1);
    lVar1 = FUN_00127000(uVar2);
    if (lVar1 == 0) {
      uVar2 = 0;
    }
    else {
      FUN_00126ff8(lVar1,0x41,uVar2);
      uVar3 = *(long *)(param_1 + 0x10) - *(long *)(param_1 + 8);
      FUN_00126ff0(lVar1,*(long *)(param_1 + 8),uVar3 & 0xffffffff);
      free(*(void **)(param_1 + 8));
      *(long *)(param_1 + 8) = lVar1;
      *(ulong *)(param_1 + 0x10) = lVar1 + (uVar3 & 0xffffffff);
      *(uint *)(param_1 + 0x18) = uVar2;
    }
  }
  return uVar2;
}



/* 00127174 FUN_00127174 */

void FUN_00127174(long param_1)

{
  if (*(void **)(param_1 + 8) != (void *)0x0) {
    free(*(void **)(param_1 + 8));
    *(undefined8 *)(param_1 + 8) = 0;
  }
  return;
}



/* 00127198 FUN_00127198 */

void FUN_00127198(undefined8 *param_1,int param_2)

{
  undefined8 uVar1;
  
  param_1[1] = &PTR_LAB_0014fd80;
  *param_1 = &PTR_LAB_0014fd28;
  uVar1 = FUN_00127000(param_2 << 3);
  param_1[2] = uVar1;
  *(undefined4 *)(param_1 + 3) = 0;
  *(int *)((long)param_1 + 0x1c) = param_2;
  return;
}



/* 001271e0 FUN_001271e0 */

void FUN_001271e0(undefined8 *param_1)

{
  param_1[1] = &PTR_LAB_0014fd80;
  *param_1 = &PTR_LAB_0014fd28;
  if ((void *)param_1[2] != (void *)0x0) {
                    /* try { // try from 00127214 to 00127217 has its CatchHandler @ 00127224 */
    free((void *)param_1[2]);
    param_1[2] = 0;
  }
  return;
}



/* 00127228 FUN_00127228 */

undefined8 FUN_00127228(long param_1,uint param_2)

{
  return *(undefined8 *)(*(long *)(param_1 + 0x10) + (ulong)param_2 * 8);
}



/* 00127234 FUN_00127234 */

undefined8 FUN_00127234(long *param_1,undefined8 param_2)

{
  uint uVar1;
  uint uVar2;
  
  uVar1 = *(uint *)(param_1 + 3);
  uVar2 = uVar1 + 1;
  if (*(uint *)((long)param_1 + 0x1c) < uVar2) {
    uVar1 = (**(code **)(*param_1 + 0x20))(param_1,uVar2);
    if (uVar1 < uVar2) {
      return 0;
    }
    uVar1 = *(uint *)(param_1 + 3);
    uVar2 = uVar1 + 1;
  }
  *(undefined8 *)(param_1[2] + (ulong)uVar1 * 8) = param_2;
  *(uint *)(param_1 + 3) = uVar2;
  return 1;
}



/* 00127298 FUN_00127298 */

undefined4 FUN_00127298(long param_1)

{
  return *(undefined4 *)(param_1 + 0x18);
}



/* 001273bc FUN_001273bc */

void FUN_001273bc(long param_1)

{
  if (*(void **)(param_1 + 0x10) != (void *)0x0) {
    free(*(void **)(param_1 + 0x10));
    *(undefined8 *)(param_1 + 0x10) = 0;
  }
  return;
}



/* 001273e4 linker_dlopen */

void linker_dlopen(undefined8 param_1,undefined4 param_2)

{
  undefined8 uVar1;
  
  if (DAT_001584f0 == (code *)0x0) {
    DAT_001584f0 = (code *)DobbySymbolResolver(0,"__loader_dlopen");
  }
  uVar1 = dlsym(0,&DAT_0011237f);
                    /* WARNING: Could not recover jumptable at 0x0012743c. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (*DAT_001584f0)(param_1,param_2,uVar1);
  return;
}



/* 00127458 FUN_00127458 */

void FUN_00127458(void)

{
  logic_error *this;
  
  this = (logic_error *)__cxa_allocate_exception(0x10);
                    /* try { // try from 0012746c to 00127477 has its CatchHandler @ 001274a0 */
  std::logic_error::logic_error(this,"basic_string");
  *(undefined **)this = PTR_vtable_00153aa8 + 0x10;
                    /* WARNING: Subroutine does not return */
  __cxa_throw(this,PTR_typeinfo_00153a98,PTR__invalid_argument_00153aa0);
}



/* 001274b4 FUN_001274b4 */

ulong * FUN_001274b4(ulong *param_1,void *param_2,ulong param_3)

{
  void *__dest;
  byte *pbVar1;
  ulong uVar2;
  ulong uVar3;
  
  uVar2 = *param_1;
  if ((uVar2 & 1) == 0) {
    uVar3 = 0x16;
    if (param_3 < 0x17) {
LAB_001274e4:
      if ((uVar2 & 1) == 0) {
        pbVar1 = (byte *)((long)param_1 + 1);
      }
      else {
        pbVar1 = (byte *)param_1[2];
      }
      if (param_3 != 0) {
        memmove(pbVar1,param_2,param_3);
      }
      pbVar1[param_3] = 0;
      if ((*param_1 & 1) == 0) {
        *(byte *)param_1 = (byte)((int)param_3 << 1);
      }
      else {
        param_1[1] = param_3;
      }
      return param_1;
    }
  }
  else {
    uVar3 = (*param_1 & 0xfffffffffffffffe) - 1;
    if (param_3 <= uVar3) goto LAB_001274e4;
  }
  if (-uVar3 - 0x12 < param_3 - uVar3) {
                    /* WARNING: Subroutine does not return */
    FUN_00127458(param_1);
  }
  if ((uVar2 & 1) == 0) {
    pbVar1 = (byte *)((long)param_1 + 1);
  }
  else {
    pbVar1 = (byte *)param_1[2];
  }
  if (uVar3 < 0x7fffffffffffffe7) {
    uVar2 = uVar3 * 2;
    if (uVar3 * 2 <= param_3) {
      uVar2 = param_3;
    }
    if (uVar2 < 0x17) {
      uVar2 = 0x17;
    }
    else {
      uVar2 = uVar2 + 0x10 & 0xfffffffffffffff0;
    }
  }
  else {
    uVar2 = 0xffffffffffffffef;
  }
  __dest = operator_new(uVar2);
  memcpy(__dest,param_2,param_3);
  if (uVar3 != 0x16) {
    operator_delete(pbVar1);
  }
  param_1[1] = param_3;
  param_1[2] = (ulong)__dest;
  *param_1 = uVar2 | 1;
  *(undefined1 *)((long)__dest + param_3) = 0;
  return param_1;
}



/* 00127604 _INIT_5 */

void _INIT_5(void)

{
  DAT_001584f8 = 0;
  DAT_00158500 = 0;
  DAT_00158508 = 0;
  __cxa_atexit(&LAB_00127440,&DAT_001584f8,&PTR_LOOP_0014f980);
  return;
}



/* 00127628 FUN_00127628 */

undefined8 FUN_00127628(long *param_1,long param_2)

{
  char *__s1;
  uint uVar1;
  ushort uVar2;
  int iVar3;
  long lVar4;
  ulong uVar5;
  long *plVar6;
  long lVar7;
  ulong uVar8;
  uint *puVar9;
  
  *param_1 = param_2;
  uVar2 = *(ushort *)(param_2 + 0x38);
  if ((ulong)uVar2 != 0) {
    uVar5 = 0;
    lVar4 = *(long *)(param_2 + 0x20) + param_2;
    plVar6 = (long *)(lVar4 + 0x10);
    do {
      if ((int)plVar6[-2] == 6) {
        lVar7 = lVar4 - *plVar6;
LAB_00127694:
        param_1[1] = lVar7;
      }
      else if (((int)plVar6[-2] == 1) && (param_1[1] == 0)) {
        lVar7 = (param_2 - *plVar6) + plVar6[-1];
        goto LAB_00127694;
      }
      uVar5 = uVar5 + 1;
      plVar6 = plVar6 + 7;
    } while (uVar5 < uVar2);
  }
  uVar5 = (ulong)*(ushort *)(param_2 + 0x3c);
  if (uVar5 != 0) {
    puVar9 = (uint *)(*(long *)(param_2 + 0x28) + param_2);
    lVar4 = *(long *)(puVar9 + (ulong)*(ushort *)(param_2 + 0x3e) * 0x10 + 6);
    uVar8 = 0;
    do {
      while (uVar1 = puVar9[1], uVar1 != 0xb) {
        if (uVar1 != 3) {
          if (uVar1 == 2) {
            param_1[2] = (long)puVar9;
            param_1[5] = *(long *)(puVar9 + 6) + param_2;
          }
          goto joined_r0x001277b4;
        }
        __s1 = (char *)(lVar4 + param_2 + (ulong)*puVar9);
        iVar3 = strcmp(__s1,".strtab");
        if (iVar3 != 0) {
          iVar3 = strcmp(__s1,".dynstr");
          if (iVar3 == 0) {
            param_1[6] = *(long *)(puVar9 + 6) + param_2;
          }
          goto joined_r0x001277b4;
        }
        param_1[4] = *(long *)(puVar9 + 6) + param_2;
        uVar8 = uVar8 + 1;
        puVar9 = puVar9 + 0x10;
        if (uVar5 <= uVar8) {
          return 0;
        }
      }
      param_1[3] = (long)puVar9;
      param_1[7] = *(long *)(puVar9 + 6) + param_2;
joined_r0x001277b4:
      puVar9 = puVar9 + 0x10;
      uVar8 = uVar8 + 1;
    } while (uVar8 < uVar5);
  }
  return 0;
}



/* 001277d4 FUN_001277d4 */

long FUN_001277d4(long param_1,char *param_2)

{
  int iVar1;
  int iVar2;
  long lVar3;
  long lVar4;
  long *plVar5;
  
  if (((*(long *)(param_1 + 0x28) != 0) && (lVar3 = *(long *)(param_1 + 0x20), lVar3 != 0)) &&
     (iVar2 = (int)(*(ulong *)(*(long *)(param_1 + 0x10) + 0x20) / 0x18), 0 < iVar2)) {
    lVar4 = 0;
    plVar5 = (long *)(*(long *)(param_1 + 0x28) + 8);
    do {
      iVar1 = strcmp((char *)(lVar3 + (ulong)*(uint *)(plVar5 + -1)),param_2);
      if (iVar1 == 0) {
        if (*plVar5 != 0) {
          return *plVar5;
        }
        break;
      }
      lVar4 = lVar4 + 1;
      plVar5 = plVar5 + 3;
    } while (lVar4 < iVar2);
  }
  if (((*(long *)(param_1 + 0x38) != 0) && (lVar3 = *(long *)(param_1 + 0x30), lVar3 != 0)) &&
     (iVar2 = (int)(*(ulong *)(*(long *)(param_1 + 0x18) + 0x20) / 0x18), 0 < iVar2)) {
    lVar4 = 0;
    plVar5 = (long *)(*(long *)(param_1 + 0x38) + 8);
    do {
      iVar1 = strcmp((char *)(lVar3 + (ulong)*(uint *)(plVar5 + -1)),param_2);
      if (iVar1 == 0) {
        if (*plVar5 == 0) {
          return 0;
        }
        return *plVar5;
      }
      lVar4 = lVar4 + 1;
      plVar5 = plVar5 + 3;
    } while (lVar4 < iVar2);
  }
  return 0;
}



/* 001278dc FUN_001278dc */

long FUN_001278dc(long param_1,undefined8 param_2)

{
  void *pvVar1;
  void *pvVar2;
  int iVar3;
  long lVar4;
  size_t local_508;
  void *local_500;
  void *local_4f8;
  undefined1 auStack_4e8 [8];
  long local_4e0;
  void *local_460;
  undefined1 auStack_458 [1024];
  long local_58;
  
  if (param_1 != 0) {
    FUN_00126cf0(auStack_458);
    local_500 = (void *)0x0;
    local_460 = (void *)0x0;
    if (local_58 == 0) {
      memset(auStack_4e8,0,0x88);
    }
    else {
      FUN_00127b8c(auStack_458,&local_500,&local_460);
      pvVar1 = local_500;
      memset(auStack_4e8,0,0x88);
      if (pvVar1 != (void *)0x0) {
        FUN_00127628(auStack_4e8,pvVar1);
        lVar4 = FUN_001277d4(auStack_4e8,param_2);
        if (lVar4 == 0) {
          lVar4 = 0;
        }
        else {
          lVar4 = ((local_58 + lVar4) - (long)local_500) + local_4e0;
        }
        if ((local_500 != (void *)0x0) && (iVar3 = munmap(local_500,(size_t)local_460), iVar3 != 0))
        {
          log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                            "/Users/runner/work/Dobby/Dobby/builtin-plugin/SymbolResolver/elf/dobby_symbol_resolver.cc"
                            ,0x3d,"file_unmap");
          log_internal_impl(0xffffffff,"[!] munmap failed\n");
        }
        if (lVar4 != 0) {
          return lVar4;
        }
      }
    }
  }
  FUN_0012695c(&local_500);
  for (pvVar1 = local_500; pvVar1 != local_4f8; pvVar1 = (void *)((long)pvVar1 + 0x408)) {
    memcpy(auStack_458,pvVar1,0x408);
    local_460 = (void *)0x0;
    local_508 = 0;
    if (local_58 == 0) {
      memset(auStack_4e8,0,0x88);
    }
    else {
                    /* try { // try from 00127a40 to 00127a4f has its CatchHandler @ 00127b70 */
      FUN_00127b8c(auStack_458,&local_460,&local_508);
      pvVar2 = local_460;
      memset(auStack_4e8,0,0x88);
      lVar4 = 0;
      if (pvVar2 != (void *)0x0) {
        FUN_00127628(auStack_4e8,pvVar2);
        lVar4 = FUN_001277d4(auStack_4e8,param_2);
        if (lVar4 == 0) {
          lVar4 = 0;
        }
        else {
          lVar4 = ((local_58 + lVar4) - (long)local_460) + local_4e0;
        }
                    /* try { // try from 00127ae0 to 00127b0b has its CatchHandler @ 00127b60 */
        if ((local_460 != (void *)0x0) && (iVar3 = munmap(local_460,local_508), iVar3 != 0)) {
          log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                            "/Users/runner/work/Dobby/Dobby/builtin-plugin/SymbolResolver/elf/dobby_symbol_resolver.cc"
                            ,0x3d,"file_unmap");
          log_internal_impl(0xffffffff,"[!] munmap failed\n");
        }
      }
      if (lVar4 != 0) goto joined_r0x00127b14;
    }
  }
  lVar4 = 0;
joined_r0x00127b14:
  if (local_500 != (void *)0x0) {
    local_4f8 = local_500;
    operator_delete(local_500);
  }
  return lVar4;
}



/* 00127b8c FUN_00127b8c */

int FUN_00127b8c(char *param_1,undefined8 *param_2,size_t *param_3)

{
  int iVar1;
  int iVar2;
  void *pvVar3;
  undefined1 auStack_b0 [48];
  size_t local_80;
  
  iVar1 = open(param_1,0,0);
  if (iVar1 < 0) {
    log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                      "/Users/runner/work/Dobby/Dobby/builtin-plugin/SymbolResolver/elf/dobby_symbol_resolver.cc"
                      ,0x1c,"file_mmap");
    log_internal_impl(0xffffffff,"[!] %s open failed\n",param_1);
LAB_00127c3c:
    pvVar3 = (void *)0x0;
    local_80 = 0;
  }
  else {
    iVar2 = fstat(iVar1,(stat *)auStack_b0);
    if (iVar2 != 0) {
      log_internal_impl(0xffffffff,"[!] [%s:%d:%s]: \n",
                        "/Users/runner/work/Dobby/Dobby/builtin-plugin/SymbolResolver/elf/dobby_symbol_resolver.cc"
                        ,0x24,"file_mmap");
      log_internal_impl(0xffffffff,"[!] mmap failed\n");
      goto LAB_00127c3c;
    }
    pvVar3 = mmap((void *)0x0,local_80,3,2,iVar1,0);
    if (pvVar3 == (void *)0xffffffffffffffff) {
      log_internal_impl(0xffffffffffffffff,"[!] [%s:%d:%s]: \n",
                        "/Users/runner/work/Dobby/Dobby/builtin-plugin/SymbolResolver/elf/dobby_symbol_resolver.cc"
                        ,0x2d,"file_mmap");
      log_internal_impl(0xffffffff,"[!] mmap failed\n");
      iVar1 = close(iVar1);
      goto joined_r0x00127c4c;
    }
  }
  iVar1 = close(iVar1);
joined_r0x00127c4c:
  if (param_3 != (size_t *)0x0) {
    *param_3 = local_80;
  }
  if (param_2 != (undefined8 *)0x0) {
    *param_2 = pvVar3;
  }
  return iVar1;
}



/* 00127cdc DobbySymbolResolver */

void DobbySymbolResolver(undefined8 param_1,undefined8 param_2)

{
  long lVar1;
  
  lVar1 = dlsym(0);
  if (lVar1 == 0) {
    FUN_001278dc(param_1,param_2);
    return;
  }
  return;
}



/* 00127d18 xdl_open */

long xdl_open(long param_1,uint param_2)

{
  long lVar1;
  long lVar2;
  
  lVar1 = 0;
  if ((param_1 != 0) &&
     (((param_2 >> 1 & 1) != 0 || ((lVar1 = FUN_00127d7c(), (param_2 & 1) != 0 && (lVar1 == 0))))))
  {
    lVar2 = xdl_linker_force_dlopen(param_1);
    lVar1 = 0;
    if (lVar2 != 0) {
      lVar1 = FUN_00127d7c(param_1);
      if (lVar1 == 0) {
        dlclose(lVar2);
        lVar1 = 0;
      }
      else {
        *(long *)(lVar1 + 0x28) = lVar2;
      }
    }
  }
  return lVar1;
}



/* 00127d7c FUN_00127d7c */

long FUN_00127d7c(undefined8 param_1)

{
  long lVar1;
  ulong uVar2;
  undefined8 uVar3;
  long lVar4;
  char *pcVar5;
  long local_50;
  undefined1 *local_48;
  undefined8 uStack_40;
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  local_50 = 0;
  uVar2 = xdl_util_ends_with(param_1,"linker64");
  if ((uVar2 & 1) == 0) {
    uVar2 = xdl_util_ends_with(param_1,"[vdso]");
    if ((uVar2 & 1) == 0) {
      lVar4 = 0;
      goto LAB_00127df8;
    }
    pcVar5 = "[vdso]";
    uVar3 = 0x21;
  }
  else {
    pcVar5 = "/system/bin/linker64";
    uVar3 = 7;
  }
  lVar4 = FUN_00128a14(uVar3,pcVar5);
  local_50 = lVar4;
LAB_00127df8:
  uVar2 = xdl_util_ends_with(param_1,"app_process64");
  if ((uVar2 & 1) != 0) {
    lVar4 = FUN_00128a14(3,"/system/bin/app_process64");
    local_50 = lVar4;
  }
  if (lVar4 == 0) {
    local_48 = (undefined1 *)&local_50;
    uStack_40 = param_1;
    xdl_iterate_phdr_impl(FUN_00128b28,&local_48,0);
    lVar4 = local_50;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return lVar4;
}



/* 00127e74 xdl_close */

undefined8 xdl_close(undefined8 *param_1)

{
  undefined8 uVar1;
  
  if (param_1 == (undefined8 *)0x0) {
    uVar1 = 0;
  }
  else {
    if ((void *)*param_1 != (void *)0x0) {
      free((void *)*param_1);
    }
    if ((void *)param_1[0x15] != (void *)0x0) {
      free((void *)param_1[0x15]);
    }
    if ((void *)param_1[0x17] != (void *)0x0) {
      free((void *)param_1[0x17]);
    }
    uVar1 = param_1[5];
    free(param_1);
  }
  return uVar1;
}



/* 00127ed0 xdl_sym */

long xdl_sym(long param_1,byte *param_2,undefined8 *param_3)

{
  uint uVar1;
  int iVar2;
  uint uVar3;
  byte *pbVar4;
  uint uVar5;
  long lVar6;
  uint uVar7;
  ulong uVar8;
  uint *puVar9;
  uint uVar10;
  long lVar11;
  
  if (param_1 == 0) {
    return 0;
  }
  if (param_2 == (byte *)0x0) {
    return 0;
  }
  if (param_3 != (undefined8 *)0x0) {
    *param_3 = 0;
  }
  if ((*(byte *)(param_1 + 0x30) & 1) == 0) {
    *(undefined1 *)(param_1 + 0x30) = 1;
    iVar2 = FUN_001280bc(param_1);
    if (iVar2 != 0) {
      return 0;
    }
  }
  lVar6 = *(long *)(param_1 + 0x38);
  if (lVar6 != 0) {
    uVar10 = *(uint *)(param_1 + 0x70);
    if (uVar10 != 0) {
      uVar3 = (uint)*param_2;
      if (*param_2 == 0) {
        uVar8 = 0x1505;
      }
      else {
        uVar8 = 0x1505;
        pbVar4 = param_2;
        do {
          pbVar4 = pbVar4 + 1;
          uVar8 = (ulong)((int)uVar8 * 0x21 + uVar3);
          uVar3 = (uint)*pbVar4;
        } while (uVar3 != 0);
      }
      uVar3 = *(uint *)(param_1 + 0x90);
      uVar1 = (uint)(uVar8 >> 6);
      uVar5 = 0;
      if (uVar3 != 0) {
        uVar5 = uVar1 / uVar3;
      }
      uVar7 = (uint)uVar8;
      if (((1L << ((ulong)(uVar7 >> (ulong)(*(uint *)(param_1 + 0x94) & 0x1f)) & 0x3f) |
           1L << (uVar8 & 0x3f)) &
          (*(ulong *)(*(long *)(param_1 + 0x88) + (ulong)(uVar1 - uVar5 * uVar3) * 8) ^
          0xffffffffffffffff)) == 0) {
        uVar3 = 0;
        if (uVar10 != 0) {
          uVar3 = uVar7 / uVar10;
        }
        uVar10 = *(uint *)(*(long *)(param_1 + 0x68) + (ulong)(uVar7 - uVar3 * uVar10) * 4);
        uVar3 = *(uint *)(param_1 + 0x80);
        if (uVar3 <= uVar10) {
          lVar11 = *(long *)(param_1 + 0x78);
          do {
            uVar5 = *(uint *)(lVar11 + (ulong)(uVar10 - uVar3) * 4);
            if ((uVar5 ^ uVar7) < 2) {
              puVar9 = (uint *)(lVar6 + (ulong)uVar10 * 0x18);
              iVar2 = strcmp((char *)(*(long *)(param_1 + 0x40) + (ulong)*puVar9),(char *)param_2);
              if (iVar2 == 0) goto LAB_00128078;
            }
            uVar10 = uVar10 + 1;
          } while ((uVar5 & 1) == 0);
        }
      }
    }
    uVar10 = *(uint *)(param_1 + 0x50);
    if (uVar10 != 0) {
      uVar3 = (uint)*param_2;
      if (*param_2 == 0) {
        uVar5 = 0;
      }
      else {
        uVar5 = 0;
        pbVar4 = param_2;
        do {
          pbVar4 = pbVar4 + 1;
          uVar5 = uVar3 + uVar5 * 0x10;
          uVar3 = (uint)*pbVar4;
          uVar5 = uVar5 & 0xfffffff ^ (uVar5 >> 0x1c) << 4;
        } while (uVar3 != 0);
      }
      uVar3 = 0;
      if (uVar10 != 0) {
        uVar3 = uVar5 / uVar10;
      }
      uVar10 = *(uint *)(*(long *)(param_1 + 0x48) + (ulong)(uVar5 - uVar3 * uVar10) * 4);
      if (uVar10 != 0) {
        lVar11 = *(long *)(param_1 + 0x40);
        do {
          puVar9 = (uint *)(lVar6 + (ulong)uVar10 * 0x18);
          iVar2 = strcmp((char *)(lVar11 + (ulong)*puVar9),(char *)param_2);
          if (iVar2 == 0) {
LAB_00128078:
            if (*(short *)((long)puVar9 + 6) == 0) {
              return 0;
            }
            if (param_3 != (undefined8 *)0x0) {
              *param_3 = *(undefined8 *)(puVar9 + 4);
            }
            return *(long *)(puVar9 + 2) + *(long *)(param_1 + 8);
          }
          uVar10 = *(uint *)(*(long *)(param_1 + 0x58) + (ulong)uVar10 * 4);
        } while (uVar10 != 0);
      }
    }
  }
  return 0;
}



/* 001280bc FUN_001280bc */

undefined8 FUN_001280bc(long param_1)

{
  long lVar1;
  uint uVar2;
  uint uVar3;
  ulong uVar4;
  long *plVar5;
  long lVar6;
  
  uVar4 = (ulong)*(ushort *)(param_1 + 0x18);
  if (uVar4 != 0) {
    plVar5 = (long *)(*(long *)(param_1 + 0x10) + 0x10);
    do {
      if ((int)plVar5[-2] == 2) {
        lVar6 = *plVar5 + *(long *)(param_1 + 8);
        if (lVar6 == 0) {
          return 0xffffffff;
        }
        plVar5 = (long *)(lVar6 + 8);
        goto LAB_00128118;
      }
      uVar4 = uVar4 - 1;
      plVar5 = plVar5 + 7;
    } while (uVar4 != 0);
  }
  return 0xffffffff;
LAB_00128118:
  lVar6 = plVar5[-1];
  if (lVar6 < 6) {
    if (lVar6 == 4) {
      lVar6 = *(long *)(param_1 + 8);
      uVar3 = *(uint *)(*plVar5 + lVar6);
      *(uint *)(param_1 + 0x50) = uVar3;
      *(undefined4 *)(param_1 + 0x60) = *(undefined4 *)(*plVar5 + lVar6 + 4);
      lVar6 = *plVar5 + lVar6 + 8;
      *(long *)(param_1 + 0x48) = lVar6;
      *(ulong *)(param_1 + 0x58) = lVar6 + (ulong)uVar3 * 4;
    }
    else {
      if (lVar6 == 5) {
        *(long *)(param_1 + 0x40) = *plVar5 + *(long *)(param_1 + 8);
        plVar5 = plVar5 + 2;
        goto LAB_00128118;
      }
      if (lVar6 == 0) {
        if ((*(long *)(param_1 + 0x38) != 0) && (*(long *)(param_1 + 0x40) != 0)) {
          if (*(int *)(param_1 + 0x50) != 0) {
            return 0;
          }
          if (*(int *)(param_1 + 0x70) != 0) {
            return 0;
          }
        }
        *(undefined4 *)(param_1 + 0x50) = 0;
        *(undefined4 *)(param_1 + 0x70) = 0;
        *(undefined8 *)(param_1 + 0x38) = 0;
        *(undefined8 *)(param_1 + 0x40) = 0;
        return 0xffffffff;
      }
    }
LAB_001281fc:
    plVar5 = plVar5 + 2;
    goto LAB_00128118;
  }
  if (lVar6 == 6) {
    *(long *)(param_1 + 0x38) = *plVar5 + *(long *)(param_1 + 8);
    plVar5 = plVar5 + 2;
  }
  else {
    if (lVar6 != 0x6ffffef5) goto LAB_001281fc;
    lVar6 = *(long *)(param_1 + 8);
    uVar2 = *(uint *)(*plVar5 + lVar6);
    *(uint *)(param_1 + 0x70) = uVar2;
    *(undefined4 *)(param_1 + 0x80) = *(undefined4 *)(*plVar5 + lVar6 + 4);
    uVar3 = *(uint *)(*plVar5 + lVar6 + 8);
    *(uint *)(param_1 + 0x90) = uVar3;
    *(undefined4 *)(param_1 + 0x94) = *(undefined4 *)(*plVar5 + lVar6 + 0xc);
    lVar6 = lVar6 + *plVar5 + 0x10;
    lVar1 = lVar6 + (ulong)uVar3 * 8;
    *(long *)(param_1 + 0x88) = lVar6;
    *(long *)(param_1 + 0x68) = lVar1;
    *(ulong *)(param_1 + 0x78) = lVar1 + (ulong)uVar2 * 4;
    plVar5 = plVar5 + 2;
  }
  goto LAB_00128118;
}



/* 00128250 xdl_dsym */

long xdl_dsym(long param_1,char *param_2,long *param_3)

{
  char *__s;
  int iVar1;
  size_t __n;
  size_t sVar2;
  long *plVar3;
  ulong uVar4;
  
  if (param_1 == 0) {
    return 0;
  }
  if (param_2 == (char *)0x0) {
    return 0;
  }
  if (param_3 != (long *)0x0) {
    *param_3 = 0;
  }
  if ((*(byte *)(param_1 + 0x98) & 1) == 0) {
    *(undefined1 *)(param_1 + 0x98) = 1;
    iVar1 = FUN_00128388(param_1);
    if (iVar1 != 0) {
      return 0;
    }
  }
  if ((*(long *)(param_1 + 0xa8) != 0) && (__n = strlen(param_2), *(long *)(param_1 + 0xb0) != 0)) {
    uVar4 = 0;
    plVar3 = (long *)(*(long *)(param_1 + 0xa8) + 8);
    do {
      if (0x100 < (ushort)(*(short *)((long)plVar3 + -2) + 0x100U)) {
        __s = (char *)(*(long *)(param_1 + 0xb8) + (ulong)*(uint *)(plVar3 + -1));
        sVar2 = strlen(__s);
        if ((sVar2 != 0) && (__n <= sVar2)) {
          iVar1 = memcmp(__s,param_2,__n);
          if ((sVar2 == __n) || (iVar1 != 0)) {
            if ((sVar2 == __n) && (iVar1 == 0)) goto LAB_0012833c;
          }
          else if (__s[__n] == '.') {
LAB_0012833c:
            if (param_3 != (long *)0x0) {
              *param_3 = plVar3[1];
            }
            return *plVar3 + *(long *)(param_1 + 8);
          }
        }
      }
      uVar4 = uVar4 + 1;
      plVar3 = plVar3 + 3;
    } while (uVar4 < *(ulong *)(param_1 + 0xb0));
  }
  return 0;
}



/* 00128388 FUN_00128388 */

void FUN_00128388(undefined8 *param_1)

{
  uint uVar1;
  ushort uVar2;
  long lVar3;
  int iVar4;
  int iVar5;
  stat *psVar6;
  undefined8 uVar7;
  uint *__ptr;
  void *__ptr_00;
  void *__ptr_01;
  long lVar8;
  char *pcVar9;
  ulong uVar10;
  ulong uVar11;
  ulong *puVar12;
  uint *puVar13;
  long lVar14;
  stat asStack_470 [7];
  long local_70;
  
  psVar6 = asStack_470;
  lVar3 = tpidr_el0;
  local_70 = *(long *)(lVar3 + 0x28);
  pcVar9 = (char *)*param_1;
  if ((*pcVar9 != '[') && (uVar10 = (ulong)*(ushort *)(param_1 + 3), uVar10 != 0)) {
    puVar12 = (ulong *)(param_1[2] + 0x10);
    uVar11 = 0xffffffffffffffff;
    do {
      if ((int)puVar12[-2] == 1) {
        if (*puVar12 <= uVar11) {
          uVar11 = *puVar12;
        }
      }
      uVar10 = uVar10 - 1;
      puVar12 = puVar12 + 7;
    } while (uVar10 != 0);
    if (uVar11 != 0xffffffffffffffff) {
      param_1[0x14] = param_1[1] + uVar11;
      if (*pcVar9 == '/') {
        psVar6 = (stat *)pcVar9;
LAB_0012842c:
        iVar4 = __open_2(psVar6,0x80000);
      }
      else {
        FUN_00128c18(asStack_470);
        iVar4 = __open_2(asStack_470,0x80000);
        if (iVar4 < 0) {
          iVar4 = xdl_iterate_get_full_pathname(param_1[0x14],asStack_470,0x400);
          if (iVar4 != 0) goto LAB_00128510;
          goto LAB_0012842c;
        }
      }
      if (-1 < iVar4) {
        iVar5 = fstat(iVar4,asStack_470);
        if (iVar5 == 0) {
          lVar14 = param_1[0x14];
          if ((((ulong)*(ushort *)(lVar14 + 0x3c) != 0) && (*(short *)(lVar14 + 0x3a) == 0x40)) &&
             (__ptr = (uint *)FUN_00128cb4(iVar4,asStack_470[0].st_size,
                                           *(undefined8 *)(lVar14 + 0x28),
                                           (ulong)*(ushort *)(lVar14 + 0x3c) << 6),
             __ptr != (uint *)0x0)) {
            uVar2 = *(ushort *)(lVar14 + 0x3e);
            if ((uVar2 == 0) || (*(ushort *)(lVar14 + 0x3c) <= uVar2)) {
              __ptr_00 = (void *)0x0;
            }
            else {
              __ptr_00 = (void *)FUN_00128cb4(iVar4,asStack_470[0].st_size,
                                              *(undefined8 *)(__ptr + (ulong)uVar2 * 0x10 + 6),
                                              *(undefined8 *)(__ptr + (ulong)uVar2 * 0x10 + 8));
              if ((__ptr_00 != (void *)0x0) &&
                 (uVar10 = (ulong)*(ushort *)(lVar14 + 0x3c), *(ushort *)(lVar14 + 0x3c) != 0)) {
                puVar13 = __ptr;
                do {
                  if (puVar13[1] == 1) {
                    iVar5 = strcmp(".gnu_debugdata",(char *)((long)__ptr_00 + (ulong)*puVar13));
                    if ((iVar5 == 0) &&
                       (iVar5 = FUN_00128d6c(param_1,iVar4,asStack_470[0].st_size,puVar13),
                       iVar5 == 0)) {
                      uVar7 = 0;
                      goto LAB_00128618;
                    }
                  }
                  else if ((((puVar13[1] == 2) &&
                            (iVar5 = strcmp(".symtab",(char *)((long)__ptr_00 + (ulong)*puVar13)),
                            iVar5 == 0)) && (uVar1 = puVar13[10], uVar1 < (uint)uVar10)) &&
                          ((__ptr[(ulong)uVar1 * 0x10 + 1] == 3 &&
                           (__ptr_01 = (void *)FUN_00128cb4(iVar4,asStack_470[0].st_size,
                                                            *(undefined8 *)(puVar13 + 6),
                                                            *(undefined8 *)(puVar13 + 8)),
                           __ptr_01 != (void *)0x0)))) {
                    lVar8 = FUN_00128cb4(iVar4,asStack_470[0].st_size,
                                         *(undefined8 *)(__ptr + (ulong)uVar1 * 0x10 + 6),
                                         *(undefined8 *)(__ptr + (ulong)uVar1 * 0x10 + 8));
                    if (lVar8 != 0) {
                      param_1[0x15] = __ptr_01;
                      uVar7 = 0;
                      uVar10 = 0;
                      if (*(ulong *)(puVar13 + 0xe) != 0) {
                        uVar10 = *(ulong *)(puVar13 + 8) / *(ulong *)(puVar13 + 0xe);
                      }
                      param_1[0x16] = uVar10;
                      param_1[0x17] = lVar8;
                      param_1[0x18] = *(undefined8 *)(__ptr + (ulong)uVar1 * 0x10 + 8);
                      goto LAB_00128618;
                    }
                    free(__ptr_01);
                  }
                  uVar10 = (ulong)*(ushort *)(lVar14 + 0x3c);
                  puVar13 = puVar13 + 0x10;
                } while (puVar13 < __ptr + uVar10 * 0x10);
              }
            }
            uVar7 = 0xffffffff;
LAB_00128618:
            close(iVar4);
            free(__ptr);
            if (__ptr_00 != (void *)0x0) {
              free(__ptr_00);
            }
            goto LAB_00128514;
          }
        }
        close(iVar4);
        uVar7 = 0xffffffff;
        goto LAB_00128514;
      }
    }
  }
LAB_00128510:
  uVar7 = 0xffffffff;
LAB_00128514:
  if (*(long *)(lVar3 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar7);
  }
  return;
}



/* 00128664 xdl_addr */

void xdl_addr(ulong param_1,undefined8 *param_2,long *param_3)

{
  byte bVar1;
  long lVar2;
  int iVar3;
  undefined8 uVar4;
  ulong uVar5;
  uint uVar6;
  ulong uVar7;
  ulong uVar8;
  long lVar9;
  long lVar10;
  uint *puVar11;
  ulong *puVar12;
  uint *puVar13;
  ulong uVar14;
  undefined8 *puVar15;
  undefined8 *local_60;
  undefined1 *puStack_58;
  ulong local_50;
  long local_48;
  
  lVar2 = tpidr_el0;
  uVar4 = 0;
  local_48 = *(long *)(lVar2 + 0x28);
  if (((param_1 == 0) || (param_2 == (undefined8 *)0x0)) || (param_3 == (long *)0x0))
  goto LAB_00128930;
  param_2[1] = 0;
  *param_2 = 0;
  param_2[3] = 0;
  param_2[2] = 0;
  for (puVar15 = (undefined8 *)*param_3; puVar15 != (undefined8 *)0x0;
      puVar15 = (undefined8 *)puVar15[4]) {
    uVar8 = puVar15[1];
    if ((uVar8 <= param_1) && (uVar7 = (ulong)*(ushort *)(puVar15 + 3), uVar7 != 0)) {
      lVar10 = puVar15[2];
      lVar9 = 0;
      do {
        if (*(int *)(lVar10 + lVar9) == 1) {
          uVar5 = *(ulong *)(lVar10 + lVar9 + 0x10);
          if ((uVar5 <= param_1 - uVar8) &&
             (param_1 - uVar8 < *(long *)(lVar10 + lVar9 + 0x28) + uVar5)) goto LAB_00128760;
        }
        lVar9 = lVar9 + 0x38;
      } while (uVar7 * 0x38 != lVar9);
    }
  }
  local_60 = (undefined8 *)0x0;
  puStack_58 = (undefined1 *)&local_60;
  local_50 = param_1;
  xdl_iterate_phdr_impl(FUN_00129000,&puStack_58,0);
  if (local_60 == (undefined8 *)0x0) {
    uVar4 = 0;
    goto LAB_00128930;
  }
  uVar7 = (ulong)*(ushort *)(local_60 + 3);
  local_60[4] = *param_3;
  *param_3 = (long)local_60;
  uVar8 = local_60[1];
  lVar10 = local_60[2];
  puVar15 = local_60;
LAB_00128760:
  uVar4 = *puVar15;
  param_2[3] = 0;
  param_2[4] = 0;
  param_2[2] = 0;
  *param_2 = uVar4;
  param_2[1] = uVar8;
  bVar1 = *(byte *)(puVar15 + 6);
  param_2[5] = lVar10;
  param_2[6] = uVar7;
  if ((bVar1 & 1) == 0) {
    *(undefined1 *)(puVar15 + 6) = 1;
    iVar3 = FUN_001280bc(puVar15);
    if (iVar3 == 0) goto LAB_00128780;
  }
  else {
LAB_00128780:
    puVar11 = (uint *)puVar15[7];
    if (puVar11 != (uint *)0x0) {
      uVar8 = param_1 - puVar15[1];
      if (*(uint *)(puVar15 + 0xe) == 0) {
        uVar7 = (ulong)*(uint *)(puVar15 + 0xc);
        if (*(uint *)(puVar15 + 0xc) != 0) {
          do {
            if (((puVar11[1] & 0xf) != 6) && (uVar5 = *(ulong *)(puVar11 + 2), uVar5 <= uVar8)) {
              uVar14 = *(ulong *)(puVar11 + 4);
              puVar13 = puVar11;
              if (uVar8 < uVar14 + uVar5) goto LAB_00128810;
            }
            uVar7 = uVar7 - 1;
            puVar11 = puVar11 + 6;
          } while (uVar7 != 0);
        }
      }
      else {
        uVar7 = 0;
        do {
          uVar6 = *(uint *)(puVar15[0xd] + uVar7 * 4);
          if (*(uint *)(puVar15 + 0x10) <= uVar6) {
            do {
              puVar13 = puVar11 + (ulong)uVar6 * 6;
              if (((puVar13[1] & 0xf) != 6) && (uVar5 = *(ulong *)(puVar13 + 2), uVar5 <= uVar8)) {
                uVar14 = *(ulong *)(puVar13 + 4);
                if (uVar8 < uVar14 + uVar5) goto LAB_00128810;
              }
              uVar5 = (ulong)uVar6;
              uVar6 = uVar6 + 1;
            } while ((*(uint *)(puVar15[0xf] + (ulong)*(uint *)(puVar15 + 0x10) * -4 + uVar5 * 4) &
                     1) == 0);
          }
          uVar7 = uVar7 + 1;
        } while (uVar7 != *(uint *)(puVar15 + 0xe));
      }
    }
  }
  if ((*(byte *)(puVar15 + 0x13) & 1) == 0) {
    *(undefined1 *)(puVar15 + 0x13) = 1;
    iVar3 = FUN_00128388(puVar15);
    uVar4 = 1;
    if (iVar3 != 0) goto LAB_00128930;
  }
  if ((puVar15[0x15] != 0) && (lVar9 = puVar15[0x16], lVar9 != 0)) {
    puVar12 = (ulong *)(puVar15[0x15] + 8);
    param_1 = param_1 - puVar15[1];
    do {
      if ((((*(byte *)((long)puVar12 + -4) & 0xf) != 6) && (uVar8 = *puVar12, uVar8 <= param_1)) &&
         (uVar14 = puVar12[1], param_1 < uVar14 + uVar8)) {
        lVar10 = puVar15[0x17];
        uVar6 = (uint)puVar12[-1];
        lVar9 = uVar8 + puVar15[1];
        goto LAB_0012881c;
      }
      lVar9 = lVar9 + -1;
      puVar12 = puVar12 + 3;
    } while (lVar9 != 0);
  }
  uVar4 = 1;
LAB_00128930:
  if (*(long *)(lVar2 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar4);
  }
  return;
LAB_00128810:
  lVar10 = puVar15[8];
  uVar6 = *puVar13;
  lVar9 = uVar5 + puVar15[1];
LAB_0012881c:
  param_2[2] = lVar10 + (ulong)uVar6;
  uVar4 = 1;
  param_2[3] = lVar9;
  param_2[4] = uVar14;
  goto LAB_00128930;
}



/* 0012895c xdl_addr_clean */

void xdl_addr_clean(undefined8 *param_1)

{
  undefined8 *__ptr;
  undefined8 *puVar1;
  
  if (param_1 != (undefined8 *)0x0) {
    __ptr = (undefined8 *)*param_1;
    while (__ptr != (undefined8 *)0x0) {
      puVar1 = (undefined8 *)__ptr[4];
      if ((void *)*__ptr != (void *)0x0) {
        free((void *)*__ptr);
      }
      if ((void *)__ptr[0x15] != (void *)0x0) {
        free((void *)__ptr[0x15]);
      }
      if ((void *)__ptr[0x17] != (void *)0x0) {
        free((void *)__ptr[0x17]);
      }
      free(__ptr);
      __ptr = puVar1;
    }
    *param_1 = 0;
  }
  return;
}



/* 001289cc xdl_iterate_phdr */

void xdl_iterate_phdr(long param_1)

{
  if (param_1 == 0) {
    return;
  }
  xdl_iterate_phdr_impl();
  return;
}



/* 001289d8 xdl_info */

undefined8 xdl_info(undefined8 *param_1,int param_2,undefined8 *param_3)

{
  undefined8 uVar1;
  undefined8 uVar2;
  ushort uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  uVar4 = 0xffffffff;
  if (((param_1 != (undefined8 *)0x0) && (param_2 == 1)) && (param_3 != (undefined8 *)0x0)) {
    uVar1 = *param_1;
    uVar2 = param_1[1];
    uVar4 = 0;
    param_3[3] = 0;
    param_3[4] = 0;
    param_3[2] = 0;
    uVar5 = param_1[2];
    uVar3 = *(ushort *)(param_1 + 3);
    *param_3 = uVar1;
    param_3[1] = uVar2;
    param_3[5] = uVar5;
    param_3[6] = (ulong)uVar3;
  }
  return uVar4;
}



/* 00128a14 FUN_00128a14 */

undefined8 * FUN_00128a14(long param_1,char *param_2)

{
  long lVar1;
  int *piVar2;
  ushort uVar3;
  int *piVar4;
  undefined8 *__ptr;
  char *pcVar5;
  long lVar6;
  int *piVar7;
  
  if (PTR_getauxval_00153af8 == (undefined *)0x0) {
    return (undefined8 *)0x0;
  }
  piVar4 = (int *)getauxval();
  if (piVar4 == (int *)0x0) {
    return (undefined8 *)0x0;
  }
  piVar2 = (int *)((ulong)piVar4 & 0xfffffffffffff000);
  if (param_1 != 3) {
    piVar2 = piVar4;
  }
  if (*piVar2 == 0x464c457f) {
    uVar3 = *(ushort *)(piVar2 + 0xe);
    if ((ulong)uVar3 != 0) {
      lVar6 = 0;
      lVar1 = *(long *)(piVar2 + 8) + (long)piVar2;
      piVar4 = (int *)0xffffffffffffffff;
      do {
        if (*(int *)(lVar1 + lVar6) == 1) {
          piVar7 = *(int **)(lVar1 + lVar6 + 0x10);
          if (piVar7 <= piVar4) {
            piVar4 = piVar7;
          }
        }
        lVar6 = lVar6 + 0x38;
      } while ((ulong)uVar3 * 0x38 != lVar6);
      if (piVar4 == (int *)0xffffffffffffffff) {
        return (undefined8 *)0x0;
      }
      if (piVar2 < piVar4) {
        return (undefined8 *)0x0;
      }
      __ptr = calloc(1,200);
      if (__ptr == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      pcVar5 = strdup(param_2);
      *__ptr = pcVar5;
      if (pcVar5 != (char *)0x0) {
        __ptr[1] = (long)piVar2 - (long)piVar4;
        __ptr[2] = lVar1;
        *(ushort *)(__ptr + 3) = uVar3;
        return __ptr;
      }
      free(__ptr);
    }
  }
  return (undefined8 *)0x0;
}



/* 00128b28 FUN_00128b28 */

undefined8 FUN_00128b28(long *param_1,undefined8 param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  char *__s2;
  long lVar2;
  int iVar3;
  char *pcVar4;
  ulong uVar5;
  undefined8 *__ptr;
  long lVar6;
  
  if ((*param_1 != 0) && (pcVar4 = (char *)param_1[1], pcVar4 != (char *)0x0)) {
    puVar1 = (undefined8 *)*param_3;
    __s2 = (char *)param_3[1];
    if (*__s2 == '/') {
      if (*pcVar4 != '/') {
        uVar5 = xdl_util_ends_with(__s2,pcVar4);
        if ((uVar5 & 1) == 0) {
          return 0;
        }
        goto LAB_00128bc0;
      }
    }
    else if ((*__s2 != '[') && (*pcVar4 == '/')) {
      uVar5 = xdl_util_ends_with();
      if ((uVar5 & 1) == 0) {
        return 0;
      }
      goto LAB_00128bc0;
    }
    iVar3 = strcmp(pcVar4,__s2);
    if (iVar3 == 0) {
LAB_00128bc0:
      __ptr = calloc(1,200);
      *puVar1 = __ptr;
      if (__ptr == (undefined8 *)0x0) {
        return 1;
      }
      pcVar4 = strdup((char *)param_1[1]);
      *__ptr = pcVar4;
      if (pcVar4 == (char *)0x0) {
        free(__ptr);
        *puVar1 = 0;
      }
      else {
        lVar6 = param_1[2];
        lVar2 = param_1[3];
        __ptr[1] = *param_1;
        __ptr[2] = lVar6;
        *(short *)(__ptr + 3) = (short)lVar2;
      }
      return 1;
    }
  }
  return 0;
}



/* 00128c18 FUN_00128c18 */

void FUN_00128c18(char *param_1)

{
  long lVar1;
  int iVar2;
  undefined8 in_x4;
  undefined8 in_x5;
  undefined8 in_x6;
  undefined8 in_x7;
  long lVar3;
  undefined8 local_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined1 *local_70;
  undefined1 **ppuStack_68;
  undefined8 *puStack_60;
  undefined8 uStack_58;
  
  puStack_60 = &local_90;
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  ppuStack_68 = &local_70;
  uStack_58 = 0xffffff80ffffffe0;
  local_90 = in_x4;
  uStack_88 = in_x5;
  local_80 = in_x6;
  uStack_78 = in_x7;
  local_70 = (undefined1 *)register0x00000008;
  iVar2 = vsnprintf(param_1,0x400,"%s/%s",&local_70);
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(iVar2);
  }
  return;
}



/* 00128cb4 FUN_00128cb4 */

void * FUN_00128cb4(int param_1,ulong param_2,ulong param_3,size_t param_4)

{
  ulong uVar1;
  void *__ptr;
  int *piVar2;
  size_t sVar3;
  
  if (param_2 <= param_3) {
    return (void *)0x0;
  }
  if (param_4 == 0) {
    return (void *)0x0;
  }
  if (param_2 < param_4 + param_3) {
    return (void *)0x0;
  }
  uVar1 = lseek(param_1,param_3,0);
  if (uVar1 == param_3) {
    __ptr = malloc(param_4);
    if (__ptr == (void *)0x0) {
      return (void *)0x0;
    }
    piVar2 = (int *)__errno();
    do {
      *piVar2 = 0;
      sVar3 = __read_chk(param_1,__ptr,param_4,0xffffffffffffffff);
      if (sVar3 != 0xffffffffffffffff) break;
    } while (*piVar2 == 4);
    if (sVar3 == param_4) {
      return __ptr;
    }
    free(__ptr);
  }
  return (void *)0x0;
}



/* 00128d6c FUN_00128d6c */

undefined8 FUN_00128d6c(long param_1,undefined4 param_2,undefined8 param_3,long param_4)

{
  uint *puVar1;
  ushort uVar2;
  ulong uVar3;
  long lVar4;
  void *pvVar5;
  int iVar6;
  void *__ptr;
  void *__ptr_00;
  long lVar7;
  ulong uVar8;
  undefined8 uVar9;
  uint *__dest;
  undefined8 uVar10;
  size_t __size;
  uint *puVar11;
  ulong uVar12;
  ulong local_78;
  void *local_70;
  long local_68;
  
  lVar4 = tpidr_el0;
  local_68 = *(long *)(lVar4 + 0x28);
  local_70 = (void *)0x0;
  __ptr = (void *)FUN_00128cb4(param_2,param_3,*(undefined8 *)(param_4 + 0x18),
                               *(undefined8 *)(param_4 + 0x20));
  if (__ptr == (void *)0x0) {
    uVar10 = 0xffffffff;
    goto LAB_00128e04;
  }
  iVar6 = xdl_lzma_decompress(__ptr,*(undefined8 *)(param_4 + 0x20),&local_70,&local_78);
  pvVar5 = local_70;
  uVar3 = local_78;
  if (iVar6 == 0) {
    if (((ulong)*(ushort *)((long)local_70 + 0x3c) == 0) ||
       (*(short *)((long)local_70 + 0x3a) != 0x40)) goto LAB_00128dd4;
    uVar12 = *(ulong *)((long)local_70 + 0x28);
    __dest = (uint *)0x0;
    uVar10 = 0xffffffff;
    if ((uVar12 < local_78) &&
       ((__size = (ulong)*(ushort *)((long)local_70 + 0x3c) * 0x40, uVar12 + __size <= local_78 &&
        (__dest = malloc(__size), __dest != (uint *)0x0)))) {
      memcpy(__dest,(void *)(uVar12 + (long)pvVar5),__size);
      uVar2 = *(ushort *)((long)pvVar5 + 0x3e);
      if ((uVar2 != 0) &&
         (uVar12 = (ulong)*(ushort *)((long)pvVar5 + 0x3c), uVar2 < *(ushort *)((long)pvVar5 + 0x3c)
         )) {
        uVar8 = *(ulong *)(__dest + (ulong)uVar2 * 0x10 + 6);
        if ((((uVar8 < uVar3) && (*(long *)(__dest + (ulong)uVar2 * 0x10 + 8) != 0)) &&
            (*(long *)(__dest + (ulong)uVar2 * 0x10 + 8) + uVar8 <= uVar3)) &&
           (uVar8 + (long)pvVar5 != 0)) {
          puVar11 = __dest;
          do {
            if (((puVar11[1] == 2) &&
                (iVar6 = strcmp(".symtab",(char *)(uVar8 + (long)pvVar5 + (ulong)*puVar11)),
                iVar6 == 0)) && (puVar11[10] < (uint)uVar12)) {
              puVar1 = __dest + (ulong)puVar11[10] * 0x10;
              if ((puVar1[1] == 3) &&
                 (__ptr_00 = (void *)FUN_00128f94(local_70,local_78,puVar11),
                 __ptr_00 != (void *)0x0)) {
                lVar7 = FUN_00128f94(local_70,local_78,puVar1);
                if (lVar7 != 0) {
                  uVar9 = *(undefined8 *)(puVar1 + 8);
                  uVar10 = 0;
                  uVar3 = 0;
                  if (*(ulong *)(puVar11 + 0xe) != 0) {
                    uVar3 = *(ulong *)(puVar11 + 8) / *(ulong *)(puVar11 + 0xe);
                  }
                  *(long *)(param_1 + 0xb8) = lVar7;
                  *(undefined8 *)(param_1 + 0xc0) = uVar9;
                  *(void **)(param_1 + 0xa8) = __ptr_00;
                  *(ulong *)(param_1 + 0xb0) = uVar3;
                  break;
                }
                free(__ptr_00);
              }
            }
            uVar12 = (ulong)*(ushort *)((long)pvVar5 + 0x3c);
            puVar11 = puVar11 + 0x10;
            uVar10 = 0xffffffff;
          } while (puVar11 < __dest + uVar12 * 0x10);
        }
      }
    }
  }
  else {
LAB_00128dd4:
    __dest = (uint *)0x0;
    uVar10 = 0xffffffff;
  }
  free(__ptr);
  if (local_70 != (void *)0x0) {
    free(local_70);
  }
  if (__dest != (uint *)0x0) {
    free(__dest);
  }
LAB_00128e04:
  if (*(long *)(lVar4 + 0x28) != local_68) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar10;
}



/* 00128f94 FUN_00128f94 */

void * FUN_00128f94(long param_1,ulong param_2,long param_3)

{
  void *pvVar1;
  size_t __size;
  ulong uVar2;
  
  uVar2 = *(ulong *)(param_3 + 0x18);
  if ((((uVar2 < param_2) && (__size = *(size_t *)(param_3 + 0x20), __size != 0)) &&
      (__size + uVar2 <= param_2)) && (pvVar1 = malloc(__size), pvVar1 != (void *)0x0)) {
    pvVar1 = memcpy(pvVar1,(void *)(uVar2 + param_1),__size);
    return pvVar1;
  }
  return (void *)0x0;
}



/* 00129000 FUN_00129000 */

undefined8 FUN_00129000(ulong *param_1,undefined8 param_2,undefined8 *param_3)

{
  ushort uVar1;
  undefined8 *__ptr;
  char *pcVar2;
  ulong uVar3;
  int *piVar4;
  ulong uVar5;
  ulong uVar6;
  
  uVar5 = *param_1;
  if (((uVar5 != 0) && (param_1[1] != 0)) &&
     (uVar3 = param_3[1] - uVar5, uVar5 <= (ulong)param_3[1])) {
    uVar1 = (ushort)param_1[3];
    uVar6 = (ulong)uVar1;
    if (uVar1 != 0) {
      param_3 = (undefined8 *)*param_3;
      piVar4 = (int *)param_1[2];
      do {
        if (((*piVar4 == 1) && (*(ulong *)(piVar4 + 4) <= uVar3)) &&
           (uVar3 < *(long *)(piVar4 + 10) + *(ulong *)(piVar4 + 4))) {
          __ptr = calloc(1,200);
          *param_3 = __ptr;
          if (__ptr == (undefined8 *)0x0) {
            return 1;
          }
          pcVar2 = strdup((char *)param_1[1]);
          *__ptr = pcVar2;
          if (pcVar2 == (char *)0x0) {
            free(__ptr);
            *param_3 = 0;
          }
          else {
            uVar3 = param_1[2];
            *(ushort *)(__ptr + 3) = uVar1;
            __ptr[1] = uVar5;
            __ptr[2] = uVar3;
          }
          return 1;
        }
        uVar6 = uVar6 - 1;
        piVar4 = piVar4 + 0xe;
      } while (uVar6 != 0);
    }
  }
  return 0;
}



/* 001290ec xdl_iterate_phdr_impl */

void xdl_iterate_phdr_impl(code *param_1,char *param_2,int param_3)

{
  long lVar1;
  int iVar2;
  ulong uVar3;
  int *piVar4;
  ulong uVar5;
  ulong *puVar6;
  code *pcVar7;
  FILE *local_90;
  code *local_88;
  char *local_80;
  undefined1 *local_78;
  code *local_70;
  long local_68;
  long local_48;
  
  lVar1 = tpidr_el0;
  local_48 = *(long *)(lVar1 + 0x28);
  if (PTR_dl_iterate_phdr_00153b00 == (undefined *)0x0) {
    uVar3 = 0;
    goto LAB_001291e4;
  }
  iVar2 = xdl_util_get_api_level();
  pcVar7 = (code *)0x0;
  local_90 = (FILE *)0x0;
  if (PTR_getauxval_00153af8 != (undefined *)0x0) {
    piVar4 = (int *)getauxval(7);
    if ((piVar4 != (int *)0x0) && (*piVar4 == 0x464c457f)) {
      uVar3 = (ulong)*(ushort *)(piVar4 + 0xe);
      local_78 = (undefined1 *)(*(long *)(piVar4 + 8) + (long)piVar4);
      local_70 = (code *)CONCAT62(local_70._2_6_,*(ushort *)(piVar4 + 0xe));
      local_80 = "/system/bin/linker64";
      if (uVar3 != 0) {
        puVar6 = (ulong *)(local_78 + 0x10);
        uVar5 = 0xffffffffffffffff;
        do {
          if ((int)puVar6[-2] == 1) {
            if (*puVar6 <= uVar5) {
              uVar5 = *puVar6;
            }
          }
          uVar3 = uVar3 - 1;
          puVar6 = puVar6 + 7;
        } while (uVar3 != 0);
        if (uVar5 != 0xffffffffffffffff) {
          pcVar7 = (code *)((long)piVar4 - uVar5);
          local_88 = pcVar7;
          uVar3 = (*param_1)(&local_88,0x40,param_2);
          if ((int)uVar3 != 0) goto LAB_001291e4;
          goto LAB_00129170;
        }
      }
    }
    pcVar7 = (code *)0x0;
  }
LAB_00129170:
  local_68 = (long)param_3;
  local_88 = param_1;
  local_80 = param_2;
  local_70 = pcVar7;
  if (iVar2 - 0x15U < 2) {
    local_78 = (undefined1 *)&local_90;
    xdl_linker_lock();
    uVar3 = dl_iterate_phdr(FUN_0012942c,&local_88);
    uVar3 = uVar3 & 0xffffffff;
    xdl_linker_unlock();
  }
  else {
    local_78 = (undefined1 *)&local_90;
    uVar3 = dl_iterate_phdr(FUN_0012942c,&local_88);
  }
  if (local_90 != (FILE *)0x0) {
    uVar3 = uVar3 & 0xffffffff;
    fclose(local_90);
  }
LAB_001291e4:
  if (*(long *)(lVar1 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar3);
  }
  return;
}



/* 0012928c xdl_iterate_get_full_pathname */

/* WARNING: Removing unreachable block (ram,0x001292bc) */

void xdl_iterate_get_full_pathname(void)

{
  long lVar1;
  undefined8 uVar2;
  long lVar3;
  
  lVar1 = tpidr_el0;
  lVar3 = *(long *)(lVar1 + 0x28);
  uVar2 = FUN_001292f0();
  if (*(long *)(lVar1 + 0x28) != lVar3) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar2);
  }
  return;
}



/* 001292f0 FUN_001292f0 */

void FUN_001292f0(ulong param_1,undefined8 param_2,undefined8 param_3,undefined8 *param_4)

{
  long lVar1;
  int iVar2;
  char *pcVar3;
  long lVar4;
  undefined8 uVar5;
  FILE *__stream;
  ulong local_468;
  ulong local_460;
  char acStack_458 [1024];
  long local_58;
  
  lVar1 = tpidr_el0;
  local_58 = *(long *)(lVar1 + 0x28);
  if ((FILE *)*param_4 == (FILE *)0x0) {
    __stream = fopen("/proc/self/maps","r");
    *param_4 = __stream;
    if (__stream == (FILE *)0x0) goto LAB_001293f8;
  }
  else {
    rewind((FILE *)*param_4);
    __stream = (FILE *)*param_4;
  }
  pcVar3 = fgets(acStack_458,0x400,__stream);
  while (pcVar3 != (char *)0x0) {
    iVar2 = sscanf(acStack_458,"%lx-%lx r",&local_460,&local_468);
    if (iVar2 == 2) {
      if (param_1 < local_460) break;
      if (param_1 < local_468) {
        lVar4 = __strchr_chk(acStack_458,0x2f,0x400);
        if (lVar4 != 0) {
          xdl_util_trim_ending();
          strlcpy(param_2,lVar4,param_3);
          uVar5 = 0;
          goto LAB_001293fc;
        }
        break;
      }
    }
    pcVar3 = fgets(acStack_458,0x400,(FILE *)*param_4);
  }
LAB_001293f8:
  uVar5 = 0xffffffff;
LAB_001293fc:
  if (*(long *)(lVar1 + 0x28) != local_58) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar5);
  }
  return;
}



/* 0012942c FUN_0012942c */

undefined4 FUN_0012942c(long *param_1,undefined8 param_2,undefined8 *param_3)

{
  code *pcVar1;
  undefined8 uVar2;
  char cVar3;
  long lVar4;
  undefined4 uVar5;
  int iVar6;
  long lVar7;
  ulong uVar8;
  ulong *puVar9;
  char *pcVar10;
  ulong uVar11;
  long local_488;
  char *local_480;
  long local_478;
  ushort local_470;
  char acStack_448 [1024];
  long local_48;
  
  lVar4 = tpidr_el0;
  local_48 = *(long *)(lVar4 + 0x28);
  lVar7 = *param_1;
  if (lVar7 != 0) {
    pcVar10 = (char *)param_1[1];
    if (pcVar10 != (char *)0x0) {
      cVar3 = *pcVar10;
      uVar5 = 0;
      if ((cVar3 == '\0') || (param_3[3] == lVar7)) goto LAB_00129544;
      pcVar1 = (code *)*param_3;
      uVar2 = param_3[1];
      local_478 = param_1[2];
      local_470 = *(ushort *)(param_1 + 3);
      if ((local_478 == 0) || (local_470 == 0)) {
        local_470 = *(ushort *)(lVar7 + 0x38);
        local_478 = *(long *)(lVar7 + 0x20) + lVar7;
      }
      local_488 = lVar7;
      local_480 = pcVar10;
      if (((cVar3 == '/') || (cVar3 == '[')) || ((param_3[4] & 1) == 0)) {
LAB_001294cc:
        uVar5 = (*pcVar1)(&local_488,param_2,uVar2);
        goto LAB_00129544;
      }
      if (local_470 != 0) {
        uVar11 = (ulong)(uint)local_470;
        puVar9 = (ulong *)(local_478 + 0x10);
        uVar8 = 0xffffffffffffffff;
        do {
          if ((int)puVar9[-2] == 1) {
            if (*puVar9 <= uVar8) {
              uVar8 = *puVar9;
            }
          }
          uVar11 = uVar11 - 1;
          puVar9 = puVar9 + 7;
        } while (uVar11 != 0);
        if (uVar8 != 0xffffffffffffffff) {
          iVar6 = FUN_001292f0(uVar8 + lVar7,acStack_448,0x400,param_3[2]);
          if (iVar6 == 0) {
            local_480 = acStack_448;
            goto LAB_001294cc;
          }
        }
      }
    }
  }
  uVar5 = 0;
LAB_00129544:
  if (*(long *)(lVar4 + 0x28) != local_48) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return uVar5;
}



/* 00129584 xdl_linker_lock */

int xdl_linker_lock(void)

{
  int iVar1;
  
  FUN_001295ac();
  if (DAT_00158510 == (pthread_mutex_t *)0x0) {
    return 0;
  }
  iVar1 = pthread_mutex_lock(DAT_00158510);
  return iVar1;
}



/* 001295ac FUN_001295ac */

ulong FUN_001295ac(ulong param_1)

{
  uint uVar1;
  long lVar2;
  
  if ((DAT_00158548 & 1) != 0) {
    return param_1;
  }
  pthread_mutex_lock((pthread_mutex_t *)&DAT_00158520);
  if ((DAT_00158548 & 1) != 0) goto code_r0x001296d4;
  lVar2 = xdl_open("linker64",0);
  if (lVar2 != 0) {
    uVar1 = xdl_util_get_api_level();
    if (uVar1 - 0x15 < 2) {
LAB_00129614:
      DAT_00158510 = xdl_dsym(lVar2,"__dl__ZL10g_dl_mutex",0);
    }
    else if ((uVar1 & 0xfffffffe) == 0x1a) {
      DAT_00158518 = xdl_dsym(lVar2,"__dl__Z8__dlopenPKciPKv",0);
    }
    else if ((uVar1 & 0xfffffffe) == 0x18) {
      DAT_00158518 = xdl_dsym(lVar2,"__dl__ZL10dlopen_extPKciPK17android_dlextinfoPv",0);
      if (DAT_00158518 == 0) {
        DAT_00158518 = xdl_dsym(lVar2,"__dl__Z9do_dlopenPKciPK17android_dlextinfoPv",0);
        goto LAB_00129614;
      }
    }
    else if (0x1b < (int)uVar1) {
      DAT_00158518 = xdl_sym(lVar2,"__loader_dlopen",0);
    }
    xdl_close(lVar2);
  }
  DAT_00158548 = 1;
code_r0x001296d4:
  uVar1 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_00158520);
  return (ulong)uVar1;
}



/* 001296e8 xdl_linker_unlock */

int xdl_linker_unlock(void)

{
  int iVar1;
  
  if (DAT_00158510 == (pthread_mutex_t *)0x0) {
    return 0;
  }
  iVar1 = pthread_mutex_unlock(DAT_00158510);
  return iVar1;
}



/* 001296fc xdl_linker_force_dlopen */

long xdl_linker_force_dlopen(undefined8 param_1)

{
  uint uVar1;
  uint uVar2;
  long lVar3;
  ulong uVar4;
  
  uVar1 = xdl_util_get_api_level();
  if ((int)uVar1 < 0x18) {
    lVar3 = dlopen(param_1,2);
    return lVar3;
  }
  uVar4 = FUN_001295ac();
  if (DAT_00158518 != (code *)0x0) {
    if ((DAT_00158574 & 1) == 0) {
      pthread_mutex_lock((pthread_mutex_t *)&DAT_0015854c);
      if ((DAT_00158574 & 1) == 0) {
        xdl_iterate_phdr_impl(FUN_001298f4,0,0);
        DAT_00158574 = 1;
      }
      uVar2 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_0015854c);
      uVar4 = (ulong)uVar2;
    }
    if ((uVar1 & 0x7ffffffe) == 0x18) {
      FUN_001295ac(uVar4);
      if (DAT_00158510 != (pthread_mutex_t *)0x0) {
        pthread_mutex_lock(DAT_00158510);
      }
      if (((((DAT_00158250 == 0) || (lVar3 = (*DAT_00158518)(param_1,2,0), lVar3 == 0)) &&
           ((DAT_00158268 == 0 || (lVar3 = (*DAT_00158518)(param_1,2,0), lVar3 == 0)))) &&
          ((DAT_00158280 == 0 || (lVar3 = (*DAT_00158518)(param_1,2,0), lVar3 == 0)))) &&
         ((DAT_00158298 == 0 || (lVar3 = (*DAT_00158518)(param_1,2,0), lVar3 == 0)))) {
        lVar3 = 0;
      }
      if (DAT_00158510 == (pthread_mutex_t *)0x0) {
        return lVar3;
      }
      pthread_mutex_unlock(DAT_00158510);
      return lVar3;
    }
    if ((DAT_00158250 != 0) && (lVar3 = (*DAT_00158518)(param_1,2), lVar3 != 0)) {
      return lVar3;
    }
    if ((DAT_00158268 != 0) && (lVar3 = (*DAT_00158518)(param_1,2), lVar3 != 0)) {
      return lVar3;
    }
    if ((DAT_00158280 != 0) && (lVar3 = (*DAT_00158518)(param_1,2), lVar3 != 0)) {
      return lVar3;
    }
    if ((DAT_00158298 != 0) && (lVar3 = (*DAT_00158518)(param_1,2), lVar3 != 0)) {
      return lVar3;
    }
  }
  return 0;
}



/* 001298f4 FUN_001298f4 */

undefined4 FUN_001298f4(long *param_1)

{
  int *piVar1;
  long lVar2;
  ulong uVar3;
  long *plVar4;
  undefined4 uVar5;
  long lVar6;
  ulong uVar7;
  
  if ((*param_1 == 0) || (param_1[1] == 0)) {
    uVar5 = 0;
  }
  else {
    lVar6 = 0;
    uVar5 = 1;
    do {
      lVar2 = lVar6 * 3;
      uVar3 = 0;
      if ((&DAT_00158260)[lVar6 * 3] != 0) {
        uVar7 = 0;
LAB_00129978:
        piVar1 = (int *)((&PTR_DAT_00158258)[lVar6 * 3] + uVar7 * 0x10);
        if (*piVar1 == 1) {
          uVar3 = xdl_util_ends_with(param_1[1],*(undefined8 *)(piVar1 + 2));
          if (((uVar3 & 1) != 0) && (uVar3 = (ulong)*(ushort *)(param_1 + 3), uVar3 != 0)) {
            plVar4 = (long *)(param_1[2] + 0x10);
            do {
              if ((int)plVar4[-2] == 1) goto LAB_00129a08;
              uVar3 = uVar3 - 1;
              plVar4 = plVar4 + 7;
            } while (uVar3 != 0);
          }
        }
        else if (((*piVar1 == 0) &&
                 (uVar3 = xdl_util_starts_with(param_1[1],*(undefined8 *)(piVar1 + 2)),
                 (uVar3 & 1) != 0)) && (uVar3 = (ulong)*(ushort *)(param_1 + 3), uVar3 != 0)) {
          plVar4 = (long *)(param_1[2] + 0x10);
          do {
            if ((int)plVar4[-2] == 1) goto LAB_00129a08;
            uVar3 = uVar3 - 1;
            plVar4 = plVar4 + 7;
          } while (uVar3 != 0);
        }
        goto LAB_00129968;
      }
LAB_00129938:
      lVar6 = lVar6 + 1;
      if ((&DAT_00158250)[lVar2] == 0 || uVar3 != 0) {
        uVar5 = 0;
      }
    } while (lVar6 != 4);
  }
  return uVar5;
LAB_00129a08:
  if (*plVar4 + *param_1 != 0) {
    (&DAT_00158250)[lVar2] = *plVar4 + *param_1;
    (&DAT_00158260)[lVar6 * 3] = uVar7;
  }
LAB_00129968:
  uVar3 = (&DAT_00158260)[lVar6 * 3];
  uVar7 = uVar7 + 1;
  if (uVar3 <= uVar7) goto LAB_00129938;
  goto LAB_00129978;
}



/* 00129a44 xdl_lzma_decompress */

void xdl_lzma_decompress(long param_1,long param_2,undefined8 *param_3,size_t *param_4)

{
  long lVar1;
  int iVar2;
  int iVar3;
  long lVar4;
  code *pcVar5;
  code *pcVar6;
  void *pvVar7;
  undefined8 uVar8;
  size_t sVar9;
  size_t __size;
  int local_1094;
  undefined1 *local_1090;
  undefined1 *puStack_1088;
  long local_1080;
  long local_1078;
  undefined1 auStack_1070 [4096];
  long local_70;
  
  lVar1 = tpidr_el0;
  local_70 = *(long *)(lVar1 + 0x28);
  local_1090 = &LAB_00129d20;
  puStack_1088 = &LAB_00129d28;
  iVar2 = xdl_util_get_api_level();
  if ((DAT_001585a0 & 1) == 0) {
    pthread_mutex_lock((pthread_mutex_t *)&DAT_00158578);
    if ((DAT_001585a0 & 1) == 0) {
      lVar4 = xdl_open("/system/lib64/liblzma.so",1);
      if (lVar4 != 0) {
        pcVar5 = (code *)xdl_sym(lVar4,"CrcGenerateTable",0);
        if (pcVar5 != (code *)0x0) {
          pcVar6 = (code *)xdl_sym(lVar4,"Crc64GenerateTable",0);
          if (pcVar6 != (code *)0x0) {
            DAT_001585b0 = (code *)xdl_sym(lVar4,"XzUnpacker_Construct",0);
            if (DAT_001585b0 != (code *)0x0) {
              DAT_001585c0 = (code *)xdl_sym(lVar4,"XzUnpacker_IsStreamWasFinished",0);
              if (DAT_001585c0 != (code *)0x0) {
                DAT_001585b8 = (code *)xdl_sym(lVar4,"XzUnpacker_Free",0);
                if (DAT_001585b8 != (code *)0x0) {
                  DAT_001585a8 = (code *)xdl_sym(lVar4,"XzUnpacker_Code",0);
                  if (DAT_001585a8 != (code *)0x0) {
                    (*pcVar5)();
                    (*pcVar6)();
                  }
                }
              }
            }
          }
        }
        xdl_close(lVar4);
      }
      DAT_001585a0 = 1;
    }
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_00158578);
  }
  if (DAT_001585a8 != (code *)0x0) {
    (*DAT_001585b0)(auStack_1070,&local_1090);
    __size = 0;
    lVar4 = 0;
    *param_3 = 0;
    *param_4 = param_2 << 1;
    do {
      sVar9 = *param_4;
      pvVar7 = (void *)*param_3;
      *param_4 = sVar9 << 1;
      pvVar7 = realloc(pvVar7,sVar9 << 1);
      *param_3 = pvVar7;
      if (pvVar7 == (void *)0x0) {
LAB_00129c84:
        (*DAT_001585b8)(auStack_1070);
        goto LAB_00129c94;
      }
      local_1078 = param_2 - lVar4;
      local_1080 = *param_4 - __size;
      if (iVar2 < 10) {
        iVar3 = (*DAT_001585a8)(auStack_1070,(long)pvVar7 + __size,&local_1080,param_1 + lVar4,
                                &local_1078,0,&local_1094);
        if (iVar3 == 0) goto LAB_00129bfc;
LAB_00129c7c:
        free((void *)*param_3);
        goto LAB_00129c84;
      }
      iVar3 = (*DAT_001585a8)();
      if (iVar3 != 0) goto LAB_00129c7c;
LAB_00129bfc:
      lVar4 = local_1078 + lVar4;
      __size = local_1080 + __size;
    } while (local_1094 == 2);
    (*DAT_001585b8)(auStack_1070);
    iVar2 = (*DAT_001585c0)(auStack_1070);
    if (iVar2 != 0) {
      pvVar7 = (void *)*param_3;
      *param_4 = __size;
      pvVar7 = realloc(pvVar7,__size);
      uVar8 = 0;
      *param_3 = pvVar7;
      goto LAB_00129c98;
    }
    free((void *)*param_3);
  }
LAB_00129c94:
  uVar8 = 0xffffffff;
LAB_00129c98:
  if (*(long *)(lVar1 + 0x28) != local_70) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail(uVar8);
  }
  return;
}



/* 00129d30 xdl_util_starts_with */

bool xdl_util_starts_with(char *param_1,char *param_2)

{
  char cVar1;
  
  cVar1 = *param_1;
  if (cVar1 != '\0') {
    do {
      param_1 = param_1 + 1;
      if (cVar1 != *param_2) break;
      cVar1 = *param_1;
      param_2 = param_2 + 1;
    } while (cVar1 != '\0');
  }
  return *param_2 == '\0';
}



/* 00129d64 xdl_util_ends_with */

bool xdl_util_ends_with(char *param_1,char *param_2)

{
  bool bVar1;
  int iVar2;
  size_t sVar3;
  size_t sVar4;
  
  sVar3 = strlen(param_1);
  sVar4 = strlen(param_2);
  if (sVar3 < sVar4) {
    bVar1 = false;
  }
  else {
    iVar2 = strcmp(param_1 + (sVar3 - sVar4),param_2);
    bVar1 = iVar2 == 0;
  }
  return bVar1;
}



/* 00129dc0 xdl_util_trim_ending */

long xdl_util_trim_ending(byte *param_1)

{
  size_t sVar1;
  byte *pbVar2;
  byte *pbVar3;
  
  sVar1 = strlen((char *)param_1);
  pbVar2 = param_1 + sVar1;
  if (0 < (long)sVar1) {
    do {
      pbVar3 = pbVar2 + -1;
      if ((*pbVar3 != 0x20) && (*pbVar3 - 0xe < 0xfffffffb)) break;
      *pbVar3 = 0;
      pbVar2 = pbVar3;
    } while (param_1 < pbVar3);
  }
  return (long)pbVar2 - (long)param_1;
}



/* 00129e20 xdl_util_get_api_level */

void xdl_util_get_api_level(void)

{
  long lVar1;
  int iVar2;
  FILE *__stream;
  char *pcVar3;
  char *pcVar4;
  char cVar5;
  char cVar6;
  char local_b8 [21];
  char acStack_a3 [107];
  long local_38;
  
  lVar1 = tpidr_el0;
  local_38 = *(long *)(lVar1 + 0x28);
  if (DAT_00158340 < 0) {
    __system_property_get("ro.build.version.sdk",local_b8);
    iVar2 = atoi(local_b8);
    if (iVar2 < 0) {
      __stream = fopen("/system/build.prop","r");
      if (__stream == (FILE *)0x0) {
        iVar2 = -1;
      }
      else {
        do {
          pcVar3 = fgets(local_b8,0x80,__stream);
          if (pcVar3 == (char *)0x0) {
            fclose(__stream);
            iVar2 = -1;
            goto LAB_00129e68;
          }
          if (local_b8[0] == '\0') {
            pcVar3 = "ro.build.version.sdk=";
          }
          else {
            pcVar3 = "ro.build.version.sdk=";
            pcVar4 = (char *)((ulong)local_b8 | 1);
            cVar5 = local_b8[0];
            do {
              cVar6 = *pcVar3;
              if (cVar5 != cVar6) goto LAB_00129edc;
              cVar5 = *pcVar4;
              pcVar3 = pcVar3 + 1;
              pcVar4 = pcVar4 + 1;
            } while (cVar5 != '\0');
          }
          cVar6 = *pcVar3;
LAB_00129edc:
        } while (cVar6 != '\0');
        iVar2 = atoi(acStack_a3);
        fclose(__stream);
        if (iVar2 < 1) {
          iVar2 = -1;
        }
      }
    }
LAB_00129e68:
    if (iVar2 < 0x11) {
      iVar2 = 0x10;
    }
    DAT_00158340 = iVar2;
  }
  if (*(long *)(lVar1 + 0x28) != local_38) {
                    /* WARNING: Subroutine does not return */
    __stack_chk_fail();
  }
  return;
}



/* 00129f60 std::__ndk1::__next_prime */

/* std::__ndk1::__next_prime(unsigned long) */

ulong std::__ndk1::__next_prime(ulong param_1)

{
  uint *puVar1;
  uint *puVar2;
  ulong uVar3;
  ulong uVar4;
  long lVar5;
  long lVar6;
  ulong uVar7;
  ulong uVar8;
  ulong uVar9;
  
  if (param_1 < 0xd4) {
    uVar3 = 0x30;
    puVar2 = &DAT_001150f4;
    do {
      uVar4 = uVar3 >> 1;
      puVar1 = puVar2 + uVar4 + 1;
      uVar3 = uVar3 + ~uVar4;
      if (param_1 <= puVar2[uVar4]) {
        puVar1 = puVar2;
        uVar3 = uVar4;
      }
      puVar2 = puVar1;
    } while (uVar3 != 0);
    return (ulong)*puVar1;
  }
  if (0xffffffffffffffc5 < param_1) {
                    /* WARNING: Subroutine does not return */
    FUN_0012a680("__next_prime overflow");
  }
  uVar4 = 0x30;
  uVar3 = param_1 / 0xd2;
  puVar2 = &DAT_001151b4;
  do {
    uVar7 = uVar4 >> 1;
    puVar1 = puVar2 + uVar7 + 1;
    uVar4 = uVar4 + ~uVar7;
    if (param_1 % 0xd2 <= (ulong)puVar2[uVar7]) {
      puVar1 = puVar2;
      uVar4 = uVar7;
    }
    puVar2 = puVar1;
  } while (uVar4 != 0);
  lVar5 = (long)(puVar1 + -0x4546d) >> 2;
  do {
    uVar4 = uVar3 * 0xd2 + (ulong)(uint)(&DAT_001151b4)[lVar5];
    lVar6 = 0x14;
    do {
      uVar8 = (ulong)*(uint *)((long)&DAT_001150f4 + lVar6);
      uVar7 = 0;
      if (uVar8 != 0) {
        uVar7 = uVar4 / uVar8;
      }
      if (uVar7 < uVar8) {
        return uVar4;
      }
      if (uVar4 == uVar7 * uVar8) goto LAB_0012a65c;
      lVar6 = lVar6 + 4;
    } while (lVar6 != 0xbc);
    uVar7 = 0x1a3;
    do {
      uVar9 = uVar7 - 0xd0;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar9) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xc6;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xc6) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xc4;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xc4) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xc0;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xc0) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xbe;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xbe) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xba;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xba) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xb4;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xb4) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xb2;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xb2) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xac;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xac) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xa8;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xa8) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xa6;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xa6) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xa2;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xa2) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x9c;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x9c) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x96;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x96) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x94;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x94) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x8e;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x8e) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x8a;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x8a) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x88;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x88) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x82;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x82) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x7e;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x7e) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x78;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x78) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x70;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x70) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x6c;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x6c) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x6a;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x6a) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x66;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x66) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 100;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 100) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x60;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x60) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x58;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x58) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x52;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x52) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x4e;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x4e) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x48;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x48) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x46;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x46) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x42;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x42) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x3c;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x3c) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x3a;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x3a) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x34;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x34) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x2e;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x2e) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x2a;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x2a) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x28;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x28) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x24;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x24) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x1e;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x1e) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x1c;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x1c) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x16;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x16) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x12;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x12) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0x10;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0x10) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 0xc;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 0xc) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar9 = uVar7 - 10;
      uVar8 = 0;
      if (uVar9 != 0) {
        uVar8 = uVar4 / uVar9;
      }
      if (uVar8 < uVar7 - 10) {
        return uVar4;
      }
      if (uVar4 == uVar8 * uVar9) break;
      uVar8 = 0;
      if (uVar7 != 0) {
        uVar8 = uVar4 / uVar7;
      }
      if (uVar8 < uVar7) {
        return uVar4;
      }
      uVar8 = uVar8 * uVar7;
      uVar7 = uVar7 + 0xd2;
    } while (uVar4 != uVar8);
LAB_0012a65c:
    if (lVar5 == 0x2f) {
      uVar3 = uVar3 + 1;
    }
    lVar6 = 0;
    if (lVar5 != 0x2f) {
      lVar6 = lVar5 + 1;
    }
    lVar5 = lVar6;
  } while( true );
}



/* 0012a680 FUN_0012a680 */

void FUN_0012a680(undefined8 param_1)

{
  undefined8 uVar1;
  
  uVar1 = __cxa_allocate_exception(0x10);
                    /* try { // try from 0012a6a0 to 0012a6a7 has its CatchHandler @ 0012a6c0 */
  FUN_0012a6d4(uVar1,param_1);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(uVar1,PTR_typeinfo_00153b08,PTR__range_error_00153b10);
}



/* 0012a6d4 FUN_0012a6d4 */

void FUN_0012a6d4(runtime_error *param_1,char *param_2)

{
  std::runtime_error::runtime_error(param_1,param_2);
  *(undefined **)param_1 = PTR_vtable_00153b18 + 0x10;
  return;
}



/* 0012a70c std::logic_error::logic_error */

/* std::logic_error::logic_error(std::__ndk1::basic_string<char, std::__ndk1::char_traits<char>,
   std::__ndk1::allocator<char> > const&) */

void __thiscall std::logic_error::logic_error(logic_error *this,basic_string *param_1)

{
  size_t sVar1;
  size_t *psVar2;
  basic_string *__s;
  
  *(undefined **)this = PTR_vtable_00153b20 + 0x10;
  __s = *(basic_string **)(param_1 + 0x10);
  if (((byte)*param_1 & 1) == 0) {
    __s = param_1 + 1;
  }
  sVar1 = strlen((char *)__s);
                    /* try { // try from 0012a750 to 0012a757 has its CatchHandler @ 0012a78c */
  psVar2 = operator_new(sVar1 + 0x19);
  *psVar2 = sVar1;
  psVar2[1] = sVar1;
  *(undefined4 *)(psVar2 + 2) = 0;
  memcpy(psVar2 + 3,__s,sVar1 + 1);
  *(size_t **)(this + 8) = psVar2 + 3;
  return;
}



/* 0012a7a0 std::logic_error::logic_error */

/* std::logic_error::logic_error(char const*) */

void __thiscall std::logic_error::logic_error(logic_error *this,char *param_1)

{
  size_t sVar1;
  size_t *psVar2;
  
  *(undefined **)this = PTR_vtable_00153b20 + 0x10;
  sVar1 = strlen(param_1);
                    /* try { // try from 0012a7d8 to 0012a7df has its CatchHandler @ 0012a814 */
  psVar2 = operator_new(sVar1 + 0x19);
  *psVar2 = sVar1;
  psVar2[1] = sVar1;
  *(undefined4 *)(psVar2 + 2) = 0;
  memcpy(psVar2 + 3,param_1,sVar1 + 1);
  *(size_t **)(this + 8) = psVar2 + 3;
  return;
}



/* 0012a828 std::logic_error::logic_error */

/* std::logic_error::logic_error(std::logic_error const&) */

void __thiscall std::logic_error::logic_error(logic_error *this,logic_error *param_1)

{
  long lVar1;
  
  lVar1 = *(long *)(param_1 + 8);
  *(undefined **)this = PTR_vtable_00153b20 + 0x10;
  *(long *)(this + 8) = lVar1;
  FUN_00146d40(1,lVar1 + -8);
  return;
}



/* 0012a860 std::logic_error::operator= */

/* std::logic_error::TEMPNAMEPLACEHOLDERVALUE(std::logic_error const&) */

logic_error * __thiscall std::logic_error::operator=(logic_error *this,logic_error *param_1)

{
  int iVar1;
  long lVar2;
  long lVar3;
  
  lVar2 = *(long *)(param_1 + 8);
  lVar3 = *(long *)(this + 8);
  *(long *)(this + 8) = lVar2;
  FUN_00146d40(1,lVar2 + -8);
  iVar1 = FUN_00146d40(0xffffffff,lVar3 + -8);
  if (iVar1 + -1 < 0) {
    operator_delete((void *)(lVar3 + -0x18));
  }
  return this;
}



/* 0012a8bc std::runtime_error::runtime_error */

/* std::runtime_error::runtime_error(std::__ndk1::basic_string<char, std::__ndk1::char_traits<char>,
   std::__ndk1::allocator<char> > const&) */

void __thiscall std::runtime_error::runtime_error(runtime_error *this,basic_string *param_1)

{
  size_t sVar1;
  size_t *psVar2;
  basic_string *__s;
  
  *(undefined **)this = PTR_vtable_00153b28 + 0x10;
  __s = *(basic_string **)(param_1 + 0x10);
  if (((byte)*param_1 & 1) == 0) {
    __s = param_1 + 1;
  }
  sVar1 = strlen((char *)__s);
                    /* try { // try from 0012a900 to 0012a907 has its CatchHandler @ 0012a93c */
  psVar2 = operator_new(sVar1 + 0x19);
  *psVar2 = sVar1;
  psVar2[1] = sVar1;
  *(undefined4 *)(psVar2 + 2) = 0;
  memcpy(psVar2 + 3,__s,sVar1 + 1);
  *(size_t **)(this + 8) = psVar2 + 3;
  return;
}



/* 0012a950 std::runtime_error::runtime_error */

/* std::runtime_error::runtime_error(char const*) */

void __thiscall std::runtime_error::runtime_error(runtime_error *this,char *param_1)

{
  size_t sVar1;
  size_t *psVar2;
  
  *(undefined **)this = PTR_vtable_00153b28 + 0x10;
  sVar1 = strlen(param_1);
                    /* try { // try from 0012a988 to 0012a98f has its CatchHandler @ 0012a9c4 */
  psVar2 = operator_new(sVar1 + 0x19);
  *psVar2 = sVar1;
  psVar2[1] = sVar1;
  *(undefined4 *)(psVar2 + 2) = 0;
  memcpy(psVar2 + 3,param_1,sVar1 + 1);
  *(size_t **)(this + 8) = psVar2 + 3;
  return;
}



/* 0012a9d8 std::runtime_error::runtime_error */

/* std::runtime_error::runtime_error(std::runtime_error const&) */

void __thiscall std::runtime_error::runtime_error(runtime_error *this,runtime_error *param_1)

{
  long lVar1;
  
  lVar1 = *(long *)(param_1 + 8);
  *(undefined **)this = PTR_vtable_00153b28 + 0x10;
  *(long *)(this + 8) = lVar1;
  FUN_00146d40(1,lVar1 + -8);
  return;
}



/* 0012aa10 std::runtime_error::operator= */

/* std::runtime_error::TEMPNAMEPLACEHOLDERVALUE(std::runtime_error const&) */

runtime_error * __thiscall std::runtime_error::operator=(runtime_error *this,runtime_error *param_1)

{
  int iVar1;
  long lVar2;
  long lVar3;
  
  lVar2 = *(long *)(param_1 + 8);
  lVar3 = *(long *)(this + 8);
  *(long *)(this + 8) = lVar2;
  FUN_00146d40(1,lVar2 + -8);
  iVar1 = FUN_00146d40(0xffffffff,lVar3 + -8);
  if (iVar1 + -1 < 0) {
    operator_delete((void *)(lVar3 + -0x18));
  }
  return this;
}



/* 0012aa6c std::__ndk1::__throw_runtime_error */

/* std::__ndk1::__throw_runtime_error(char const*) */

void std::__ndk1::__throw_runtime_error(char *param_1)

{
  runtime_error *this;
  
  this = (runtime_error *)__cxa_allocate_exception(0x10);
                    /* try { // try from 0012aa8c to 0012aa93 has its CatchHandler @ 0012aaac */
  runtime_error::runtime_error(this,param_1);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(this,PTR_typeinfo_00153b30,PTR__range_error_00153b38);
}



/* 0012aac0 std::get_unexpected */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::get_unexpected() */

undefined8 std::get_unexpected(void)

{
  return *(undefined8 *)PTR___cxa_unexpected_handler_00153b40;
}



/* 0012aad4 std::terminate */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::terminate() */

void std::terminate(void)

{
  long *plVar1;
  ulong uVar2;
  long unaff_x19;
  
                    /* try { // try from 0012aadc to 0012ab03 has its CatchHandler @ 0012ab10 */
  plVar1 = (long *)__cxa_get_globals_fast();
  if ((plVar1 != (long *)0x0) && (unaff_x19 = *plVar1, unaff_x19 != 0)) goto LAB_0012aafc;
  do {
    FUN_0012ab60(*(undefined8 *)PTR___cxa_terminate_handler_00153b48);
LAB_0012aafc:
    uVar2 = FUN_001450d4(unaff_x19 + 0x60);
  } while ((uVar2 & 1) == 0);
  FUN_0012ab60(*(undefined8 *)(unaff_x19 + 0x28));
                    /* WARNING: Subroutine does not return */
                    /* catch(type#1 @ 00000000) { ... } // from try @ 0012aadc with catch @ 0012ab10
                        */
  FUN_00121e4c();
}



/* 0012ab14 FUN_0012ab14 */

void FUN_0012ab14(code *param_1)

{
  (*param_1)();
                    /* WARNING: Subroutine does not return */
  FUN_0012b1a0("unexpected_handler unexpectedly returned");
}



/* 0012ab30 std::unexpected */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::unexpected() */

undefined8 std::unexpected(void)

{
  FUN_0012ab14(*(undefined8 *)PTR___cxa_unexpected_handler_00153b40);
  return *(undefined8 *)PTR___cxa_terminate_handler_00153b48;
}



/* 0012ab4c std::get_terminate */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::get_terminate() */

undefined8 std::get_terminate(void)

{
  return *(undefined8 *)PTR___cxa_terminate_handler_00153b48;
}



/* 0012ab60 FUN_0012ab60 */

void FUN_0012ab60(code *param_1)

{
                    /* try { // try from 0012ab6c to 0012ab7b has its CatchHandler @ 0012ab7c */
  (*param_1)();
                    /* WARNING: Subroutine does not return */
  FUN_0012b1a0("terminate_handler unexpectedly returned");
}



/* 0012ab90 std::get_new_handler */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::get_new_handler() */

undefined8 std::get_new_handler(void)

{
  return *(undefined8 *)PTR___cxa_new_handler_00153b50;
}



/* 0012aba4 FUN_0012aba4 */

void FUN_0012aba4(void)

{
  undefined *puVar1;
  long *plVar2;
  ulong uVar3;
  long lVar4;
  undefined8 uVar5;
  long lVar6;
  long lVar7;
  long *local_18;
  
  plVar2 = (long *)__cxa_get_globals_fast();
  if ((plVar2 == (long *)0x0) || (lVar6 = *plVar2, lVar6 == 0)) {
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("terminating");
  }
  uVar3 = FUN_001450d4(lVar6 + 0x60);
  if ((uVar3 & 1) == 0) {
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("terminating due to %s foreign exception",PTR_s_uncaught_00158358);
  }
  lVar4 = FUN_001450c8(lVar6 + 0x60);
  if (lVar4 == 0x434c4e47432b2b01) {
    local_18 = *(long **)(lVar6 + 8);
  }
  else {
    local_18 = (long *)(lVar6 + 0x80);
  }
  lVar7 = *(long *)(lVar6 + 0x10);
  lVar6 = *(long *)(lVar7 + 8);
  lVar4 = __cxa_demangle(lVar6,0,0,0);
  if (lVar4 != 0) {
    lVar6 = lVar4;
  }
                    /* try { // try from 0012ac6c to 0012ac7b has its CatchHandler @ 0012acd4 */
  uVar3 = (**(code **)(*(long *)PTR_typeinfo_00153ac0 + 0x20))
                    (PTR_typeinfo_00153ac0,lVar7,&local_18);
  puVar1 = PTR_s_uncaught_00158358;
  if ((uVar3 & 1) == 0) {
                    /* try { // try from 0012acb8 to 0012acc7 has its CatchHandler @ 0012acd4 */
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("terminating due to %s exception of type %s",PTR_s_uncaught_00158358,lVar6);
  }
  uVar5 = (**(code **)(*local_18 + 0x10))();
                    /* try { // try from 0012ac9c to 0012acaf has its CatchHandler @ 0012acc8 */
                    /* WARNING: Subroutine does not return */
  FUN_0012b1a0("terminating due to %s exception of type %s: %s",puVar1,lVar6,uVar5);
}



/* 0012ad10 std::set_unexpected */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::set_unexpected(void (*)()) */

void std::set_unexpected(_func_void *param_1)

{
  _func_void *p_Var1;
  
  p_Var1 = (_func_void *)&LAB_0012acf0;
  if (param_1 != (_func_void *)0x0) {
    p_Var1 = param_1;
  }
  FUN_00146940(p_Var1,PTR___cxa_unexpected_handler_00153b40);
  return;
}



/* 0012ad44 std::set_terminate */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::set_terminate(void (*)()) */

void std::set_terminate(_func_void *param_1)

{
  code *pcVar1;
  
  pcVar1 = FUN_0012aba4;
  if (param_1 != (_func_void *)0x0) {
    pcVar1 = param_1;
  }
  FUN_00146940(pcVar1,PTR___cxa_terminate_handler_00153b48);
  return;
}



/* 0012ad78 std::set_new_handler */

/* WARNING: Unknown calling convention -- yet parameter storage is locked */
/* std::set_new_handler(void (*)()) */

void std::set_new_handler(_func_void *param_1)

{
  FUN_00146940(param_1,PTR___cxa_new_handler_00153b50);
  return;
}



/* 0012ada4 FUN_0012ada4 */

void FUN_0012ada4(void)

{
  return;
}



/* 0012adac __cxa_get_globals */

void __cxa_get_globals(void)

{
  __emutls_get_address(&DAT_00158360);
  return;
}



/* 0012add0 __cxa_get_globals_fast */

void __cxa_get_globals_fast(void)

{
  __emutls_get_address(&DAT_00158360);
  return;
}



/* 0012adf4 __cxa_pure_virtual */

void __cxa_pure_virtual(void)

{
                    /* WARNING: Subroutine does not return */
  FUN_0012b1a0("Pure virtual function called!");
}



/* 0012ae0c __cxa_deleted_virtual */

void __cxa_deleted_virtual(void)

{
                    /* WARNING: Subroutine does not return */
  FUN_0012b1a0("Deleted virtual function called!");
}



/* 0012ae24 std::bad_array_new_length::~bad_array_new_length */

/* std::bad_array_new_length::~bad_array_new_length() */

void __thiscall std::bad_array_new_length::~bad_array_new_length(bad_array_new_length *this)

{
  return;
}



/* 0012ae2c std::exception::~exception */

/* std::exception::~exception() */

void __thiscall std::exception::~exception(exception *this)

{
  bad_array_new_length::~bad_array_new_length((bad_array_new_length *)this);
  operator_delete(this);
  return;
}



/* 0012ae58 std::exception::what */

/* std::exception::what() const */

char * std::exception::what(void)

{
  return "std::exception";
}



/* 0012ae68 std::bad_exception::~bad_exception */

/* std::bad_exception::~bad_exception() */

void __thiscall std::bad_exception::~bad_exception(bad_exception *this)

{
  bad_array_new_length::~bad_array_new_length((bad_array_new_length *)this);
  operator_delete(this);
  return;
}



/* 0012ae94 std::bad_exception::what */

/* std::bad_exception::what() const */

char * std::bad_exception::what(void)

{
  return "std::bad_exception";
}



/* 0012aea4 std::bad_alloc::bad_alloc */

/* std::bad_alloc::bad_alloc() */

void __thiscall std::bad_alloc::bad_alloc(bad_alloc *this)

{
  *(undefined **)this = PTR_vtable_00153b60 + 0x10;
  return;
}



/* 0012aebc std::bad_alloc::~bad_alloc */

/* std::bad_alloc::~bad_alloc() */

void __thiscall std::bad_alloc::~bad_alloc(bad_alloc *this)

{
  bad_array_new_length::~bad_array_new_length((bad_array_new_length *)this);
  operator_delete(this);
  return;
}



/* 0012aee8 std::bad_alloc::what */

/* std::bad_alloc::what() const */

char * std::bad_alloc::what(void)

{
  return "std::bad_alloc";
}



/* 0012aef8 std::bad_array_new_length::bad_array_new_length */

/* std::bad_array_new_length::bad_array_new_length() */

void __thiscall std::bad_array_new_length::bad_array_new_length(bad_array_new_length *this)

{
  *(undefined **)this = PTR_vtable_00153b70 + 0x10;
  return;
}



/* 0012af10 std::bad_array_new_length::~bad_array_new_length */

/* std::bad_array_new_length::~bad_array_new_length() */

void __thiscall std::bad_array_new_length::~bad_array_new_length(bad_array_new_length *this)

{
  ~bad_array_new_length(this);
  operator_delete(this);
  return;
}



/* 0012af3c std::bad_array_new_length::what */

/* std::bad_array_new_length::what() const */

char * std::bad_array_new_length::what(void)

{
  return "bad_array_new_length";
}



/* 0012af4c std::invalid_argument::~invalid_argument */

/* std::invalid_argument::~invalid_argument() */

void __thiscall std::invalid_argument::~invalid_argument(invalid_argument *this)

{
  int iVar1;
  long lVar2;
  
  lVar2 = *(long *)(this + 8);
  *(undefined **)this = PTR_vtable_00153b20 + 0x10;
  iVar1 = FUN_00146d40(0xffffffff,lVar2 + -8);
  if (iVar1 + -1 < 0) {
    operator_delete((void *)(lVar2 + -0x18));
  }
  bad_array_new_length::~bad_array_new_length((bad_array_new_length *)this);
  return;
}



/* 0012afa4 std::logic_error::~logic_error */

/* std::logic_error::~logic_error() */

void __thiscall std::logic_error::~logic_error(logic_error *this)

{
  invalid_argument::~invalid_argument((invalid_argument *)this);
  operator_delete(this);
  return;
}



/* 0012afd0 std::logic_error::what */

/* std::logic_error::what() const */

undefined8 __thiscall std::logic_error::what(logic_error *this)

{
  return *(undefined8 *)(this + 8);
}



/* 0012afdc std::range_error::~range_error */

/* std::range_error::~range_error() */

void __thiscall std::range_error::~range_error(range_error *this)

{
  int iVar1;
  long lVar2;
  
  lVar2 = *(long *)(this + 8);
  *(undefined **)this = PTR_vtable_00153b28 + 0x10;
  iVar1 = FUN_00146d40(0xffffffff,lVar2 + -8);
  if (iVar1 + -1 < 0) {
    operator_delete((void *)(lVar2 + -0x18));
  }
  bad_array_new_length::~bad_array_new_length((bad_array_new_length *)this);
  return;
}



/* 0012b034 std::runtime_error::~runtime_error */

/* std::runtime_error::~runtime_error() */

void __thiscall std::runtime_error::~runtime_error(runtime_error *this)

{
  range_error::~range_error((range_error *)this);
  operator_delete(this);
  return;
}



/* 0012b060 std::runtime_error::what */

/* std::runtime_error::what() const */

undefined8 __thiscall std::runtime_error::what(runtime_error *this)

{
  return *(undefined8 *)(this + 8);
}



/* 0012b06c std::domain_error::~domain_error */

/* std::domain_error::~domain_error() */

void __thiscall std::domain_error::~domain_error(domain_error *this)

{
  invalid_argument::~invalid_argument((invalid_argument *)this);
  operator_delete(this);
  return;
}



/* 0012b098 std::invalid_argument::~invalid_argument */

/* std::invalid_argument::~invalid_argument() */

void __thiscall std::invalid_argument::~invalid_argument(invalid_argument *this)

{
  ~invalid_argument(this);
  operator_delete(this);
  return;
}



/* 0012b0c4 std::length_error::~length_error */

/* std::length_error::~length_error() */

void __thiscall std::length_error::~length_error(length_error *this)

{
  invalid_argument::~invalid_argument((invalid_argument *)this);
  operator_delete(this);
  return;
}



/* 0012b0f0 std::out_of_range::~out_of_range */

/* std::out_of_range::~out_of_range() */

void __thiscall std::out_of_range::~out_of_range(out_of_range *this)

{
  invalid_argument::~invalid_argument((invalid_argument *)this);
  operator_delete(this);
  return;
}



/* 0012b11c std::range_error::~range_error */

/* std::range_error::~range_error() */

void __thiscall std::range_error::~range_error(range_error *this)

{
  ~range_error(this);
  operator_delete(this);
  return;
}



/* 0012b148 std::overflow_error::~overflow_error */

/* std::overflow_error::~overflow_error() */

void __thiscall std::overflow_error::~overflow_error(overflow_error *this)

{
  range_error::~range_error((range_error *)this);
  operator_delete(this);
  return;
}



/* 0012b174 std::underflow_error::~underflow_error */

/* std::underflow_error::~underflow_error() */

void __thiscall std::underflow_error::~underflow_error(underflow_error *this)

{
  range_error::~range_error((range_error *)this);
  operator_delete(this);
  return;
}



/* 0012b1a0 FUN_0012b1a0 */

void FUN_0012b1a0(char *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
                 undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8)

{
  undefined *puVar1;
  undefined1 auStack_f0 [8];
  undefined8 local_e8;
  undefined8 uStack_e0;
  undefined8 local_d8;
  undefined8 uStack_d0;
  undefined8 local_c8;
  undefined8 uStack_c0;
  undefined8 local_b8;
  undefined1 *local_b0;
  undefined1 **ppuStack_a8;
  undefined1 *puStack_a0;
  undefined8 uStack_98;
  undefined1 *local_90;
  undefined1 **ppuStack_88;
  undefined1 *puStack_80;
  undefined8 uStack_78;
  char *local_38;
  
  puVar1 = PTR___sF_00153af0;
  local_e8 = param_2;
  uStack_e0 = param_3;
  local_d8 = param_4;
  uStack_d0 = param_5;
  local_c8 = param_6;
  uStack_c0 = param_7;
  local_b8 = param_8;
  fwrite("libc++abi: ",0xb,1,(FILE *)(PTR___sF_00153af0 + 0x130));
  uStack_78 = 0xffffff80ffffffc8;
  local_90 = (undefined1 *)register0x00000008;
  ppuStack_88 = &local_b0;
  puStack_80 = auStack_f0;
  vfprintf((FILE *)(puVar1 + 0x130),param_1,&local_90);
  fputc(10,(FILE *)(puVar1 + 0x130));
  uStack_98 = 0xffffff80ffffffc8;
  local_b0 = (undefined1 *)register0x00000008;
  ppuStack_a8 = &local_b0;
  puStack_a0 = auStack_f0;
  vasprintf(&local_38,param_1,&local_b0);
  android_set_abort_message(local_38);
  openlog("libc++abi",0,0);
  syslog(2,"%s",local_38);
  closelog();
                    /* WARNING: Subroutine does not return */
  abort();
}



/* 0012b4c4 FUN_0012b4c4 */

bool FUN_0012b4c4(long param_1,long param_2,long *param_3)

{
  bool bVar1;
  long *local_78;
  undefined8 uStack_70;
  long local_68;
  undefined8 uStack_60;
  long local_58;
  undefined8 uStack_50;
  undefined8 local_48;
  undefined7 uStack_40;
  undefined1 local_39;
  undefined7 uStack_38;
  undefined8 uStack_31;
  undefined1 local_29;
  undefined8 local_28;
  
  if (*(long *)(param_1 + 8) == *(long *)(param_2 + 8)) {
    bVar1 = true;
  }
  else {
    local_78 = (long *)__dynamic_cast(param_2,PTR_typeinfo_00153b98,PTR_typeinfo_00153ba0,0);
    bVar1 = false;
    if (local_78 != (long *)0x0) {
      if (*param_3 == 0) {
                    /* WARNING: Subroutine does not return */
        FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/private_typeinfo.cpp",0x1d9,
                     "catching a class without an object?");
      }
      local_28 = 0;
      uStack_60 = 0xffffffffffffffff;
      local_29 = 1;
      uStack_70 = 0;
      uStack_38 = 0;
      uStack_50 = 0;
      local_58 = 0;
      uStack_40 = 0;
      local_39 = 0;
      local_48 = 0;
      uStack_31 = 0x100;
      local_68 = param_1;
      (**(code **)(*local_78 + 0x38))(local_78,&local_78,*param_3,1);
      bVar1 = (int)local_48 == 1;
      if (bVar1) {
        *param_3 = local_58;
      }
    }
  }
  return bVar1;
}



/* 0012b5b0 __dynamic_cast */

long __dynamic_cast(long *param_1,undefined8 param_2,long *param_3,long param_4)

{
  long *plVar1;
  bool bVar2;
  long lVar3;
  long lVar4;
  long *local_98;
  long *plStack_90;
  long *local_88;
  long lStack_80;
  long local_78;
  long lStack_70;
  undefined8 local_68;
  int iStack_60;
  int iStack_5c;
  int local_58;
  undefined4 uStack_54;
  undefined4 local_50;
  undefined4 local_4c;
  undefined8 local_48;
  
  lVar3 = *(long *)(*param_1 + -0x10);
  plVar1 = *(long **)(*param_1 + -8);
  lVar4 = (long)param_1 + lVar3;
  lStack_80 = param_4;
  if (plVar1[1] == param_3[1]) {
    if (param_4 < 0) {
      if (param_4 == -2) {
        return 0;
      }
      local_50 = 1;
      local_58 = 0;
      uStack_54 = 0;
      local_48 = 0;
      lStack_70 = 0;
      local_78 = 0;
      iStack_60 = 0;
      iStack_5c = 0;
      local_68 = 0;
      local_4c = 0x1000000;
      local_98 = param_3;
      plStack_90 = param_1;
      local_88 = (long *)param_2;
      (**(code **)(*param_3 + 0x28))(param_3,&local_98,lVar4,lVar4,1,0);
      bVar2 = (int)local_68 == 1;
    }
    else {
      bVar2 = param_4 + lVar3 == 0;
    }
    if (!bVar2) {
      lVar4 = 0;
    }
  }
  else {
    if ((-1 < param_4) && (lVar3 = (long)param_1 - param_4, lVar4 <= lVar3)) {
      local_58 = 0;
      uStack_54 = 0;
      iStack_60 = 0;
      iStack_5c = 0;
      local_68 = 0;
      lStack_70 = 0;
      local_78 = 0;
      local_50 = 1;
      local_4c = 0x1000000;
      local_48 = 0;
      local_98 = plVar1;
      plStack_90 = (long *)lVar3;
      local_88 = param_3;
      (**(code **)(*plVar1 + 0x28))(plVar1,&local_98,lVar4,lVar4,1,0);
      if ((int)local_68 != 0) {
        return lVar3;
      }
    }
    local_48 = 0;
    local_50 = 0;
    local_4c = 0x1000000;
    local_58 = 0;
    uStack_54 = 0;
    lStack_70 = 0;
    local_78 = 0;
    iStack_60 = 0;
    iStack_5c = 0;
    local_68 = 0;
    local_98 = param_3;
    plStack_90 = param_1;
    local_88 = (long *)param_2;
    lStack_80 = param_4;
    (**(code **)(*plVar1 + 0x30))(plVar1,&local_98,lVar4,1,0);
    if (iStack_5c == 1) {
      if (((int)local_68 == 1) ||
         (((lVar4 = 0, local_58 == 0 && (local_68._4_4_ == 1)) && (iStack_60 == 1)))) {
        lVar4 = local_78;
      }
    }
    else {
      lVar4 = 0;
      if (iStack_5c == 0) {
        if ((iStack_60 != 1 || local_68._4_4_ != 1) || local_58 != 1) {
          lStack_70 = 0;
        }
        lVar4 = lStack_70;
      }
    }
  }
  return lVar4;
}



/* 0012b7bc FUN_0012b7bc */

void FUN_0012b7bc(long param_1,long param_2,long param_3,undefined4 param_4)

{
  if (*(long *)(param_1 + 8) == *(long *)(*(long *)(param_2 + 0x10) + 8)) {
    if (*(int *)(param_2 + 0x3c) == 0) {
      *(undefined4 *)(param_2 + 0x30) = param_4;
      *(undefined4 *)(param_2 + 0x3c) = 1;
      *(long *)(param_2 + 0x20) = param_3;
      *(undefined8 *)(param_2 + 0x28) = *(undefined8 *)(param_2 + 0x50);
      return;
    }
    if ((*(long *)(param_2 + 0x28) != *(long *)(param_2 + 0x50)) ||
       (*(long *)(param_2 + 0x20) != param_3)) {
      *(int *)(param_2 + 0x3c) = *(int *)(param_2 + 0x3c) + 1;
      *(undefined4 *)(param_2 + 0x30) = 2;
      *(undefined1 *)(param_2 + 0x4e) = 1;
      return;
    }
    if (*(int *)(param_2 + 0x30) == 2) {
      *(undefined4 *)(param_2 + 0x30) = param_4;
      return;
    }
  }
  return;
}



/* 0012b844 FUN_0012b844 */

void FUN_0012b844(long param_1,long param_2,long param_3,undefined4 param_4)

{
  if (*(long *)(param_1 + 8) != *(long *)(*(long *)(param_2 + 0x10) + 8)) {
                    /* WARNING: Could not recover jumptable at 0x0012b868. Too many branches */
                    /* WARNING: Treating indirect jump as call */
    (**(code **)(**(long **)(param_1 + 0x10) + 0x38))();
    return;
  }
  if (*(int *)(param_2 + 0x3c) == 0) {
    *(undefined4 *)(param_2 + 0x30) = param_4;
    *(undefined4 *)(param_2 + 0x3c) = 1;
    *(long *)(param_2 + 0x20) = param_3;
    *(undefined8 *)(param_2 + 0x28) = *(undefined8 *)(param_2 + 0x50);
    return;
  }
  if ((*(long *)(param_2 + 0x28) == *(long *)(param_2 + 0x50)) &&
     (*(long *)(param_2 + 0x20) == param_3)) {
    if (*(int *)(param_2 + 0x30) == 2) {
      *(undefined4 *)(param_2 + 0x30) = param_4;
      return;
    }
  }
  else {
    *(int *)(param_2 + 0x3c) = *(int *)(param_2 + 0x3c) + 1;
    *(undefined4 *)(param_2 + 0x30) = 2;
    *(undefined1 *)(param_2 + 0x4e) = 1;
  }
  return;
}



/* 0012b8d8 FUN_0012b8d8 */

void FUN_0012b8d8(long param_1,long param_2,long *param_3,undefined4 param_4)

{
  undefined4 uVar1;
  uint uVar2;
  bool bVar3;
  ulong uVar4;
  ulong uVar5;
  long lVar6;
  long *plVar7;
  
  if (*(long *)(param_1 + 8) == *(long *)(*(long *)(param_2 + 0x10) + 8)) {
    if (*(int *)(param_2 + 0x3c) == 0) {
      *(undefined4 *)(param_2 + 0x30) = param_4;
      *(undefined4 *)(param_2 + 0x3c) = 1;
      *(long **)(param_2 + 0x20) = param_3;
      *(undefined8 *)(param_2 + 0x28) = *(undefined8 *)(param_2 + 0x50);
    }
    else if ((*(long *)(param_2 + 0x28) == *(long *)(param_2 + 0x50)) &&
            (*(long **)(param_2 + 0x20) == param_3)) {
      if (*(int *)(param_2 + 0x30) == 2) {
        *(undefined4 *)(param_2 + 0x30) = param_4;
      }
    }
    else {
      *(int *)(param_2 + 0x3c) = *(int *)(param_2 + 0x3c) + 1;
      *(undefined4 *)(param_2 + 0x30) = 2;
      *(undefined1 *)(param_2 + 0x4e) = 1;
    }
  }
  else {
    uVar2 = *(uint *)(param_1 + 0x14);
    uVar4 = *(ulong *)(param_1 + 0x20);
    lVar6 = (long)uVar4 >> 8;
    plVar7 = param_3;
    if (*(char *)(param_2 + 0x4f) == '\0') {
      if ((uVar4 & 1) != 0) {
        lVar6 = 0;
        plVar7 = (long *)0x0;
        *(undefined8 *)(param_2 + 0x50) = *(undefined8 *)(*(long *)(param_1 + 0x18) + 8);
      }
    }
    else if ((uVar4 & 1) != 0) {
      lVar6 = *(long *)(*param_3 + lVar6);
    }
    uVar1 = 2;
    if ((uVar4 & 2) != 0) {
      uVar1 = param_4;
    }
    (**(code **)(**(long **)(param_1 + 0x18) + 0x38))
              (*(long **)(param_1 + 0x18),param_2,(long)plVar7 + lVar6,uVar1);
    if (1 < uVar2) {
      uVar4 = param_1 + 0x38;
      do {
        uVar5 = *(ulong *)(uVar4 - 8);
        lVar6 = (long)uVar5 >> 8;
        plVar7 = param_3;
        if (*(char *)(param_2 + 0x4f) == '\0') {
          if ((uVar5 & 1) != 0) {
            lVar6 = 0;
            plVar7 = (long *)0x0;
            *(undefined8 *)(param_2 + 0x50) = *(undefined8 *)(*(long *)(uVar4 - 0x10) + 8);
          }
        }
        else if ((uVar5 & 1) != 0) {
          lVar6 = *(long *)(*param_3 + lVar6);
        }
        uVar1 = 2;
        if ((uVar5 & 2) != 0) {
          uVar1 = param_4;
        }
        (**(code **)(**(long **)(uVar4 - 0x10) + 0x38))
                  (*(long **)(uVar4 - 0x10),param_2,(long)plVar7 + lVar6,uVar1);
      } while (((*(byte *)(param_2 + 0x4e) & 1) == 0) &&
              (bVar3 = uVar4 < param_1 + (ulong)uVar2 * 0x10 + 0x18, uVar4 = uVar4 + 0x10, bVar3));
    }
  }
  return;
}



/* 0012cc14 std::type_info::~type_info */

/* std::type_info::~type_info() */

void __thiscall std::type_info::~type_info(type_info *this)

{
  return;
}



/* 0012cc1c std::type_info::~type_info */

/* std::type_info::~type_info() */

void __thiscall std::type_info::~type_info(type_info *this)

{
  ~type_info(this);
  operator_delete(this);
  return;
}



/* 0012cc48 std::bad_cast::bad_cast */

/* std::bad_cast::bad_cast() */

void __thiscall std::bad_cast::bad_cast(bad_cast *this)

{
  *(undefined **)this = PTR_vtable_00153b88 + 0x10;
  return;
}



/* 0012cc60 std::bad_cast::~bad_cast */

/* std::bad_cast::~bad_cast() */

void __thiscall std::bad_cast::~bad_cast(bad_cast *this)

{
  bad_array_new_length::~bad_array_new_length((bad_array_new_length *)this);
  return;
}



/* 0012cc68 std::bad_cast::~bad_cast */

/* std::bad_cast::~bad_cast() */

void __thiscall std::bad_cast::~bad_cast(bad_cast *this)

{
  ~bad_cast(this);
  operator_delete(this);
  return;
}



/* 0012cc94 std::bad_cast::what */

/* std::bad_cast::what() const */

char * std::bad_cast::what(void)

{
  return "std::bad_cast";
}



/* 0012cca4 std::bad_typeid::bad_typeid */

/* std::bad_typeid::bad_typeid() */

void __thiscall std::bad_typeid::bad_typeid(bad_typeid *this)

{
  *(undefined **)this = PTR_vtable_00153b90 + 0x10;
  return;
}



/* 0012ccbc std::bad_typeid::~bad_typeid */

/* std::bad_typeid::~bad_typeid() */

void __thiscall std::bad_typeid::~bad_typeid(bad_typeid *this)

{
  bad_array_new_length::~bad_array_new_length((bad_array_new_length *)this);
  return;
}



/* 0012ccc4 std::bad_typeid::~bad_typeid */

/* std::bad_typeid::~bad_typeid() */

void __thiscall std::bad_typeid::~bad_typeid(bad_typeid *this)

{
  ~bad_typeid(this);
  operator_delete(this);
  return;
}



/* 0012ccf0 std::bad_typeid::what */

/* std::bad_typeid::what() const */

char * std::bad_typeid::what(void)

{
  return "std::bad_typeid";
}



/* 0012cd00 __cxa_demangle */

void * __cxa_demangle(byte *param_1,void *param_2,ulong *param_3,undefined4 *param_4)

{
  byte *pbVar1;
  long *plVar2;
  byte *pbVar3;
  bool bVar4;
  size_t sVar5;
  long *plVar6;
  long *plVar7;
  undefined4 uVar8;
  long lVar9;
  long lVar10;
  byte *pbVar11;
  ulong uVar12;
  void *pvVar13;
  void *local_13d8;
  ulong local_13d0;
  size_t local_13c8;
  undefined8 local_13c0;
  undefined4 local_13b8;
  byte *local_13b0;
  byte *local_13a8;
  undefined8 *local_13a0;
  undefined8 *puStack_1398;
  undefined8 **local_1390;
  undefined8 local_1388;
  undefined8 uStack_1380;
  undefined8 local_1378;
  undefined8 uStack_1370;
  undefined8 local_1368;
  undefined8 uStack_1360;
  undefined8 local_1358;
  undefined8 uStack_1350;
  undefined8 local_1348;
  undefined8 uStack_1340;
  undefined8 local_1338;
  undefined8 uStack_1330;
  undefined8 local_1328;
  undefined8 uStack_1320;
  undefined8 local_1318;
  undefined8 uStack_1310;
  undefined8 local_1308;
  undefined8 uStack_1300;
  undefined8 local_12f8;
  undefined8 uStack_12f0;
  undefined8 local_12e8;
  undefined8 uStack_12e0;
  undefined8 local_12d8;
  undefined8 uStack_12d0;
  undefined8 local_12c8;
  undefined8 uStack_12c0;
  undefined8 local_12b8;
  undefined8 uStack_12b0;
  undefined8 local_12a8;
  undefined8 uStack_12a0;
  undefined8 uStack_1298;
  undefined8 uStack_1290;
  undefined8 *local_1288;
  undefined8 *puStack_1280;
  undefined8 **local_1278;
  undefined8 local_1270;
  undefined8 uStack_1268;
  undefined8 uStack_1260;
  undefined8 uStack_1258;
  undefined8 local_1250;
  undefined8 uStack_1248;
  undefined8 uStack_1240;
  undefined8 uStack_1238;
  undefined8 local_1230;
  undefined8 uStack_1228;
  undefined8 uStack_1220;
  undefined8 uStack_1218;
  undefined8 local_1210;
  undefined8 uStack_1208;
  undefined8 uStack_1200;
  undefined8 uStack_11f8;
  undefined8 local_11f0;
  undefined8 uStack_11e8;
  undefined8 uStack_11e0;
  undefined8 uStack_11d8;
  undefined8 local_11d0;
  undefined8 uStack_11c8;
  undefined8 uStack_11c0;
  undefined8 uStack_11b8;
  undefined8 local_11b0;
  undefined8 uStack_11a8;
  undefined8 uStack_11a0;
  undefined8 uStack_1198;
  undefined8 local_1190;
  undefined8 uStack_1188;
  undefined8 uStack_1180;
  undefined8 uStack_1178;
  undefined8 *local_1170;
  undefined8 *local_1168;
  undefined8 **local_1160;
  undefined8 local_1158;
  undefined8 uStack_1150;
  undefined8 uStack_1148;
  undefined8 uStack_1140;
  undefined8 local_1138;
  undefined8 uStack_1130;
  undefined8 uStack_1128;
  undefined8 uStack_1120;
  undefined8 *local_1118;
  undefined8 *local_1110;
  undefined8 **local_1108;
  undefined8 local_1100;
  undefined8 uStack_10f8;
  undefined8 uStack_10f0;
  undefined8 uStack_10e8;
  undefined8 *local_10e0;
  undefined8 *local_10d8;
  undefined2 *local_10d0;
  undefined8 local_10c8;
  undefined8 uStack_10c0;
  undefined8 uStack_10b8;
  undefined8 uStack_10b0;
  undefined2 local_10a8;
  undefined1 local_10a6;
  undefined8 local_10a0;
  undefined8 local_1098;
  undefined4 local_1090;
  long local_1080;
  undefined8 uStack_1078;
  long *local_80;
  
  if ((param_1 == (byte *)0x0) || ((param_2 != (void *)0x0 && (param_3 == (ulong *)0x0)))) {
    if (param_4 == (undefined4 *)0x0) {
      return (void *)0x0;
    }
    *param_4 = 0xfffffffd;
    return (void *)0x0;
  }
  sVar5 = strlen((char *)param_1);
  local_13a8 = param_1 + sVar5;
  local_1390 = &local_1288;
  local_1278 = &local_1170;
  local_1160 = &local_1118;
  local_1108 = &local_10e0;
  local_10d0 = &local_10a8;
  local_10a8 = 1;
  uStack_12a0 = 0;
  local_12a8 = 0;
  uStack_1290 = 0;
  uStack_1298 = 0;
  uStack_1380 = 0;
  local_1388 = 0;
  uStack_1370 = 0;
  local_1378 = 0;
  uStack_1360 = 0;
  local_1368 = 0;
  uStack_1350 = 0;
  local_1358 = 0;
  uStack_1340 = 0;
  local_1348 = 0;
  uStack_1330 = 0;
  local_1338 = 0;
  uStack_1320 = 0;
  local_1328 = 0;
  uStack_1310 = 0;
  local_1318 = 0;
  uStack_1300 = 0;
  local_1308 = 0;
  uStack_12f0 = 0;
  local_12f8 = 0;
  uStack_12e0 = 0;
  local_12e8 = 0;
  uStack_12d0 = 0;
  local_12d8 = 0;
  uStack_12c0 = 0;
  local_12c8 = 0;
  uStack_12b0 = 0;
  local_12b8 = 0;
  uStack_1268 = 0;
  local_1270 = 0;
  uStack_1258 = 0;
  uStack_1260 = 0;
  uStack_1248 = 0;
  local_1250 = 0;
  uStack_1238 = 0;
  uStack_1240 = 0;
  uStack_1228 = 0;
  local_1230 = 0;
  uStack_1218 = 0;
  uStack_1220 = 0;
  uStack_1208 = 0;
  local_1210 = 0;
  uStack_11f8 = 0;
  uStack_1200 = 0;
  uStack_11e8 = 0;
  local_11f0 = 0;
  uStack_11d8 = 0;
  uStack_11e0 = 0;
  uStack_11c8 = 0;
  local_11d0 = 0;
  uStack_11b8 = 0;
  uStack_11c0 = 0;
  uStack_11a8 = 0;
  local_11b0 = 0;
  uStack_1198 = 0;
  uStack_11a0 = 0;
  uStack_1188 = 0;
  local_1190 = 0;
  uStack_1178 = 0;
  uStack_1180 = 0;
  uStack_1150 = 0;
  local_1158 = 0;
  uStack_1140 = 0;
  uStack_1148 = 0;
  uStack_1130 = 0;
  local_1138 = 0;
  uStack_1120 = 0;
  uStack_1128 = 0;
  uStack_10f8 = 0;
  local_1100 = 0;
  uStack_10e8 = 0;
  uStack_10f0 = 0;
  uStack_10c0 = 0;
  local_10c8 = 0;
  uStack_10b0 = 0;
  uStack_10b8 = 0;
  local_10a6 = 0;
  local_10a0 = 0xffffffffffffffff;
  local_1090 = 0;
  local_1098 = 0;
  uStack_1078 = 0;
  local_1080 = 0;
  local_13a0 = &local_1388;
  puStack_1398 = &local_1388;
  local_1288 = &local_1270;
  puStack_1280 = &local_1270;
  local_1170 = &local_1158;
  local_1168 = &local_1158;
  local_1118 = &local_1100;
  local_1110 = &local_1100;
  local_10e0 = &local_10c8;
  local_10d8 = &local_10c8;
  local_80 = &local_1080;
  if (sVar5 < 2) {
LAB_0012cee4:
                    /* try { // try from 0012cee4 to 0012d09b has its CatchHandler @ 0012d2b4 */
    local_13b0 = param_1;
    plVar6 = (long *)FUN_0012df4c(&local_13b0);
    if (local_13a8 == local_13b0) {
LAB_0012d1b0:
      if (plVar6 != (long *)0x0) goto LAB_0012d1b4;
    }
LAB_0012cef8:
    pvVar13 = (void *)0x0;
    uVar8 = 0xfffffffe;
  }
  else {
    if (*(short *)param_1 != 0x5a5f) {
      if (sVar5 == 2) goto LAB_0012cee4;
      if (*(short *)param_1 == 0x5f5f && param_1[2] == 0x5a) {
        lVar10 = 3;
        goto LAB_0012cfc8;
      }
      if (sVar5 < 4) goto LAB_0012cee4;
      if (*(int *)param_1 == 0x5a5f5f5f) {
        lVar10 = 4;
      }
      else {
        if ((sVar5 == 4) || (*(int *)param_1 != 0x5f5f5f5f || param_1[4] != 0x5a))
        goto LAB_0012cee4;
        lVar10 = 5;
      }
      local_13b0 = param_1 + lVar10;
      local_13d8 = (void *)FUN_0012d3f8(&local_13b0);
      plVar6 = (long *)0x0;
      if (local_13d8 != (void *)0x0) {
        if (((ulong)((long)local_13a8 - (long)local_13b0) < 0xd) ||
           (*(long *)local_13b0 != 0x695f6b636f6c625f ||
            *(long *)(local_13b0 + 5) != 0x656b6f766e695f6b)) goto LAB_0012cef8;
        pbVar1 = local_13b0 + 0xd;
        if (pbVar1 != local_13a8) {
          pbVar3 = pbVar1;
          if (*pbVar1 == 0x5f) {
            pbVar3 = local_13b0 + 0xe;
          }
          local_13b0 = pbVar3;
          pbVar3 = local_13b0;
          if (local_13a8 == local_13b0) {
            bVar4 = true;
            pbVar11 = local_13a8;
          }
          else if (*local_13b0 - 0x3a < 0xfffffff6) {
            bVar4 = true;
            pbVar11 = local_13b0;
          }
          else {
            do {
              pbVar11 = local_13b0;
              if (*local_13b0 - 0x3a < 0xfffffff6) goto LAB_0012d16c;
              local_13b0 = local_13b0 + 1;
            } while (local_13b0 != local_13a8);
            pbVar11 = local_13a8;
LAB_0012d16c:
            bVar4 = pbVar11 == pbVar3;
          }
          if ((*pbVar1 == 0x5f) && (bVar4)) goto LAB_0012cef8;
          pbVar1 = local_13b0;
          if (local_13a8 != pbVar11) {
            if (*pbVar11 != 0x2e) goto LAB_0012cef8;
            local_13b0 = local_13a8;
            pbVar1 = local_13b0;
          }
        }
        local_13b0 = pbVar1;
        plVar6 = (long *)FUN_0012de98(&local_13b0,"invocation function for block in ",&local_13d8);
      }
      goto LAB_0012d1b0;
    }
    lVar10 = 2;
LAB_0012cfc8:
    local_13b0 = param_1 + lVar10;
    plVar7 = (long *)FUN_0012d3f8(&local_13b0);
    plVar2 = local_80;
    pbVar1 = local_13b0;
    if (plVar7 == (long *)0x0) goto LAB_0012cef8;
    lVar10 = (long)local_13a8 - (long)local_13b0;
    plVar6 = plVar7;
    if (lVar10 != 0) {
      if (*local_13b0 != 0x2e) goto LAB_0012cef8;
      lVar9 = local_80[1];
      if (lVar9 - 0xfc0U < 0xfffffffffffff00f || lVar9 == -0x31) {
        plVar6 = malloc(0x1000);
        if (plVar6 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar9 = 0;
        *plVar6 = (long)plVar2;
        plVar6[1] = 0;
        local_80 = plVar6;
      }
      local_80[1] = lVar9 + 0x30;
      plVar6 = (long *)((long)local_80 + lVar9 + 0x10);
      *plVar6 = (long)&PTR_LAB_00153008;
      *(long **)((long)local_80 + lVar9 + 0x20) = plVar7;
      *(byte **)((long)local_80 + lVar9 + 0x28) = pbVar1;
      *(undefined1 *)((long)local_80 + lVar9 + 0x18) = 1;
      *(long *)((long)local_80 + lVar9 + 0x30) = lVar10;
      *(ushort *)((long)local_80 + lVar9 + 0x19) =
           *(ushort *)((long)local_80 + lVar9 + 0x19) & 0xf000 | 0x540;
      local_13b0 = local_13a8;
    }
LAB_0012d1b4:
    if (param_2 == (void *)0x0) {
      local_13c8 = 0;
    }
    else {
      local_13c8 = *param_3;
    }
    local_13d0 = 0;
    local_13b8 = 1;
    local_13c0 = 0xffffffffffffffff;
    local_13d8 = param_2;
    if (local_10e0 != local_10d8) {
                    /* try { // try from 0012d284 to 0012d2a3 has its CatchHandler @ 0012d2ac */
                    /* WARNING: Subroutine does not return */
      FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/cxa_demangle.cpp",400,&DAT_001128c8);
    }
                    /* try { // try from 0012d1f4 to 0012d223 has its CatchHandler @ 0012d2b0 */
    (**(code **)(*plVar6 + 0x20))(plVar6,&local_13d8);
    if ((*(ushort *)((long)plVar6 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar6 + 0x28))(plVar6,&local_13d8);
    }
    uVar12 = local_13d0 + 1;
    if (local_13c8 < uVar12) {
      local_13c8 = local_13c8 * 2;
      if (local_13c8 <= local_13d0 + 0x3e1) {
        local_13c8 = local_13d0 + 0x3e1;
      }
      local_13d8 = realloc(local_13d8,local_13c8);
      if (local_13d8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      uVar12 = local_13d0 + 1;
    }
    *(undefined1 *)((long)local_13d8 + local_13d0) = 0;
    if (param_3 != (ulong *)0x0) {
      *param_3 = uVar12;
    }
    uVar8 = 0;
    local_13d0 = uVar12;
    pvVar13 = local_13d8;
  }
  plVar6 = local_80;
  if (param_4 != (undefined4 *)0x0) {
    *param_4 = uVar8;
  }
  while (local_80 = plVar6, local_80 != (long *)0x0) {
    while( true ) {
      plVar6 = (long *)*local_80;
      if (local_80 == &local_1080) break;
      plVar6 = local_80;
      local_80 = (long *)*local_80;
      free(plVar6);
      if (local_80 == (long *)0x0) goto LAB_0012cf38;
    }
  }
LAB_0012cf38:
  local_1080 = 0;
  uStack_1078 = 0;
  local_80 = &local_1080;
  if (local_10e0 != &local_10c8) {
    free(local_10e0);
  }
  if (local_1118 != &local_1100) {
    free(local_1118);
  }
  if (local_1170 != &local_1158) {
    free(local_1170);
  }
  if (local_1288 != &local_1270) {
    free(local_1288);
  }
  if (local_13a0 != &local_1388) {
    free(local_13a0);
  }
  return pvVar13;
}



/* 0012d2c8 FUN_0012d2c8 */

void FUN_0012d2c8(long param_1)

{
  undefined8 *puVar1;
  undefined8 *__ptr;
  undefined8 *puVar2;
  
  puVar1 = (undefined8 *)(param_1 + 0x330);
  __ptr = *(undefined8 **)(param_1 + 0x1330);
  while (__ptr != (undefined8 *)0x0) {
    while( true ) {
      puVar2 = (undefined8 *)*__ptr;
      *(undefined8 **)(param_1 + 0x1330) = puVar2;
      if (__ptr != puVar1) break;
      __ptr = puVar2;
      if (puVar2 == (undefined8 *)0x0) goto LAB_0012d310;
    }
    free(__ptr);
    __ptr = *(undefined8 **)(param_1 + 0x1330);
  }
LAB_0012d310:
  *puVar1 = 0;
  *(undefined8 *)(param_1 + 0x338) = 0;
  *(undefined8 **)(param_1 + 0x1330) = puVar1;
  if (*(void **)(param_1 + 0x2d0) != (void *)(param_1 + 0x2e8)) {
    free(*(void **)(param_1 + 0x2d0));
  }
  if (*(void **)(param_1 + 0x298) != (void *)(param_1 + 0x2b0)) {
    free(*(void **)(param_1 + 0x298));
  }
  if (*(void **)(param_1 + 0x240) != (void *)(param_1 + 600)) {
    free(*(void **)(param_1 + 0x240));
  }
  if (*(void **)(param_1 + 0x128) != (void *)(param_1 + 0x140)) {
    free(*(void **)(param_1 + 0x128));
  }
  if (*(void **)(param_1 + 0x10) == (void *)(param_1 + 0x28)) {
    return;
  }
  free(*(void **)(param_1 + 0x10));
  return;
}



/* 0012d398 FUN_0012d398 */

undefined8 FUN_0012d398(long *param_1,void *param_2,size_t param_3)

{
  void *__s1;
  int iVar1;
  undefined8 uVar2;
  
  __s1 = (void *)*param_1;
  if (((ulong)(param_1[1] - (long)__s1) < param_3) ||
     (iVar1 = memcmp(__s1,param_2,param_3), iVar1 != 0)) {
    uVar2 = 0;
  }
  else {
    uVar2 = 1;
    *param_1 = (long)__s1 + param_3;
  }
  return uVar2;
}



/* 0012d3f8 FUN_0012d3f8 */

undefined8 * FUN_0012d3f8(long *param_1)

{
  char cVar1;
  undefined1 uVar2;
  uint uVar3;
  undefined1 auVar4 [16];
  undefined1 auVar5 [16];
  undefined1 auVar6 [16];
  undefined1 auVar7 [16];
  undefined1 auVar8 [16];
  undefined1 auVar9 [16];
  undefined1 auVar10 [16];
  bool bVar11;
  ulong uVar12;
  undefined8 *puVar13;
  undefined8 *puVar14;
  long *plVar15;
  long extraout_x1;
  long lVar16;
  long lVar17;
  char *pcVar18;
  byte *pbVar19;
  char *pcVar20;
  byte *pbVar21;
  ushort uVar22;
  byte bVar23;
  undefined8 *puVar24;
  undefined8 uVar25;
  long lVar26;
  long *plVar27;
  ulong uVar28;
  ulong uVar29;
  void *pvVar30;
  size_t sVar31;
  long *plVar32;
  undefined1 auVar33 [16];
  long local_150;
  long local_148;
  undefined1 local_140 [16];
  undefined8 local_130;
  undefined8 *local_128;
  undefined8 local_120;
  undefined1 local_118 [8];
  ulong local_110;
  char local_108;
  undefined1 auStack_100 [160];
  
  FUN_0012f2e4(auStack_100,param_1);
  auVar8._8_8_ = local_140._8_8_;
  auVar8._0_8_ = local_140._0_8_;
  auVar33._8_8_ = local_140._8_8_;
  auVar33._0_8_ = local_140._0_8_;
  pcVar18 = (char *)*param_1;
  pcVar20 = (char *)param_1[1];
  if (pcVar20 == pcVar18) {
LAB_0012d4c0:
    local_120 = (local_120 >> 0x10 & 0xffff) << 0x10;
    local_110 = param_1[0x5b] - param_1[0x5a] >> 3;
    local_118[0] = 0;
    local_108 = '\0';
                    /* try { // try from 0012d4e8 to 0012d4f3 has its CatchHandler @ 0012ddf8 */
    puVar13 = (undefined8 *)FUN_0012f48c(param_1,&local_120);
    auVar33._8_8_ = local_140._8_8_;
    auVar33._0_8_ = local_140._0_8_;
    auVar4._8_8_ = local_140._8_8_;
    auVar4._0_8_ = local_140._0_8_;
    local_128 = puVar13;
    if (puVar13 == (undefined8 *)0x0) goto LAB_0012dd44;
    lVar16 = param_1[0x5a];
    uVar12 = param_1[0x5b] - lVar16 >> 3;
    if (local_110 < uVar12) {
      puVar24 = (undefined8 *)param_1[0x53];
      if ((puVar24 != (undefined8 *)param_1[0x54]) &&
         (plVar27 = (long *)*puVar24, plVar27 != (long *)0x0)) {
        lVar26 = *(long *)(lVar16 + local_110 * 8);
        lVar17 = *plVar27;
        uVar28 = *(ulong *)(lVar26 + 0x10);
        if (uVar28 < (ulong)(plVar27[1] - lVar17 >> 3)) {
          uVar29 = local_110;
          do {
            uVar29 = uVar29 + 1;
            *(undefined8 *)(lVar26 + 0x18) = *(undefined8 *)(lVar17 + uVar28 * 8);
            if (uVar12 == uVar29) goto LAB_0012d64c;
            plVar27 = (long *)*puVar24;
            if (plVar27 == (long *)0x0) break;
            lVar26 = *(long *)(lVar16 + uVar29 * 8);
            lVar17 = *plVar27;
            uVar28 = *(ulong *)(lVar26 + 0x10);
          } while (uVar28 < (ulong)(plVar27[1] - lVar17 >> 3));
          if (uVar12 <= uVar29) goto LAB_0012d654;
        }
      }
    }
    else {
      if (uVar12 < local_110) {
                    /* try { // try from 0012dda0 to 0012ddbf has its CatchHandler @ 0012ddf8 */
                    /* WARNING: Subroutine does not return */
        FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0x87,
                     "shrinkToSize() can\'t expand!");
      }
LAB_0012d64c:
      param_1[0x5b] = lVar16 + local_110 * 8;
LAB_0012d654:
      pbVar19 = (byte *)*param_1;
      pbVar21 = (byte *)param_1[1];
      local_140 = auVar4;
      if ((pbVar21 == pbVar19) ||
         ((local_140 = auVar33, *pbVar19 - 0x2e < 0x32 &&
          ((1L << ((ulong)(*pbVar19 - 0x2e) & 0x3f) & 0x2000000800001U) != 0)))) goto LAB_0012dd44;
      local_130 = 0;
      if (((ulong)((long)pbVar21 - (long)pbVar19) < 0xd) ||
         (*(long *)pbVar19 != 0x6c62616e65396155 || *(long *)(pbVar19 + 5) != 0x4966695f656c6261)) {
LAB_0012d6cc:
        local_148 = 0;
        if (((local_120 & 1) == 0) && (local_120._1_1_ != '\0')) {
                    /* try { // try from 0012d6e0 to 0012d6e7 has its CatchHandler @ 0012dde8 */
          local_148 = FUN_0012df4c(param_1);
          auVar33 = local_140;
          if (local_148 == 0) goto LAB_0012dd40;
        }
        pcVar18 = (char *)*param_1;
        pcVar20 = (char *)param_1[1];
        local_140._0_8_ = 0;
        local_140._8_8_ = 0;
        auVar33 = ZEXT816(0);
        if ((pcVar18 == pcVar20) || (*pcVar18 != 'v')) {
          lVar16 = param_1[2];
          lVar17 = param_1[3];
          plVar27 = param_1 + 5;
          do {
                    /* try { // try from 0012d9f0 to 0012d9f7 has its CatchHandler @ 0012ddec */
            puVar13 = (undefined8 *)FUN_0012df4c(param_1);
            auVar33._8_8_ = local_140._8_8_;
            auVar33._0_8_ = local_140._0_8_;
            if (puVar13 == (undefined8 *)0x0) goto LAB_0012dd40;
            plVar32 = (long *)param_1[3];
            puVar24 = puVar13;
            if ((local_108 != '\0') && (lVar17 - lVar16 == (long)plVar32 - param_1[2])) {
              pvVar30 = (void *)param_1[0x266];
              lVar26 = *(long *)((long)pvVar30 + 8);
              puVar14 = pvVar30;
              if (lVar26 - 0xfd0U < 0xfffffffffffff00f || lVar26 == -0x21) {
                puVar14 = malloc(0x1000);
                if (puVar14 == (void *)0x0) goto LAB_0012ddc0;
                lVar26 = 0;
                *puVar14 = pvVar30;
                puVar14[1] = 0;
                param_1[0x266] = (long)puVar14;
              }
              *(long *)((long)puVar14 + 8) = lVar26 + 0x20;
              puVar24 = (undefined8 *)((long)puVar14 + lVar26 + 0x10);
              *puVar24 = &PTR_LAB_00152f28;
              *(undefined1 *)((long)puVar14 + lVar26 + 0x18) = 0x57;
              *(undefined8 **)((long)puVar14 + lVar26 + 0x20) = puVar13;
              *(ushort *)((long)puVar14 + lVar26 + 0x19) =
                   *(ushort *)((long)puVar14 + lVar26 + 0x19) & 0xf000 | 0x540;
              plVar32 = (long *)param_1[3];
            }
            if (plVar32 == (long *)param_1[4]) {
              plVar15 = (long *)param_1[2];
              sVar31 = (long)plVar32 - (long)plVar15;
              if (plVar15 == plVar27) {
                pvVar30 = malloc(sVar31 * 2);
                if (pvVar30 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                if (plVar32 != plVar27) {
                  memcpy(pvVar30,plVar27,sVar31);
                }
                param_1[2] = (long)pvVar30;
              }
              else {
                pvVar30 = realloc(plVar15,sVar31 * 2);
                param_1[2] = (long)pvVar30;
                if (pvVar30 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
              }
              plVar32 = (long *)((long)pvVar30 + sVar31);
              param_1[3] = (long)plVar32;
              param_1[4] = (long)((long)pvVar30 + ((long)sVar31 >> 2) * 8);
            }
            param_1[3] = (long)(plVar32 + 1);
            *plVar32 = (long)puVar24;
          } while (((byte *)param_1[1] != (byte *)*param_1) &&
                  ((uVar3 = *(byte *)*param_1 - 0x2e, 0x31 < uVar3 ||
                   ((1L << ((ulong)uVar3 & 0x3f) & 0x2000800800001U) == 0))));
                    /* try { // try from 0012db28 to 0012db33 has its CatchHandler @ 0012dde4 */
          auVar33 = FUN_00130060(param_1,lVar17 - lVar16 >> 3);
          pcVar18 = (char *)*param_1;
          pcVar20 = (char *)param_1[1];
        }
        else {
          pcVar18 = pcVar18 + 1;
          *param_1 = (long)pcVar18;
        }
        local_150 = 0;
        local_140 = auVar33;
        if ((pcVar18 != pcVar20) && (*pcVar18 == 'Q')) {
          uVar2 = *(undefined1 *)((long)param_1 + 0x30a);
          *param_1 = (long)(pcVar18 + 1);
          *(undefined1 *)((long)param_1 + 0x30a) = 1;
                    /* try { // try from 0012db68 to 0012db6f has its CatchHandler @ 0012ddd8 */
          local_150 = FUN_00132ffc(param_1);
          *(undefined1 *)((long)param_1 + 0x30a) = uVar2;
          auVar33 = local_140;
          if (local_150 == 0) goto LAB_0012dd40;
        }
        puVar13 = (undefined8 *)
                  FUN_001301bc(param_1,&local_148,&local_128,local_140,&local_130,&local_150,
                               (ulong)&local_120 | 4,local_118);
        goto LAB_0012dc78;
      }
      lVar16 = param_1[2];
      lVar17 = param_1[3];
      pbVar19 = pbVar19 + 0xd;
      plVar27 = param_1 + 5;
      *param_1 = (long)pbVar19;
      while( true ) {
        if ((pbVar19 != pbVar21) && (*pbVar19 == 0x45)) {
          *param_1 = (long)(pbVar19 + 1);
                    /* try { // try from 0012dd7c to 0012dd87 has its CatchHandler @ 0012ddd4 */
          local_140 = FUN_00130060(param_1,lVar17 - lVar16 >> 3);
          local_130 = FUN_0012ffc0(param_1,local_140);
          goto LAB_0012d6cc;
        }
                    /* try { // try from 0012dce0 to 0012dce7 has its CatchHandler @ 0012ddf0 */
        lVar26 = FUN_0012fbc0(param_1);
        auVar33._8_8_ = local_140._8_8_;
        auVar33._0_8_ = local_140._0_8_;
        if (lVar26 == 0) break;
        plVar32 = (long *)param_1[3];
        if (plVar32 == (long *)param_1[4]) {
          plVar15 = (long *)param_1[2];
          sVar31 = (long)plVar32 - (long)plVar15;
          if (plVar15 == plVar27) {
            pvVar30 = malloc(sVar31 * 2);
            if (pvVar30 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar32 != plVar27) {
              memcpy(pvVar30,plVar27,sVar31);
            }
            param_1[2] = (long)pvVar30;
          }
          else {
            pvVar30 = realloc(plVar15,sVar31 * 2);
            param_1[2] = (long)pvVar30;
            if (pvVar30 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar32 = (long *)((long)pvVar30 + sVar31);
          param_1[3] = (long)plVar32;
          param_1[4] = (long)((long)pvVar30 + ((long)sVar31 >> 2) * 8);
        }
        param_1[3] = (long)(plVar32 + 1);
        *plVar32 = lVar26;
        pbVar19 = (byte *)*param_1;
        pbVar21 = (byte *)param_1[1];
      }
    }
LAB_0012dd40:
    puVar13 = (undefined8 *)0x0;
    local_140 = auVar33;
  }
  else {
    if (*pcVar18 == 'G') {
      if (1 < (ulong)((long)pcVar20 - (long)pcVar18)) {
        cVar1 = pcVar18[1];
        if (cVar1 == 'I') {
          *param_1 = (long)(pcVar18 + 2);
          local_120 = 0;
          uVar28 = FUN_00130dc4(param_1,&local_120);
          uVar12 = local_120;
          auVar5._8_8_ = local_140._8_8_;
          auVar5._0_8_ = local_140._0_8_;
          puVar13 = (undefined8 *)0x0;
          if (((uVar28 & 1) != 0) || (local_140 = auVar5, local_120 == 0)) goto LAB_0012dd44;
          pvVar30 = (void *)param_1[0x266];
          lVar16 = *(long *)((long)pvVar30 + 8);
          puVar24 = pvVar30;
          if (lVar16 - 0xfc0U < 0xfffffffffffff00f || lVar16 == -0x31) {
            puVar24 = malloc(0x1000);
            if (puVar24 == (void *)0x0) {
LAB_0012ddc0:
                    /* WARNING: Subroutine does not return */
              std::terminate();
            }
            lVar16 = 0;
            *puVar24 = pvVar30;
            puVar24[1] = 0;
            param_1[0x266] = (long)puVar24;
          }
          *(long *)((long)puVar24 + 8) = lVar16 + 0x30;
          puVar13 = (undefined8 *)((long)puVar24 + lVar16 + 0x10);
          *puVar13 = &PTR_LAB_00150d78;
          uVar22 = *(ushort *)((long)puVar24 + lVar16 + 0x19);
          uVar25 = 0x17;
          *(ulong *)((long)puVar24 + lVar16 + 0x30) = uVar12;
          *(undefined1 *)((long)puVar24 + lVar16 + 0x18) = 0x15;
          pcVar18 = "initializer for module ";
LAB_0012d8e4:
          puVar13[2] = pcVar18;
          puVar13[3] = uVar25;
          *(ushort *)((long)puVar13 + 9) = uVar22 & 0xf000 | 0x540;
          goto LAB_0012dd44;
        }
        if (cVar1 == 'R') {
          *param_1 = (long)(pcVar18 + 2);
          local_120 = FUN_0012f48c(param_1,0);
          auVar10._8_8_ = local_140._8_8_;
          auVar10._0_8_ = local_140._0_8_;
          auVar9._8_8_ = local_140._8_8_;
          auVar9._0_8_ = local_140._0_8_;
          auVar33._8_8_ = local_140._8_8_;
          auVar33._0_8_ = local_140._0_8_;
          if (local_120 != 0) {
            pbVar19 = (byte *)*param_1;
            pbVar21 = (byte *)param_1[1];
            if (pbVar21 == pbVar19) {
LAB_0012d844:
              puVar13 = (undefined8 *)FUN_00130d14(param_1,&local_120);
              goto LAB_0012dc78;
            }
            bVar23 = *pbVar19;
            if ((bVar23 < 0x30) || ((0x39 < bVar23 && (0x19 < bVar23 - 0x41)))) {
              bVar11 = true;
              if (pbVar19 != pbVar21) {
LAB_0012d7f0:
                if (bVar23 == 0x5f) {
                  *param_1 = (long)(pbVar19 + 1);
                  goto LAB_0012d844;
                }
              }
LAB_0012d840:
              auVar33 = auVar9;
              if (bVar11) goto LAB_0012d844;
            }
            else {
              do {
                bVar23 = *pbVar19;
                if ((bVar23 < 0x30) || ((0x39 < bVar23 && (0x19 < bVar23 - 0x41)))) {
                  bVar11 = false;
                  if (pbVar19 == pbVar21) goto LAB_0012d840;
                  goto LAB_0012d7f0;
                }
                pbVar19 = pbVar19 + 1;
                *param_1 = (long)pbVar19;
                auVar33 = auVar10;
              } while (pbVar19 != pbVar21);
            }
          }
        }
        else {
          auVar33 = auVar8;
          if (cVar1 == 'V') {
            *param_1 = (long)(pcVar18 + 2);
                    /* try { // try from 0012d5c0 to 0012d5cb has its CatchHandler @ 0012ddf4 */
            lVar16 = FUN_0012f48c(param_1,0);
            auVar33._8_8_ = local_140._8_8_;
            auVar33._0_8_ = local_140._0_8_;
            if (lVar16 != 0) {
              pvVar30 = (void *)param_1[0x266];
              lVar17 = *(long *)((long)pvVar30 + 8);
              puVar24 = pvVar30;
              if (lVar17 - 0xfc0U < 0xfffffffffffff00f || lVar17 == -0x31) {
                puVar24 = malloc(0x1000);
                if (puVar24 == (void *)0x0) goto LAB_0012ddc0;
                lVar17 = 0;
                *puVar24 = pvVar30;
                puVar24[1] = 0;
                param_1[0x266] = (long)puVar24;
              }
              *(long *)((long)puVar24 + 8) = lVar17 + 0x30;
              puVar13 = (undefined8 *)((long)puVar24 + lVar17 + 0x10);
              *puVar13 = &PTR_LAB_00150d78;
              uVar22 = *(ushort *)((long)puVar24 + lVar17 + 0x19);
              uVar25 = 0x13;
              *(long *)((long)puVar24 + lVar17 + 0x30) = lVar16;
              *(undefined1 *)((long)puVar24 + lVar17 + 0x18) = 0x15;
              pcVar18 = "guard variable for ";
              goto LAB_0012d8e4;
            }
          }
        }
      }
      goto LAB_0012dd40;
    }
    if (*pcVar18 != 'T') goto LAB_0012d4c0;
    if ((ulong)((long)pcVar20 - (long)pcVar18) < 2) {
LAB_0012d968:
      pcVar18 = pcVar18 + 1;
      *param_1 = (long)pcVar18;
      if (pcVar20 == pcVar18) {
        bVar11 = false;
      }
      else {
        bVar11 = *pcVar18 == 'v';
      }
      uVar12 = FUN_00130800(param_1);
      auVar33._8_8_ = local_140._8_8_;
      auVar33._0_8_ = local_140._0_8_;
      if ((uVar12 & 1) == 0) {
        local_120 = FUN_0012d3f8(param_1);
        auVar33._8_8_ = local_140._8_8_;
        auVar33._0_8_ = local_140._0_8_;
        if (local_120 != 0) {
          if (bVar11) {
            puVar13 = (undefined8 *)FUN_00130bb8();
          }
          else {
            puVar13 = (undefined8 *)FUN_00130c68(param_1,&local_120);
          }
          goto LAB_0012dc78;
        }
      }
      goto LAB_0012dd40;
    }
    bVar23 = pcVar18[1];
    if (bVar23 < 0x53) {
      if (bVar23 < 0x48) {
        if (bVar23 == 0x41) {
          *param_1 = (long)(pcVar18 + 2);
                    /* try { // try from 0012dbac to 0012dc5b has its CatchHandler @ 0012ddf4 */
          local_120 = FUN_0012fbc0(param_1);
          auVar33._8_8_ = local_140._8_8_;
          auVar33._0_8_ = local_140._0_8_;
          if (local_120 != 0) {
            puVar13 = (undefined8 *)FUN_00130490(param_1,&local_120);
            goto LAB_0012dc78;
          }
        }
        else {
          if (bVar23 != 0x43) goto LAB_0012d968;
          *param_1 = (long)(pcVar18 + 2);
                    /* try { // try from 0012d738 to 0012d99f has its CatchHandler @ 0012ddf4 */
          local_120 = FUN_0012df4c(param_1);
          auVar33._8_8_ = local_140._8_8_;
          auVar33._0_8_ = local_140._0_8_;
          if (local_120 != 0) {
            FUN_0012de0c(param_1,1);
            auVar7._8_8_ = local_140._8_8_;
            auVar7._0_8_ = local_140._0_8_;
            auVar6._8_8_ = local_140._8_8_;
            auVar6._0_8_ = local_140._0_8_;
            auVar33._8_8_ = local_140._8_8_;
            auVar33._0_8_ = local_140._0_8_;
            if (((extraout_x1 != 0) &&
                (pcVar18 = (char *)*param_1, auVar33 = auVar6, pcVar18 != (char *)param_1[1])) &&
               (auVar33 = auVar7, *pcVar18 == '_')) {
              *param_1 = (long)(pcVar18 + 1);
              local_140._0_8_ = FUN_0012df4c(param_1);
              auVar33._8_8_ = local_140._8_8_;
              auVar33._0_8_ = local_140._0_8_;
              if (local_140._0_8_ != 0) {
                puVar13 = (undefined8 *)FUN_00130a60(param_1,local_140,&local_120);
                goto LAB_0012dc78;
              }
            }
          }
        }
        goto LAB_0012dd40;
      }
      if (bVar23 == 0x48) {
        *param_1 = (long)(pcVar18 + 2);
        local_120 = FUN_0012f48c(param_1,0);
        auVar33._8_8_ = local_140._8_8_;
        auVar33._0_8_ = local_140._0_8_;
        if (local_120 == 0) goto LAB_0012dd40;
        puVar13 = (undefined8 *)FUN_00130b08(param_1,&local_120);
      }
      else {
        if (bVar23 != 0x49) goto LAB_0012d968;
        *param_1 = (long)(pcVar18 + 2);
        local_120 = FUN_0012df4c(param_1);
        auVar33._8_8_ = local_140._8_8_;
        auVar33._0_8_ = local_140._0_8_;
        if (local_120 == 0) goto LAB_0012dd40;
        puVar13 = (undefined8 *)FUN_001306a0(param_1,&local_120);
      }
    }
    else {
      if (0x55 < bVar23) {
        if (bVar23 == 0x56) {
          *param_1 = (long)(pcVar18 + 2);
          local_120 = FUN_0012df4c(param_1);
          auVar33._8_8_ = local_140._8_8_;
          auVar33._0_8_ = local_140._0_8_;
          if (local_120 != 0) {
            puVar13 = (undefined8 *)FUN_00130540(param_1,&local_120);
            goto LAB_0012dc78;
          }
        }
        else if (bVar23 == 0x57) {
          *param_1 = (long)(pcVar18 + 2);
          local_120 = FUN_0012f48c(param_1,0);
          auVar33._8_8_ = local_140._8_8_;
          auVar33._0_8_ = local_140._0_8_;
          if (local_120 != 0) {
            puVar13 = (undefined8 *)
                      FUN_0012de98(param_1,"thread-local wrapper routine for ",&local_120);
            goto LAB_0012dc78;
          }
        }
        else {
          if (bVar23 != 99) goto LAB_0012d968;
          *param_1 = (long)(pcVar18 + 2);
          uVar12 = FUN_00130800(param_1);
          auVar33._8_8_ = local_140._8_8_;
          auVar33._0_8_ = local_140._0_8_;
          if ((uVar12 & 1) == 0) {
            uVar12 = FUN_00130800(param_1);
            auVar33._8_8_ = local_140._8_8_;
            auVar33._0_8_ = local_140._0_8_;
            if ((uVar12 & 1) == 0) {
                    /* try { // try from 0012d4a0 to 0012d4a7 has its CatchHandler @ 0012ddf4 */
              local_120 = FUN_0012d3f8(param_1);
              auVar33._8_8_ = local_140._8_8_;
              auVar33._0_8_ = local_140._0_8_;
              if (local_120 != 0) {
                puVar13 = (undefined8 *)FUN_001309b0(param_1,&local_120);
                goto LAB_0012dc78;
              }
            }
          }
        }
        goto LAB_0012dd40;
      }
      if (bVar23 == 0x53) {
        *param_1 = (long)(pcVar18 + 2);
        local_120 = FUN_0012df4c(param_1);
        auVar33._8_8_ = local_140._8_8_;
        auVar33._0_8_ = local_140._0_8_;
        if (local_120 == 0) goto LAB_0012dd40;
        puVar13 = (undefined8 *)FUN_00130750(param_1,&local_120);
      }
      else {
        if (bVar23 != 0x54) goto LAB_0012d968;
        *param_1 = (long)(pcVar18 + 2);
        local_120 = FUN_0012df4c(param_1);
        auVar33._8_8_ = local_140._8_8_;
        auVar33._0_8_ = local_140._0_8_;
        if (local_120 == 0) goto LAB_0012dd40;
        puVar13 = (undefined8 *)FUN_001305f0(param_1,&local_120);
      }
    }
LAB_0012dc78:
  }
LAB_0012dd44:
  FUN_001302b0(auStack_100);
  return puVar13;
}



/* 0012de0c FUN_0012de0c */

undefined1  [16] FUN_0012de0c(long *param_1,ulong param_2)

{
  byte *pbVar1;
  byte *pbVar2;
  undefined1 auVar3 [16];
  
  auVar3._0_8_ = (byte *)*param_1;
  pbVar1 = (byte *)param_1[1];
  pbVar2 = auVar3._0_8_;
  if ((((param_2 & 1) != 0) && (auVar3._0_8_ != pbVar1)) && (*auVar3._0_8_ == 0x6e)) {
    pbVar2 = auVar3._0_8_ + 1;
    *param_1 = (long)pbVar2;
  }
  if ((pbVar1 == pbVar2) || (*pbVar2 - 0x3a < 0xfffffff6)) {
    return ZEXT816(0);
  }
  do {
    if (*pbVar2 - 0x3a < 0xfffffff6) goto LAB_0012de90;
    pbVar2 = pbVar2 + 1;
    *param_1 = (long)pbVar2;
  } while (pbVar2 != pbVar1);
  pbVar2 = pbVar1;
LAB_0012de90:
  auVar3._8_8_ = (long)pbVar2 - (long)auVar3._0_8_;
  return auVar3;
}



/* 0012de98 FUN_0012de98 */

undefined8 * FUN_0012de98(long param_1,char *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 *puVar5;
  void *pvVar6;
  
  pvVar6 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar6 + 8);
  puVar1 = pvVar6;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar6;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x30;
  sVar2 = strlen(param_2);
  uVar4 = *param_3;
  puVar5 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar5 = &PTR_LAB_00150d78;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 0x15;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar3 + 0x30) = uVar4;
  return puVar5;
}



/* 0012df4c FUN_0012df4c */

undefined8 * FUN_0012df4c(long *param_1)

{
  char cVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  void *pvVar4;
  ulong uVar5;
  byte *pbVar6;
  undefined *puVar7;
  char *pcVar8;
  ushort uVar9;
  long lVar10;
  undefined8 uVar11;
  char *pcVar12;
  byte *pbVar13;
  uint uVar14;
  ulong uVar15;
  ulong uVar16;
  long lVar17;
  size_t __n;
  long *__src;
  long *plVar18;
  undefined8 *local_58;
  undefined1 local_50 [16];
  ulong local_28;
  
  pcVar12 = (char *)*param_1;
  pbVar6 = (byte *)param_1[1];
  local_58 = (undefined8 *)0x0;
  uVar5 = (long)pbVar6 - (long)pcVar12;
  if (uVar5 == 0) goto code_r0x0012e980;
  cVar1 = *pcVar12;
  switch(cVar1) {
  case 'A':
    pbVar13 = (byte *)(pcVar12 + 1);
    local_28 = 0;
    *param_1 = (long)pbVar13;
    if (pbVar6 == pbVar13) {
LAB_0012eef8:
      uVar5 = FUN_00132ffc(param_1);
      puVar3 = (undefined8 *)0x0;
      if (uVar5 == 0) goto joined_r0x0012f020;
      pcVar12 = (char *)*param_1;
      if ((pcVar12 == (char *)param_1[1]) || (*pcVar12 != '_')) {
        return (undefined8 *)0x0;
      }
      pcVar12 = pcVar12 + 1;
      local_28 = uVar5;
    }
    else if (*pbVar13 - 0x3a < 0xfffffff6) {
      if (*pbVar13 != 0x5f) goto LAB_0012eef8;
      pcVar12 = pcVar12 + 2;
    }
    else {
      local_50 = FUN_0012de0c(param_1,0);
      local_28 = FUN_00132b50(param_1,local_50);
      pcVar12 = (char *)*param_1;
      if (pcVar12 == (char *)param_1[1]) {
        return (undefined8 *)0x0;
      }
      if (*pcVar12 != '_') {
        return (undefined8 *)0x0;
      }
      pcVar12 = pcVar12 + 1;
    }
    *param_1 = (long)pcVar12;
    pbVar6 = (byte *)FUN_0012df4c(param_1);
    puVar3 = (undefined8 *)0x0;
    local_50._0_8_ = pbVar6;
    if (pbVar6 != (byte *)0x0) {
      puVar3 = (undefined8 *)FUN_00143e7c(param_1,local_50,&local_28);
    }
    goto joined_r0x0012f020;
  default:
    goto code_r0x0012e980;
  case 'C':
    *param_1 = (long)(pcVar12 + 1);
    local_50._0_8_ = FUN_0012df4c(param_1);
    if ((byte *)local_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    puVar3 = (undefined8 *)FUN_0014265c(param_1,local_50);
    goto LAB_0012e98c;
  case 'D':
    if (uVar5 < 2) {
      return (undefined8 *)0x0;
    }
    cVar1 = pcVar12[1];
    puVar2 = (undefined8 *)0x0;
    switch(cVar1) {
    case 'B':
    case 'U':
      pbVar13 = (byte *)(pcVar12 + 2);
      *param_1 = (long)pbVar13;
      local_28 = CONCAT71(local_28._1_7_,cVar1 == 'B');
      if ((pbVar6 == pbVar13) || (*pbVar13 - 0x3a < 0xfffffff6)) {
        local_50._0_8_ = FUN_00132ffc(param_1);
        if (local_50._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
      }
      else {
        local_50 = FUN_0012de0c(param_1,0);
        lVar10 = FUN_00132b50(param_1,local_50);
        local_50._0_8_ = lVar10;
      }
      pcVar12 = (char *)*param_1;
      if (pcVar12 == (char *)param_1[1]) {
        return (undefined8 *)0x0;
      }
      if (*pcVar12 == '_') {
        *param_1 = (long)(pcVar12 + 1);
        puVar3 = (undefined8 *)FUN_00141f90(param_1,local_50,&local_28);
        return puVar3;
      }
      return (undefined8 *)0x0;
    default:
      goto code_r0x0012ee60;
    case 'F':
      *param_1 = (long)(pcVar12 + 2);
      local_50 = FUN_0012de0c(param_1,0);
      uVar11 = FUN_00132b50(param_1,local_50);
      pcVar12 = (char *)*param_1;
      if ((pcVar12 == (char *)param_1[1]) || (*pcVar12 != '_')) {
        return (undefined8 *)0x0;
      }
      *param_1 = (long)(pcVar12 + 1);
      local_50._0_8_ = uVar11;
      puVar3 = (undefined8 *)FUN_00141ef0(param_1,local_50);
      return puVar3;
    case 'K':
    case 'k':
      local_50._0_8_ = " auto";
      if (cVar1 != 'k') {
        local_50._0_8_ = " decltype(auto)";
      }
      local_50._8_8_ = 5;
      if (cVar1 != 'k') {
        local_50._8_8_ = 0xf;
      }
      *param_1 = (long)(pcVar12 + 2);
      local_28 = FUN_0012f48c(param_1,0);
      if (local_28 == 0) {
        return (undefined8 *)0x0;
      }
      puVar3 = (undefined8 *)FUN_0014203c(param_1,&local_28,local_50);
      return puVar3;
    case 'O':
    case 'o':
    case 'w':
    case 'x':
      goto code_r0x0012ea54;
    case 'T':
    case 't':
      puVar3 = (undefined8 *)FUN_00132180(param_1);
      break;
    case 'a':
      puVar7 = &DAT_0011221e;
      goto LAB_0012f1e0;
    case 'c':
      pcVar8 = "decltype(auto)";
      goto LAB_0012f258;
    case 'd':
      pcVar8 = "decimal64";
      goto LAB_0012f1ac;
    case 'e':
      *param_1 = (long)(pcVar12 + 2);
      puVar3 = (undefined8 *)FUN_00141d98(param_1,"decimal128");
      return puVar3;
    case 'f':
      pcVar8 = "decimal32";
LAB_0012f1ac:
      *param_1 = (long)(pcVar12 + 2);
      puVar3 = (undefined8 *)FUN_00141c40(param_1,pcVar8);
      return puVar3;
    case 'h':
      puVar7 = &DAT_001141ff;
LAB_0012f1e0:
      *param_1 = (long)(pcVar12 + 2);
      puVar3 = (undefined8 *)FUN_00132cc8(param_1,puVar7);
      return puVar3;
    case 'i':
      pcVar8 = "char32_t";
      goto LAB_0012f214;
    case 'n':
      pcVar8 = "std::nullptr_t";
LAB_0012f258:
      *param_1 = (long)(pcVar12 + 2);
      puVar3 = (undefined8 *)FUN_00140370(param_1,pcVar8);
      return puVar3;
    case 'p':
      *param_1 = (long)(pcVar12 + 2);
      local_50._0_8_ = FUN_0012df4c(param_1);
      if ((byte *)local_50._0_8_ == (byte *)0x0) {
        return (undefined8 *)0x0;
      }
      puVar3 = (undefined8 *)FUN_00136464(param_1,local_50);
      goto LAB_0012e98c;
    case 's':
      pcVar8 = "char16_t";
LAB_0012f214:
      *param_1 = (long)(pcVar12 + 2);
      puVar3 = (undefined8 *)FUN_00141cec(param_1,pcVar8);
      return puVar3;
    case 'u':
      *param_1 = (long)(pcVar12 + 2);
      puVar3 = (undefined8 *)FUN_001396f4(param_1,"char8_t");
      return puVar3;
    case 'v':
      puVar3 = (undefined8 *)FUN_001420e8(param_1);
    }
    goto joined_r0x0012f020;
  case 'F':
    goto code_r0x0012ea54;
  case 'G':
    *param_1 = (long)(pcVar12 + 1);
    local_50._0_8_ = FUN_0012df4c(param_1);
    if ((byte *)local_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    puVar3 = (undefined8 *)FUN_0014270c(param_1,local_50);
    goto LAB_0012e98c;
  case 'K':
  case 'V':
  case 'r':
    uVar15 = (ulong)(cVar1 == 'r');
    if (uVar15 < uVar5) {
      uVar14 = 1;
      if (cVar1 == 'r') {
        uVar14 = 2;
      }
      if (pcVar12[uVar15] != 'V') {
        uVar14 = (uint)(cVar1 == 'r');
      }
      uVar15 = (ulong)uVar14;
    }
    if (uVar15 < uVar5) {
      uVar14 = (uint)uVar15;
      if (pcVar12[uVar15] == 'K') {
        uVar14 = uVar14 + 1;
      }
      uVar15 = (ulong)uVar14;
    }
    if ((uVar5 <= uVar15) ||
       ((pcVar12[uVar15] != 'F' &&
        ((((pcVar12[uVar15] != 'D' || (uVar5 <= uVar15 + 1)) ||
          (0x29 < (byte)pcVar12[uVar15 + 1] - 0x4f)) ||
         ((1L << ((ulong)((byte)pcVar12[uVar15 + 1] - 0x4f) & 0x3f) & 0x30100000001U) == 0))))))
    goto code_r0x0012e04c;
    goto code_r0x0012ea54;
  case 'M':
    *param_1 = (long)(pcVar12 + 1);
    local_50._0_8_ = FUN_0012df4c(param_1);
    puVar3 = (undefined8 *)0x0;
    if ((byte *)local_50._0_8_ != (byte *)0x0) {
      local_28 = FUN_0012df4c(param_1);
      puVar3 = (undefined8 *)0x0;
      if (local_28 != 0) {
        puVar3 = (undefined8 *)FUN_001440f8(param_1,local_50,&local_28);
      }
    }
    goto joined_r0x0012f020;
  case 'O':
    *param_1 = (long)(pcVar12 + 1);
    local_50._0_8_ = FUN_0012df4c(param_1);
    if ((byte *)local_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    local_28 = CONCAT44(local_28._4_4_,1);
    goto LAB_0012ec9c;
  case 'P':
    *param_1 = (long)(pcVar12 + 1);
    local_50._0_8_ = FUN_0012df4c(param_1);
    if ((byte *)local_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    puVar3 = (undefined8 *)FUN_001424f4(param_1,local_50);
    goto LAB_0012e98c;
  case 'R':
    *param_1 = (long)(pcVar12 + 1);
    local_50._0_8_ = FUN_0012df4c(param_1);
    if ((byte *)local_50._0_8_ == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    local_28 = local_28 & 0xffffffff00000000;
LAB_0012ec9c:
    puVar3 = (undefined8 *)FUN_001425a0(param_1,local_50,&local_28);
    goto LAB_0012e98c;
  case 'S':
    if ((uVar5 < 2) || (pcVar12[1] != 't')) {
      local_28 = (ulong)local_28._1_7_ << 8;
      puVar3 = (undefined8 *)FUN_001316d4(param_1,0,&local_28);
      if (puVar3 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      local_58 = puVar3;
      if (((char *)param_1[1] == (char *)*param_1) || (*(char *)*param_1 != 'I')) {
        if ((local_28 & 0xff) != 0) {
          return puVar3;
        }
        goto LAB_0012e98c;
      }
      if (((char)local_28 != '\0') && ((char)param_1[0x61] == '\0')) {
        return puVar3;
      }
      if ((char)local_28 == '\0') {
        FUN_0012fee8(param_1 + 0x25,&local_58);
      }
      local_50._0_8_ = FUN_00131844(param_1,0);
      if ((byte *)local_50._0_8_ == (byte *)0x0) {
        return (undefined8 *)0x0;
      }
LAB_0012eee4:
      puVar3 = (undefined8 *)FUN_00131d14(param_1,&local_58,local_50);
      goto LAB_0012e98c;
    }
    goto code_r0x0012e980;
  case 'T':
    if (((uVar5 < 2) || (0x10 < (byte)pcVar12[1] - 0x65)) ||
       ((1 << (ulong)((byte)pcVar12[1] - 0x65 & 0x1f) & 0x14001U) == 0)) {
      puVar3 = (undefined8 *)FUN_00131dbc(param_1);
      if (puVar3 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      local_58 = puVar3;
      if ((((char)param_1[0x61] == '\0') || ((char *)param_1[1] == (char *)*param_1)) ||
         (*(char *)*param_1 != 'I')) goto LAB_0012e98c;
      local_50._0_8_ = FUN_00131844(param_1,0);
      if ((byte *)local_50._0_8_ == (byte *)0x0) {
        return (undefined8 *)0x0;
      }
      goto LAB_0012eee4;
    }
code_r0x0012e980:
    puVar3 = (undefined8 *)FUN_001423a4(param_1);
    goto joined_r0x0012f020;
  case 'U':
code_r0x0012e04c:
    puVar3 = (undefined8 *)FUN_00141868(param_1);
joined_r0x0012f020:
    if (puVar3 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
LAB_0012e98c:
    plVar18 = (long *)param_1[0x26];
    if (plVar18 == (long *)param_1[0x27]) {
      __src = (long *)param_1[0x25];
      __n = (long)plVar18 - (long)__src;
      if (__src == param_1 + 0x28) {
        pvVar4 = malloc(__n * 2);
        if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        if (plVar18 != __src) {
          memmove(pvVar4,__src,__n);
        }
        param_1[0x25] = (long)pvVar4;
      }
      else {
        pvVar4 = realloc(__src,__n * 2);
        param_1[0x25] = (long)pvVar4;
        if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      plVar18 = (long *)((long)pvVar4 + __n);
      param_1[0x27] = (long)((long)pvVar4 + ((long)__n >> 2) * 8);
    }
    param_1[0x26] = (long)(plVar18 + 1);
    *plVar18 = (long)puVar3;
    return puVar3;
  case 'a':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) {
LAB_0012f2dc:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "signed char";
    goto LAB_0012edc8;
  case 'b':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "bool";
    goto LAB_0012ee48;
  case 'c':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "char";
    goto LAB_0012ee48;
  case 'd':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "double";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 6;
    break;
  case 'e':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "long double";
LAB_0012edc8:
    *(ushort *)((long)puVar2 + 9) = uVar9 & 0xf000 | 0x540;
    uVar11 = 0xb;
    break;
  case 'f':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "float";
    goto LAB_0012e83c;
  case 'g':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "__float128";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 10;
    break;
  case 'h':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "unsigned char";
    goto LAB_0012ead0;
  case 'i':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "int";
    goto LAB_0012e720;
  case 'j':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "unsigned int";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 0xc;
    break;
  case 'l':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "long";
    goto LAB_0012ee48;
  case 'm':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "unsigned long";
LAB_0012ead0:
    *(ushort *)((long)puVar2 + 9) = uVar9 & 0xf000 | 0x540;
    uVar11 = 0xd;
    break;
  case 'n':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    *(char **)((long)puVar3 + lVar10 + 0x20) = "__int128";
    *(undefined8 *)((long)puVar3 + lVar10 + 0x28) = 8;
    return puVar2;
  case 'o':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "unsigned __int128";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 0x11;
    break;
  case 's':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "short";
LAB_0012e83c:
    *(ushort *)((long)puVar2 + 9) = uVar9 & 0xf000 | 0x540;
    uVar11 = 5;
    break;
  case 't':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "unsigned short";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 0xe;
    break;
  case 'u':
    pbVar13 = (byte *)(pcVar12 + 1);
    *param_1 = (long)pbVar13;
    if (pbVar6 == pbVar13) {
      return (undefined8 *)0x0;
    }
    if (*pbVar13 - 0x3a < 0xfffffff6) {
      return (undefined8 *)0x0;
    }
    local_50._8_8_ = 0;
    lVar10 = 0;
    do {
      lVar17 = lVar10;
      uVar16 = local_50._8_8_;
      local_50._0_8_ = pcVar12 + lVar17 + 2;
      *param_1 = local_50._0_8_;
      uVar15 = (ulong)(byte)pcVar12[lVar17 + 1];
      local_50._8_8_ = (uVar15 + uVar16 * 10) - 0x30;
      if ((byte *)local_50._0_8_ == pbVar6) break;
      lVar10 = lVar17 + 1;
    } while (*(byte *)local_50._0_8_ - 0x30 < 10);
    if ((uVar5 - lVar17) - 2 < (ulong)local_50._8_8_) {
      return (undefined8 *)0x0;
    }
    pbVar13 = (byte *)(pcVar12 + uVar15 + uVar16 * 10 + lVar17 + -0x2e);
    *param_1 = (long)pbVar13;
    if (local_50._8_8_ == 0) {
      return (undefined8 *)0x0;
    }
    if ((pbVar13 == pbVar6) || (*pbVar13 != 0x49)) {
      puVar3 = (undefined8 *)FUN_0013145c(param_1,local_50);
    }
    else {
      *param_1 = (long)(pcVar12 + uVar15 + uVar16 * 10 + lVar17 + -0x2d);
      local_28 = FUN_0012df4c(param_1);
      if (local_28 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar12 = (char *)*param_1;
      if (pcVar12 == (char *)param_1[1]) {
        return (undefined8 *)0x0;
      }
      if (*pcVar12 != 'E') {
        return (undefined8 *)0x0;
      }
      *param_1 = (long)(pcVar12 + 1);
      puVar3 = (undefined8 *)FUN_00141e44(param_1,local_50,&local_28);
    }
    goto LAB_0012e98c;
  case 'v':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "void";
LAB_0012ee48:
    *(ushort *)((long)puVar2 + 9) = uVar9 & 0xf000 | 0x540;
    uVar11 = 4;
    break;
  case 'w':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "wchar_t";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 7;
    break;
  case 'x':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "long long";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 9;
    break;
  case 'y':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "unsigned long long";
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    uVar11 = 0x12;
    break;
  case 'z':
    pvVar4 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar12 + 1);
    lVar10 = *(long *)((long)pvVar4 + 8);
    puVar3 = pvVar4;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_0012f2dc;
      lVar10 = 0;
      *puVar3 = pvVar4;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar2 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar2 = &PTR_LAB_00150e68;
    uVar9 = *(ushort *)((long)puVar3 + lVar10 + 0x19);
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    pcVar12 = "...";
LAB_0012e720:
    *(ushort *)((long)puVar2 + 9) = uVar9 & 0xf000 | 0x540;
    uVar11 = 3;
  }
  puVar2[2] = pcVar12;
  puVar2[3] = uVar11;
code_r0x0012ee60:
  return puVar2;
code_r0x0012ea54:
  puVar3 = (undefined8 *)FUN_001412c0(param_1);
  goto joined_r0x0012f020;
}



/* 0012f2e4 FUN_0012f2e4 */

void FUN_0012f2e4(long *param_1,long param_2)

{
  size_t sVar1;
  long *plVar2;
  void *pvVar3;
  void *pvVar4;
  long lVar5;
  long *__dest;
  long *plVar6;
  
  pvVar4 = (void *)(param_2 + 0x2b0);
  plVar2 = param_1 + 4;
  param_1[5] = 0;
  *plVar2 = 0;
  *param_1 = param_2;
  param_1[1] = (long)plVar2;
  __dest = param_1 + 0xb;
  param_1[0xc] = 0;
  *__dest = 0;
  plVar6 = param_1 + 8;
  *plVar6 = (long)__dest;
  param_1[2] = (long)plVar2;
  param_1[3] = (long)plVar6;
  param_1[7] = 0;
  param_1[6] = 0;
  param_1[9] = (long)__dest;
  param_1[10] = (long)(param_1 + 0x13);
  param_1[0xe] = 0;
  param_1[0xd] = 0;
  param_1[0x10] = 0;
  param_1[0xf] = 0;
  param_1[0x12] = 0;
  param_1[0x11] = 0;
  pvVar3 = *(void **)(param_2 + 0x298);
  if (pvVar3 == pvVar4) {
    sVar1 = *(long *)(param_2 + 0x2a0) - (long)pvVar3;
    if (sVar1 == 0) {
      pvVar4 = pvVar3;
    }
    else {
      memmove(plVar2,pvVar3,sVar1);
      pvVar3 = *(void **)(param_2 + 0x298);
      pvVar4 = *(void **)(param_2 + 0x2a0);
    }
    param_1[2] = (long)plVar2 + ((long)pvVar4 - (long)pvVar3);
    *(void **)(param_2 + 0x2a0) = pvVar3;
  }
  else {
    param_1[1] = (long)pvVar3;
    lVar5 = *(long *)(param_2 + 0x2a0);
    param_1[3] = *(long *)(param_2 + 0x2a8);
    param_1[2] = lVar5;
    *(void **)(param_2 + 0x298) = pvVar4;
    *(void **)(param_2 + 0x2a0) = pvVar4;
    *(long *)(param_2 + 0x2a8) = param_2 + 0x2d0;
  }
  pvVar3 = *(void **)(param_2 + 0x240);
  pvVar4 = (void *)(param_2 + 600);
  plVar2 = (long *)*plVar6;
  if (pvVar3 == pvVar4) {
    if (plVar2 != __dest) {
      free(plVar2);
      param_1[8] = (long)__dest;
      param_1[9] = (long)__dest;
      pvVar3 = *(void **)(param_2 + 0x240);
      param_1[10] = (long)(param_1 + 0x13);
    }
    sVar1 = *(long *)(param_2 + 0x248) - (long)pvVar3;
    if (sVar1 == 0) {
      pvVar4 = pvVar3;
    }
    else {
      memmove(__dest,pvVar3,sVar1);
      pvVar3 = *(void **)(param_2 + 0x240);
      pvVar4 = *(void **)(param_2 + 0x248);
    }
    param_1[9] = (long)__dest + ((long)pvVar4 - (long)pvVar3);
    *(void **)(param_2 + 0x248) = pvVar3;
  }
  else {
    *plVar6 = (long)pvVar3;
    if (plVar2 == __dest) {
      lVar5 = *(long *)(param_2 + 0x248);
      param_1[10] = *(long *)(param_2 + 0x250);
      param_1[9] = lVar5;
      *(void **)(param_2 + 0x240) = pvVar4;
      *(void **)(param_2 + 0x248) = pvVar4;
      *(long *)(param_2 + 0x250) = param_2 + 0x298;
    }
    else {
      *(long **)(param_2 + 0x240) = plVar2;
      lVar5 = param_1[9];
      param_1[9] = *(long *)(param_2 + 0x248);
      *(long *)(param_2 + 0x248) = lVar5;
      lVar5 = param_1[10];
      param_1[10] = *(long *)(param_2 + 0x250);
      *(long *)(param_2 + 0x250) = lVar5;
      *(undefined8 *)(param_2 + 0x248) = *(undefined8 *)(param_2 + 0x240);
    }
  }
  lVar5 = *param_1;
  *(undefined8 *)(lVar5 + 0x2a0) = *(undefined8 *)(lVar5 + 0x298);
  *(undefined8 *)(lVar5 + 0x248) = *(undefined8 *)(lVar5 + 0x240);
  return;
}



/* 0012f48c FUN_0012f48c */

undefined8 * FUN_0012f48c(long *param_1,long param_2)

{
  char *pcVar1;
  byte *pbVar2;
  char *pcVar3;
  byte bVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  long *plVar7;
  undefined8 *puVar8;
  byte *pbVar9;
  long lVar10;
  byte *pbVar11;
  undefined1 uVar12;
  uint uVar13;
  long lVar14;
  size_t sVar15;
  long *plVar16;
  void *pvVar17;
  long *plVar18;
  long local_110;
  ulong local_108 [19];
  long local_70 [2];
  
  pbVar2 = (byte *)*param_1;
  pbVar11 = (byte *)param_1[1];
  if (pbVar11 == pbVar2) {
LAB_0012f50c:
    local_108[0] = local_108[0] & 0xffffffffffffff00;
    puVar5 = (undefined8 *)FUN_001316d4(param_1,param_2,local_108);
    if (puVar5 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    if (((char *)param_1[1] == (char *)*param_1) || (*(char *)*param_1 != 'I')) {
      if ((char)local_108[0] != '\0') {
        puVar5 = (undefined8 *)0x0;
      }
      return puVar5;
    }
    if ((local_108[0] & 1) == 0) {
      plVar16 = (long *)param_1[0x26];
      if (plVar16 == (long *)param_1[0x27]) {
        plVar7 = (long *)param_1[0x25];
        plVar18 = param_1 + 0x28;
        sVar15 = (long)plVar16 - (long)plVar7;
        if (plVar7 == plVar18) {
          pvVar17 = malloc(sVar15 * 2);
          if (pvVar17 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar16 != plVar18) {
            memcpy(pvVar17,plVar18,sVar15);
          }
          param_1[0x25] = (long)pvVar17;
        }
        else {
          pvVar17 = realloc(plVar7,sVar15 * 2);
          param_1[0x25] = (long)pvVar17;
          if (pvVar17 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar16 = (long *)((long)pvVar17 + sVar15);
        param_1[0x26] = (long)plVar16;
        param_1[0x27] = (long)((long)pvVar17 + ((long)sVar15 >> 2) * 8);
      }
      param_1[0x26] = (long)(plVar16 + 1);
      *plVar16 = (long)puVar5;
    }
    lVar14 = FUN_00131844(param_1,param_2 != 0);
    if (lVar14 == 0) {
      return (undefined8 *)0x0;
    }
    if (param_2 != 0) {
      *(undefined1 *)(param_2 + 1) = 1;
    }
    puVar8 = (undefined8 *)param_1[0x266];
    lVar10 = *(long *)((long)puVar8 + 8);
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar6 = malloc(0x1000);
      if (puVar6 == (void *)0x0) {
LAB_0012fba0:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar10 = 0;
      *puVar6 = puVar8;
      puVar6[1] = 0;
      param_1[0x266] = (long)puVar6;
      puVar8 = puVar6;
    }
    *(long *)((long)puVar8 + 8) = lVar10 + 0x20;
    puVar6 = (undefined8 *)((long)puVar8 + lVar10 + 0x10);
    *puVar6 = &PTR_LAB_00152d68;
    *(undefined8 **)((long)puVar8 + lVar10 + 0x20) = puVar5;
    *(long *)((long)puVar8 + lVar10 + 0x28) = lVar14;
    *(undefined1 *)((long)puVar8 + lVar10 + 0x18) = 0x2d;
    *(ushort *)((long)puVar8 + lVar10 + 0x19) =
         *(ushort *)((long)puVar8 + lVar10 + 0x19) & 0xf000 | 0x540;
    return puVar6;
  }
  if (*pbVar2 == 0x5a) {
    *param_1 = (long)(pbVar2 + 1);
    local_70[0] = FUN_0012d3f8(param_1);
    if (local_70[0] == 0) {
      return (undefined8 *)0x0;
    }
    pcVar3 = (char *)*param_1;
    if (pcVar3 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar3 != 'E') {
      return (undefined8 *)0x0;
    }
    pcVar1 = pcVar3 + 1;
    *param_1 = (long)pcVar1;
    if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 's')) {
      *param_1 = (long)(pcVar3 + 2);
      lVar14 = FUN_001402c0();
      *param_1 = lVar14;
      local_108[0] = FUN_00140370(param_1,"string literal");
      puVar5 = (undefined8 *)FUN_0014041c(param_1,local_70,local_108);
      return puVar5;
    }
    FUN_0012f2e4(local_108,param_1);
    pcVar3 = (char *)*param_1;
    if ((pcVar3 == (char *)param_1[1]) || (*pcVar3 != 'd')) {
                    /* try { // try from 0012fa34 to 0012fa3f has its CatchHandler @ 0012fbac */
      local_110 = FUN_0012f48c(param_1,param_2);
      if (local_110 != 0) {
        lVar14 = FUN_001402c0(*param_1,param_1[1]);
        *param_1 = lVar14;
LAB_0012fa54:
        puVar5 = (undefined8 *)FUN_0014041c(param_1,local_70,&local_110);
        goto LAB_0012fa70;
      }
    }
    else {
      *param_1 = (long)(pcVar3 + 1);
      FUN_0012de0c(param_1,1);
      pcVar3 = (char *)*param_1;
      if ((pcVar3 != (char *)param_1[1]) && (*pcVar3 == '_')) {
        *param_1 = (long)(pcVar3 + 1);
                    /* try { // try from 0012fa1c to 0012fa27 has its CatchHandler @ 0012fba8 */
        local_110 = FUN_0012f48c(param_1,param_2);
        if (local_110 != 0) goto LAB_0012fa54;
      }
    }
    puVar5 = (undefined8 *)0x0;
LAB_0012fa70:
    FUN_001302b0(local_108);
    return puVar5;
  }
  if (*pbVar2 != 0x4e) goto LAB_0012f50c;
  pbVar9 = pbVar2 + 1;
  *param_1 = (long)pbVar9;
  if (pbVar9 == pbVar11) {
    uVar13 = 0;
    goto LAB_0012f618;
  }
  if (*pbVar9 == 0x48) {
    pbVar9 = pbVar2 + 2;
    *param_1 = (long)pbVar9;
    if (param_2 == 0) goto LAB_0012f6a0;
    uVar12 = 1;
    lVar14 = 0x18;
  }
  else {
    if (*pbVar9 == 0x72) {
      pbVar9 = pbVar2 + 2;
      uVar13 = 4;
      *param_1 = (long)pbVar9;
      if (pbVar9 != pbVar11) goto LAB_0012f988;
LAB_0012f618:
      pbVar9 = pbVar11;
    }
    else {
      uVar13 = 0;
      if (pbVar9 == pbVar11) goto LAB_0012f618;
LAB_0012f988:
      if (*pbVar9 == 0x56) {
        pbVar9 = pbVar9 + 1;
        uVar13 = uVar13 | 2;
        *param_1 = (long)pbVar9;
      }
      if (pbVar9 == pbVar11) goto LAB_0012f618;
      if (*pbVar9 == 0x4b) {
        pbVar9 = pbVar9 + 1;
        uVar13 = uVar13 | 1;
        *param_1 = (long)pbVar9;
      }
    }
    if (param_2 != 0) {
      *(uint *)(param_2 + 4) = uVar13;
    }
    if (pbVar9 == pbVar11) {
LAB_0012f690:
      if (param_2 == 0) goto LAB_0012f6a0;
      uVar12 = 0;
    }
    else if (*pbVar9 == 0x4f) {
      pbVar9 = pbVar9 + 1;
      *param_1 = (long)pbVar9;
      if (param_2 == 0) goto LAB_0012f6a0;
      uVar12 = 2;
    }
    else {
      if (*pbVar9 != 0x52) goto LAB_0012f690;
      pbVar9 = pbVar9 + 1;
      *param_1 = (long)pbVar9;
      if (param_2 == 0) goto LAB_0012f6a0;
      uVar12 = 1;
    }
    lVar14 = 8;
  }
  *(undefined1 *)(param_2 + lVar14) = uVar12;
LAB_0012f6a0:
  plVar16 = param_1 + 0x28;
  puVar5 = (undefined8 *)0x0;
  do {
    while( true ) {
      if ((pbVar9 != pbVar11) && (*pbVar9 == 0x45)) {
        *param_1 = (long)(pbVar9 + 1);
        if (puVar5 == (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        if (param_1[0x25] == param_1[0x26]) {
          return (undefined8 *)0x0;
        }
        param_1[0x26] = param_1[0x26] + -8;
        return puVar5;
      }
      if (param_2 != 0) {
        *(undefined1 *)(param_2 + 1) = 0;
      }
      if (pbVar11 != pbVar9) break;
LAB_0012f7d8:
      puVar8 = (undefined8 *)0x0;
LAB_0012f7dc:
      puVar8 = (undefined8 *)FUN_00132590(param_1,param_2,puVar5,puVar8);
LAB_0012f7ec:
      if (puVar8 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
LAB_0012f7f4:
      plVar18 = (long *)param_1[0x26];
      if (plVar18 == (long *)param_1[0x27]) {
        plVar7 = (long *)param_1[0x25];
        sVar15 = (long)plVar18 - (long)plVar7;
        if (plVar7 == plVar16) {
          pvVar17 = malloc(sVar15 * 2);
          if (pvVar17 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar18 != plVar16) {
            memcpy(pvVar17,plVar16,sVar15);
          }
          param_1[0x25] = (long)pvVar17;
        }
        else {
          pvVar17 = realloc(plVar7,sVar15 * 2);
          param_1[0x25] = (long)pvVar17;
          if (pvVar17 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar18 = (long *)((long)pvVar17 + sVar15);
        param_1[0x26] = (long)plVar18;
        param_1[0x27] = (long)((long)pvVar17 + ((long)sVar15 >> 2) * 8);
      }
      param_1[0x26] = (long)(plVar18 + 1);
      *plVar18 = (long)puVar8;
      pbVar9 = (byte *)*param_1;
      pbVar2 = (byte *)param_1[1];
      pbVar11 = pbVar9;
      puVar5 = puVar8;
      if ((pbVar9 != pbVar2) && (pbVar11 = pbVar2, *pbVar9 == 0x4d)) {
        pbVar9 = pbVar9 + 1;
        *param_1 = (long)pbVar9;
      }
    }
    bVar4 = *pbVar9;
    puVar8 = (undefined8 *)0x0;
    if (bVar4 < 0x53) {
      if (bVar4 == 0x44) {
        if (((ulong)((long)pbVar11 - (long)pbVar9) < 2) || ((pbVar9[1] | 0x20) != 0x74))
        goto LAB_0012f7d8;
        if (puVar5 != (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        puVar8 = (undefined8 *)FUN_00132180(param_1);
        goto LAB_0012f7ec;
      }
      if (bVar4 != 0x49) goto LAB_0012f7dc;
      if (puVar5 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      lVar14 = FUN_00131844(param_1,param_2 != 0);
      if (lVar14 == 0) {
        return (undefined8 *)0x0;
      }
      if (*(char *)(puVar5 + 1) == '-') {
        return (undefined8 *)0x0;
      }
      if (param_2 != 0) {
        *(undefined1 *)(param_2 + 1) = 1;
      }
      pvVar17 = (void *)param_1[0x266];
      lVar10 = *(long *)((long)pvVar17 + 8);
      puVar6 = pvVar17;
      if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
        puVar6 = malloc(0x1000);
        if (puVar6 == (void *)0x0) goto LAB_0012fba0;
        lVar10 = 0;
        *puVar6 = pvVar17;
        puVar6[1] = 0;
        param_1[0x266] = (long)puVar6;
      }
      *(long *)((long)puVar6 + 8) = lVar10 + 0x20;
      puVar8 = (undefined8 *)((long)puVar6 + lVar10 + 0x10);
      *puVar8 = &PTR_LAB_00152d68;
      *(undefined8 **)((long)puVar6 + lVar10 + 0x20) = puVar5;
      *(long *)((long)puVar6 + lVar10 + 0x28) = lVar14;
      *(undefined1 *)((long)puVar6 + lVar10 + 0x18) = 0x2d;
      *(ushort *)((long)puVar6 + lVar10 + 0x19) =
           *(ushort *)((long)puVar6 + lVar10 + 0x19) & 0xf000 | 0x540;
      goto LAB_0012f7f4;
    }
    if (bVar4 != 0x53) {
      if (bVar4 == 0x54) {
        if (puVar5 != (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        puVar8 = (undefined8 *)FUN_00131dbc(param_1);
        goto LAB_0012f7ec;
      }
      goto LAB_0012f7dc;
    }
    if (((ulong)((long)pbVar11 - (long)pbVar9) < 2) || (pbVar9[1] != 0x74)) {
      puVar8 = (undefined8 *)FUN_001322b4(param_1);
      if (puVar8 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      if (*(char *)(puVar8 + 1) == '\x1b') goto LAB_0012f7dc;
    }
    else {
      pvVar17 = (void *)param_1[0x266];
      *param_1 = (long)(pbVar9 + 2);
      lVar14 = *(long *)((long)pvVar17 + 8);
      puVar6 = pvVar17;
      if (lVar14 - 0xfd0U < 0xfffffffffffff00f || lVar14 == -0x21) {
        puVar6 = malloc(0x1000);
        if (puVar6 == (void *)0x0) goto LAB_0012fba0;
        lVar14 = 0;
        *puVar6 = pvVar17;
        puVar6[1] = 0;
        param_1[0x266] = (long)puVar6;
      }
      *(long *)((long)puVar6 + 8) = lVar14 + 0x20;
      puVar8 = (undefined8 *)((long)puVar6 + lVar14 + 0x10);
      *puVar8 = &PTR_LAB_00150e68;
      *(undefined1 *)((long)puVar6 + lVar14 + 0x18) = 8;
      *(ushort *)((long)puVar6 + lVar14 + 0x19) =
           *(ushort *)((long)puVar6 + lVar14 + 0x19) & 0xf000 | 0x540;
      *(undefined **)((long)puVar6 + lVar14 + 0x20) = &DAT_001140c3;
      *(undefined8 *)((long)puVar6 + lVar14 + 0x28) = 3;
    }
    if (puVar5 != (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    pbVar9 = (byte *)*param_1;
    pbVar11 = (byte *)param_1[1];
    puVar5 = puVar8;
  } while( true );
}



/* 0012fbc0 FUN_0012fbc0 */

undefined8 * FUN_0012fbc0(long *param_1)

{
  long *__src;
  undefined8 *puVar1;
  long lVar2;
  long *__ptr;
  void *pvVar3;
  char *pcVar4;
  long lVar5;
  byte *pbVar6;
  long lVar7;
  undefined **ppuVar8;
  undefined1 uVar9;
  byte *pbVar10;
  uint uVar11;
  size_t __n;
  long *plVar12;
  undefined1 auVar13 [16];
  
  pbVar6 = (byte *)*param_1;
  pbVar10 = (byte *)param_1[1];
  if (pbVar10 == pbVar6) {
    uVar11 = 0;
  }
  else {
    uVar11 = (uint)*pbVar6;
  }
  uVar11 = uVar11 - 0x4a >> 1 | uVar11 << 0x1f;
  if ((int)uVar11 < 5) {
    if (uVar11 == 0) {
      lVar7 = param_1[2];
      lVar5 = param_1[3];
      pbVar6 = pbVar6 + 1;
      __src = param_1 + 5;
      *param_1 = (long)pbVar6;
      while ((pbVar6 == pbVar10 || (*pbVar6 != 0x45))) {
        lVar2 = FUN_0012fbc0(param_1);
        if (lVar2 == 0) {
          return (undefined8 *)0x0;
        }
        plVar12 = (long *)param_1[3];
        if (plVar12 == (long *)param_1[4]) {
          __ptr = (long *)param_1[2];
          __n = (long)plVar12 - (long)__ptr;
          if (__ptr == __src) {
            pvVar3 = malloc(__n * 2);
            if (pvVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar12 != __src) {
              memcpy(pvVar3,__src,__n);
            }
            param_1[2] = (long)pvVar3;
          }
          else {
            pvVar3 = realloc(__ptr,__n * 2);
            param_1[2] = (long)pvVar3;
            if (pvVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar12 = (long *)((long)pvVar3 + __n);
          param_1[4] = (long)((long)pvVar3 + ((long)__n >> 2) * 8);
        }
        param_1[3] = (long)(plVar12 + 1);
        *plVar12 = lVar2;
        pbVar10 = (byte *)param_1[1];
        pbVar6 = (byte *)*param_1;
      }
      *param_1 = (long)(pbVar6 + 1);
      auVar13 = FUN_00130060(param_1,lVar5 - lVar7 >> 3);
      pvVar3 = (void *)param_1[0x266];
      lVar7 = *(long *)((long)pvVar3 + 8);
      puVar1 = pvVar3;
      if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
        puVar1 = malloc(0x1000);
        if (puVar1 == (void *)0x0) {
LAB_0012fee4:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar7 = 0;
        *puVar1 = pvVar3;
        puVar1[1] = 0;
        param_1[0x266] = (long)puVar1;
      }
      lVar5 = (long)puVar1 + lVar7;
      ppuVar8 = &PTR_LAB_00152dd8;
      *(long *)((long)puVar1 + 8) = lVar7 + 0x20;
      uVar9 = 0x29;
LAB_0012fdf0:
      *(undefined8 *)(lVar5 + 0x10) = ppuVar8;
      *(undefined1 *)(lVar5 + 0x18) = uVar9;
      *(undefined1 (*) [16])(lVar5 + 0x20) = auVar13;
      *(ushort *)(lVar5 + 0x19) = *(ushort *)(lVar5 + 0x19) & 0xf000 | 0x540;
      return (undefined8 *)(lVar5 + 0x10);
    }
    if (uVar11 == 1) {
      if (((ulong)((long)pbVar10 - (long)pbVar6) < 2) || (pbVar6[1] != 0x5a)) {
        puVar1 = (undefined8 *)FUN_001349d0(param_1);
        return puVar1;
      }
      *param_1 = (long)(pbVar6 + 2);
      puVar1 = (undefined8 *)FUN_0012d3f8(param_1);
joined_r0x0012fc5c:
      if (puVar1 != (undefined8 *)0x0) {
        pcVar4 = (char *)*param_1;
        if ((pcVar4 == (char *)param_1[1]) || (*pcVar4 != 'E')) {
          puVar1 = (undefined8 *)0x0;
        }
        else {
          *param_1 = (long)(pcVar4 + 1);
        }
      }
      return puVar1;
    }
  }
  else if (uVar11 == 5) {
    if ((pbVar10 != pbVar6) && (*pbVar6 == 0x54)) {
      if ((ulong)((long)pbVar10 - (long)pbVar6) < 2) {
        uVar11 = 0;
      }
      else {
        uVar11 = (uint)pbVar6[1];
      }
      pcVar4 = memchr("yptnk",uVar11,5);
      if ((pcVar4 != (char *)0x0) && (pcVar4 != "")) {
        lVar7 = FUN_0013aab4(param_1,0);
        if (lVar7 == 0) {
          return (undefined8 *)0x0;
        }
        lVar5 = FUN_0012fbc0(param_1);
        auVar13._8_8_ = lVar5;
        auVar13._0_8_ = lVar7;
        if (lVar5 == 0) {
          return (undefined8 *)0x0;
        }
        pvVar3 = (void *)param_1[0x266];
        lVar7 = *(long *)((long)pvVar3 + 8);
        puVar1 = pvVar3;
        if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
          puVar1 = malloc(0x1000);
          if (puVar1 == (void *)0x0) goto LAB_0012fee4;
          lVar7 = 0;
          *puVar1 = pvVar3;
          puVar1[1] = 0;
          param_1[0x266] = (long)puVar1;
        }
        lVar5 = (long)puVar1 + lVar7;
        ppuVar8 = &PTR_LAB_00152e48;
        *(long *)((long)puVar1 + 8) = lVar7 + 0x20;
        uVar9 = 0x22;
        goto LAB_0012fdf0;
      }
    }
  }
  else if (uVar11 == 7) {
    *param_1 = (long)(pbVar6 + 1);
    puVar1 = (undefined8 *)FUN_00132ffc(param_1);
    goto joined_r0x0012fc5c;
  }
  puVar1 = (undefined8 *)FUN_0012df4c(param_1);
  return puVar1;
}



/* 0012fee8 FUN_0012fee8 */

void FUN_0012fee8(undefined8 *param_1,undefined8 *param_2)

{
  void *__dest;
  undefined8 uVar1;
  size_t __n;
  undefined8 *__src;
  undefined8 *puVar2;
  
  puVar2 = (undefined8 *)param_1[1];
  if (puVar2 == (undefined8 *)param_1[2]) {
    __src = (undefined8 *)*param_1;
    __n = (long)puVar2 - (long)__src;
    if (__src == param_1 + 3) {
      __dest = malloc(__n * 2);
      if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (puVar2 != __src) {
        memmove(__dest,__src,__n);
      }
      *param_1 = __dest;
    }
    else {
      __dest = realloc(__src,__n * 2);
      *param_1 = __dest;
      if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    puVar2 = (undefined8 *)((long)__dest + __n);
    param_1[1] = puVar2;
    param_1[2] = (void *)((long)__dest + ((long)__n >> 2) * 8);
  }
  uVar1 = *param_2;
  param_1[1] = puVar2 + 1;
  *puVar2 = uVar1;
  return;
}



/* 0012ffc0 FUN_0012ffc0 */

void FUN_0012ffc0(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00152eb8;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 10;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* 00130060 FUN_00130060 */

undefined1  [16] FUN_00130060(long param_1,ulong param_2)

{
  void *__src;
  void *pvVar1;
  undefined8 *puVar2;
  long lVar3;
  size_t __n;
  undefined8 *puVar4;
  long lVar5;
  ulong uVar6;
  ulong uVar7;
  undefined1 auVar8 [16];
  
  lVar5 = *(long *)(param_1 + 0x10);
  pvVar1 = *(void **)(param_1 + 0x18);
  uVar6 = (long)pvVar1 - lVar5 >> 3;
  if (uVar6 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0xaa0,
                 &DAT_001128c8);
  }
  __src = (void *)(lVar5 + param_2 * 8);
  puVar4 = *(undefined8 **)(param_1 + 0x1330);
  __n = (long)pvVar1 - (long)__src;
  lVar3 = puVar4[1];
  uVar7 = (ulong)((int)__n + 0xf) & 0xfffffff0;
  puVar2 = puVar4;
  if (0xfef < lVar3 + uVar7) {
    if (0xff0 < uVar7) {
      puVar2 = malloc(uVar7 + 0x10);
      if (puVar2 == (undefined8 *)0x0) {
LAB_001301b8:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      *puVar2 = *puVar4;
      puVar2[1] = 0;
      *puVar4 = puVar2;
      puVar2 = puVar2 + 2;
      goto joined_r0x00130120;
    }
    puVar2 = malloc(0x1000);
    if (puVar2 == (undefined8 *)0x0) goto LAB_001301b8;
    lVar3 = 0;
    *puVar2 = puVar4;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  puVar2[1] = lVar3 + uVar7;
  puVar2 = (undefined8 *)((long)puVar2 + lVar3 + 0x10);
joined_r0x00130120:
  if (pvVar1 != __src) {
    memmove(puVar2,__src,__n);
    lVar5 = *(long *)(param_1 + 0x10);
    uVar6 = *(long *)(param_1 + 0x18) - lVar5 >> 3;
  }
  if (uVar6 < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0x87,
                 "shrinkToSize() can\'t expand!");
  }
  auVar8._8_8_ = (long)__n >> 3;
  *(ulong *)(param_1 + 0x18) = lVar5 + param_2 * 8;
  auVar8._0_8_ = puVar2;
  return auVar8;
}



/* 001301bc FUN_001301bc */

void FUN_001301bc(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 undefined8 *param_5,undefined8 *param_6,undefined4 *param_7,undefined1 *param_8)

{
  undefined4 uVar1;
  undefined1 uVar2;
  undefined8 *puVar3;
  long lVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  void *pvVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  
  pvVar8 = *(void **)(param_1 + 0x1330);
  lVar4 = *(long *)((long)pvVar8 + 8);
  puVar3 = pvVar8;
  if (lVar4 - 4000U < 0xfffffffffffff00f || lVar4 == -0x51) {
    puVar3 = malloc(0x1000);
    if (puVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar4 = 0;
    *puVar3 = pvVar8;
    puVar3[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar3;
  }
  *(long *)((long)puVar3 + 8) = lVar4 + 0x50;
  *(undefined ***)((long)puVar3 + lVar4 + 0x10) = &PTR_LAB_00152f98;
  uVar1 = *param_7;
  uVar2 = *param_8;
  *(undefined1 *)((long)puVar3 + lVar4 + 0x18) = 0x13;
  uVar5 = *param_3;
  uVar6 = *param_5;
  uVar7 = *param_6;
  uVar10 = param_4[1];
  uVar9 = *param_4;
  *(undefined8 *)((long)puVar3 + lVar4 + 0x20) = *param_2;
  *(undefined8 *)((long)puVar3 + lVar4 + 0x28) = uVar5;
  *(ushort *)((long)puVar3 + lVar4 + 0x19) =
       *(ushort *)((long)puVar3 + lVar4 + 0x19) & 0xf000 | 0x100;
  *(undefined8 *)((long)puVar3 + lVar4 + 0x38) = uVar10;
  *(undefined8 *)((long)puVar3 + lVar4 + 0x30) = uVar9;
  *(undefined8 *)((long)puVar3 + lVar4 + 0x40) = uVar6;
  *(undefined8 *)((long)puVar3 + lVar4 + 0x48) = uVar7;
  *(undefined4 *)((long)puVar3 + lVar4 + 0x50) = uVar1;
  *(undefined1 *)((long)puVar3 + lVar4 + 0x54) = uVar2;
  return;
}



/* 001302b0 FUN_001302b0 */

void FUN_001302b0(long *param_1)

{
  long *plVar1;
  void *pvVar2;
  void *pvVar3;
  long *plVar4;
  long *plVar5;
  long *plVar6;
  long lVar7;
  long lVar8;
  
  lVar8 = *param_1;
  plVar4 = (long *)param_1[1];
  plVar1 = param_1 + 4;
  pvVar3 = *(void **)(lVar8 + 0x298);
  pvVar2 = (void *)(lVar8 + 0x2b0);
  if (plVar4 == plVar1) {
    if (pvVar3 != pvVar2) {
      free(pvVar3);
      *(void **)(lVar8 + 0x298) = pvVar2;
      plVar4 = (long *)param_1[1];
      *(void **)(lVar8 + 0x2a0) = pvVar2;
      *(long *)(lVar8 + 0x2a8) = lVar8 + 0x2d0;
    }
    if (param_1[2] - (long)plVar4 == 0) {
      plVar5 = plVar4;
    }
    else {
      memmove(pvVar2,plVar4,param_1[2] - (long)plVar4);
      plVar4 = (long *)param_1[1];
      plVar5 = (long *)param_1[2];
    }
    *(long *)(lVar8 + 0x2a0) = (long)pvVar2 + ((long)plVar5 - (long)plVar4);
    param_1[2] = (long)plVar4;
  }
  else {
    *(long **)(lVar8 + 0x298) = plVar4;
    if (pvVar3 == pvVar2) {
      lVar7 = param_1[2];
      *(long *)(lVar8 + 0x2a8) = param_1[3];
      *(long *)(lVar8 + 0x2a0) = lVar7;
      param_1[1] = (long)plVar1;
      param_1[2] = (long)plVar1;
      param_1[3] = (long)(param_1 + 8);
    }
    else {
      param_1[1] = (long)pvVar3;
      lVar7 = *(long *)(lVar8 + 0x2a0);
      *(long *)(lVar8 + 0x2a0) = param_1[2];
      param_1[2] = lVar7;
      lVar7 = *(long *)(lVar8 + 0x2a8);
      *(long *)(lVar8 + 0x2a8) = param_1[3];
      param_1[2] = param_1[1];
      param_1[3] = lVar7;
    }
  }
  lVar8 = *param_1;
  plVar5 = (long *)param_1[8];
  plVar4 = param_1 + 0xb;
  pvVar3 = *(void **)(lVar8 + 0x240);
  pvVar2 = (void *)(lVar8 + 600);
  if (plVar5 == plVar4) {
    if (pvVar3 != pvVar2) {
      free(pvVar3);
      *(void **)(lVar8 + 0x240) = pvVar2;
      plVar5 = (long *)param_1[8];
      *(void **)(lVar8 + 0x248) = pvVar2;
      *(long *)(lVar8 + 0x250) = lVar8 + 0x298;
    }
    if (param_1[9] - (long)plVar5 == 0) {
      plVar6 = plVar5;
    }
    else {
      memmove(pvVar2,plVar5,param_1[9] - (long)plVar5);
      plVar5 = (long *)param_1[8];
      plVar6 = (long *)param_1[9];
    }
    *(long *)(lVar8 + 0x248) = (long)pvVar2 + ((long)plVar6 - (long)plVar5);
  }
  else {
    *(long **)(lVar8 + 0x240) = plVar5;
    if (pvVar3 == pvVar2) {
      lVar7 = param_1[9];
      *(long *)(lVar8 + 0x250) = param_1[10];
      *(long *)(lVar8 + 0x248) = lVar7;
      param_1[8] = (long)plVar4;
      param_1[9] = (long)plVar4;
      param_1[10] = (long)(param_1 + 0x13);
      goto LAB_00130454;
    }
    param_1[8] = (long)pvVar3;
    lVar7 = *(long *)(lVar8 + 0x248);
    *(long *)(lVar8 + 0x248) = param_1[9];
    param_1[9] = lVar7;
    lVar7 = *(long *)(lVar8 + 0x250);
    *(long *)(lVar8 + 0x250) = param_1[10];
    plVar5 = (long *)param_1[8];
    param_1[10] = lVar7;
  }
  param_1[9] = (long)plVar5;
  if (plVar5 != plVar4) {
    free(plVar5);
  }
LAB_00130454:
  if ((long *)param_1[1] == plVar1) {
    return;
  }
  free((long *)param_1[1]);
  return;
}



/* 00130490 FUN_00130490 */

void FUN_00130490(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "template parameter object for ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0x1e;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00130540 FUN_00130540 */

void FUN_00130540(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "vtable for ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0xb;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 001305f0 FUN_001305f0 */

void FUN_001305f0(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "VTT for ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 8;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 001306a0 FUN_001306a0 */

void FUN_001306a0(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "typeinfo for ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0xd;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00130750 FUN_00130750 */

void FUN_00130750(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "typeinfo name for ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0x12;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00130800 FUN_00130800 */

undefined8 FUN_00130800(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  byte *pbVar4;
  byte *pbVar5;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if (pbVar1 == pbVar2) {
    return 1;
  }
  if (*pbVar1 == 0x68) {
    pbVar3 = pbVar1 + 1;
    *param_1 = (long)pbVar3;
    if (pbVar3 == pbVar2) {
      return 1;
    }
    pbVar4 = pbVar3;
    if (*pbVar3 == 0x6e) {
      pbVar4 = pbVar1 + 2;
      *param_1 = (long)pbVar4;
    }
    if (pbVar2 == pbVar4) {
      return 1;
    }
    if (*pbVar4 - 0x3a < 0xfffffff6) {
      return 1;
    }
    do {
      if (*pbVar4 - 0x3a < 0xfffffff6) goto LAB_00130880;
      pbVar4 = pbVar4 + 1;
      *param_1 = (long)pbVar4;
    } while (pbVar4 != pbVar2);
  }
  else {
    if (*pbVar1 != 0x76) {
      return 1;
    }
    pbVar3 = pbVar1 + 1;
    *param_1 = (long)pbVar3;
    if (pbVar3 == pbVar2) {
      return 1;
    }
    pbVar5 = pbVar3;
    if (*pbVar3 == 0x6e) {
      pbVar5 = pbVar1 + 2;
      *param_1 = (long)pbVar5;
    }
    if (pbVar2 == pbVar5) {
      return 1;
    }
    if (*pbVar5 - 0x3a < 0xfffffff6) {
      return 1;
    }
    do {
      if (*pbVar5 - 0x3a < 0xfffffff6) goto LAB_0013092c;
      pbVar5 = pbVar5 + 1;
      *param_1 = (long)pbVar5;
    } while (pbVar5 != pbVar2);
    pbVar5 = pbVar2;
LAB_0013092c:
    if (pbVar5 == pbVar3) {
      return 1;
    }
    if (pbVar5 == pbVar2) {
      return 1;
    }
    if (*pbVar5 != 0x5f) {
      return 1;
    }
    pbVar3 = pbVar5 + 1;
    *param_1 = (long)pbVar3;
    if (pbVar3 == pbVar2) {
      return 1;
    }
    pbVar4 = pbVar3;
    if (*pbVar3 == 0x6e) {
      pbVar4 = pbVar5 + 2;
      *param_1 = (long)pbVar4;
    }
    if (pbVar2 == pbVar4) {
      return 1;
    }
    if (*pbVar4 - 0x3a < 0xfffffff6) {
      return 1;
    }
    do {
      if (*pbVar4 - 0x3a < 0xfffffff6) goto LAB_00130880;
      pbVar4 = pbVar4 + 1;
      *param_1 = (long)pbVar4;
    } while (pbVar4 != pbVar2);
  }
  pbVar4 = pbVar2;
LAB_00130880:
  if (((pbVar4 == pbVar3) || (pbVar4 == pbVar2)) || (*pbVar4 != 0x5f)) {
    return 1;
  }
  *param_1 = (long)(pbVar4 + 1);
  return 0;
}



/* 001309b0 FUN_001309b0 */

void FUN_001309b0(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "covariant return thunk to ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0x1a;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00130a60 FUN_00130a60 */

void FUN_00130a60(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150df8;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x16;
  uVar3 = *param_2;
  uVar4 = *param_3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 00130b08 FUN_00130b08 */

void FUN_00130b08(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "thread-local initialization routine for ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0x28;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00130bb8 FUN_00130bb8 */

void FUN_00130bb8(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "virtual thunk to ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0x11;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00130c68 FUN_00130c68 */

void FUN_00130c68(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "non-virtual thunk to ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0x15;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* 00130d14 FUN_00130d14 */

void FUN_00130d14(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150d78;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x15;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "reference temporary for ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 0x18;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00130dc4 FUN_00130dc4 */

undefined8 FUN_00130dc4(long *param_1,undefined8 *param_2)

{
  long *__src;
  char *pcVar1;
  long lVar2;
  undefined8 *puVar3;
  long *__ptr;
  undefined8 uVar4;
  char *pcVar5;
  long lVar6;
  char *pcVar7;
  size_t __n;
  undefined1 uVar8;
  undefined8 *puVar9;
  long *plVar10;
  void *pvVar11;
  
  pcVar5 = (char *)*param_1;
  pcVar7 = (char *)param_1[1];
  if (pcVar5 != pcVar7) {
    __src = param_1 + 0x28;
    do {
      if (*pcVar5 != 'W') {
        return 0;
      }
      pcVar1 = pcVar5 + 1;
      *param_1 = (long)pcVar1;
      if ((pcVar1 == pcVar7) || (*pcVar1 != 'P')) {
        uVar8 = 0;
      }
      else {
        uVar8 = 1;
        *param_1 = (long)(pcVar5 + 2);
      }
      lVar2 = FUN_00131230(param_1);
      if (lVar2 == 0) {
        return 1;
      }
      pvVar11 = (void *)param_1[0x266];
      lVar6 = *(long *)((long)pvVar11 + 8);
      puVar3 = pvVar11;
      if (lVar6 - 0xfc0U < 0xfffffffffffff00f || lVar6 == -0x31) {
        puVar3 = malloc(0x1000);
        if (puVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar6 = 0;
        *puVar3 = pvVar11;
        puVar3[1] = 0;
        param_1[0x266] = (long)puVar3;
      }
      uVar4 = *param_2;
      *(long *)((long)puVar3 + 8) = lVar6 + 0x30;
      puVar9 = (undefined8 *)((long)puVar3 + lVar6 + 0x10);
      *puVar9 = &PTR_LAB_00150ed8;
      *(undefined8 *)((long)puVar3 + lVar6 + 0x20) = uVar4;
      *(long *)((long)puVar3 + lVar6 + 0x28) = lVar2;
      *(undefined1 *)((long)puVar3 + lVar6 + 0x18) = 0x1b;
      *(undefined1 *)((long)puVar3 + lVar6 + 0x30) = uVar8;
      *(ushort *)((long)puVar3 + lVar6 + 0x19) =
           *(ushort *)((long)puVar3 + lVar6 + 0x19) & 0xf000 | 0x540;
      *param_2 = puVar9;
      plVar10 = (long *)param_1[0x26];
      if (plVar10 == (long *)param_1[0x27]) {
        __ptr = (long *)param_1[0x25];
        __n = (long)plVar10 - (long)__ptr;
        if (__ptr == __src) {
          pvVar11 = malloc(__n * 2);
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar10 != __src) {
            memcpy(pvVar11,__src,__n);
          }
          param_1[0x25] = (long)pvVar11;
        }
        else {
          pvVar11 = realloc(__ptr,__n * 2);
          param_1[0x25] = (long)pvVar11;
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar10 = (long *)((long)pvVar11 + __n);
        param_1[0x27] = (long)((long)pvVar11 + ((long)__n >> 2) * 8);
      }
      param_1[0x26] = (long)(plVar10 + 1);
      *plVar10 = (long)puVar9;
      pcVar5 = (char *)*param_1;
      pcVar7 = (char *)param_1[1];
    } while (pcVar5 != pcVar7);
  }
  return 0;
}



/* 00131230 FUN_00131230 */

undefined8 * FUN_00131230(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  undefined8 *puVar4;
  byte *pbVar5;
  long lVar6;
  ulong uVar7;
  ulong uVar8;
  char *pcVar9;
  undefined8 *puVar10;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if ((pbVar2 == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
    return (undefined8 *)0x0;
  }
  pbVar3 = pbVar1 + 1;
  pbVar1 = pbVar1 + 1;
  uVar8 = 0;
  do {
    uVar7 = uVar8;
    pbVar5 = pbVar1;
    pcVar9 = (char *)pbVar3;
    *param_1 = (long)pbVar5;
    lVar6 = (ulong)pbVar5[-1] + uVar7 * 10;
    uVar8 = lVar6 - 0x30;
    if (pbVar5 == pbVar2) break;
    pbVar3 = (byte *)(pcVar9 + 1);
    pbVar1 = pbVar5 + 1;
  } while (*pbVar5 - 0x30 < 10);
  if ((ulong)((long)pbVar2 - (long)pcVar9) <= lVar6 - 0x31U) {
    return (undefined8 *)0x0;
  }
  *param_1 = (long)(pbVar5 + (ulong)pbVar5[-1] + uVar7 * 10 + -0x30);
  if ((uVar8 < 10) || (*(long *)pbVar5 != 0x5f4c41424f4c475f || *(short *)(pbVar5 + 8) != 0x4e5f)) {
    puVar10 = (undefined8 *)param_1[0x266];
    lVar6 = puVar10[1];
    if (0xfffffffffffff00e < lVar6 - 0xfd0U && lVar6 != -0x21) goto LAB_00131338;
    puVar4 = malloc(0x1000);
    if (puVar4 == (void *)0x0) goto LAB_001313d8;
    *puVar4 = puVar10;
    puVar4[1] = 0;
  }
  else {
    puVar10 = (undefined8 *)param_1[0x266];
    lVar6 = puVar10[1];
    if (0xfffffffffffff00e < lVar6 - 0xfd0U && lVar6 != -0x21) {
      pcVar9 = "(anonymous namespace)";
      uVar8 = 0x15;
      goto LAB_00131338;
    }
    puVar4 = malloc(0x1000);
    if (puVar4 == (undefined8 *)0x0) {
LAB_001313d8:
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    *puVar4 = puVar10;
    puVar4[1] = 0;
    pcVar9 = "(anonymous namespace)";
    uVar8 = 0x15;
  }
  lVar6 = 0;
  param_1[0x266] = (long)puVar4;
  puVar10 = puVar4;
LAB_00131338:
  puVar10[1] = lVar6 + 0x20;
  puVar4 = (undefined8 *)((long)puVar10 + lVar6 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(char **)((long)puVar10 + lVar6 + 0x20) = pcVar9;
  *(ulong *)((long)puVar10 + lVar6 + 0x28) = uVar8;
  *(undefined1 *)((long)puVar10 + lVar6 + 0x18) = 8;
  *(ushort *)((long)puVar10 + lVar6 + 0x19) =
       *(ushort *)((long)puVar10 + lVar6 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 001313dc FUN_001313dc */

undefined8 FUN_001313dc(long *param_1,long *param_2)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  long lVar4;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  *param_2 = 0;
  if ((pbVar2 == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
    return 1;
  }
  if (*pbVar1 - 0x30 < 10) {
    lVar4 = 0;
    do {
      pbVar3 = pbVar1 + 1;
      *param_1 = (long)pbVar3;
      *param_2 = lVar4 * 10;
      lVar4 = lVar4 * 10 + (ulong)*pbVar1 + -0x30;
      *param_2 = lVar4;
      if (pbVar3 == pbVar2) {
        return 0;
      }
      pbVar1 = pbVar3;
    } while (*pbVar3 - 0x30 < 10);
  }
  return 0;
}



/* 0013145c FUN_0013145c */

void FUN_0013145c(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 8;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* 001314fc FUN_001314fc */

void FUN_001314fc(long param_1,undefined8 *param_2)

{
  ulong uVar1;
  void *__ptr;
  size_t __size;
  long lVar2;
  size_t __n;
  void *__src;
  
  __n = *(size_t *)(param_1 + 0x18);
  if (__n != 0) {
    lVar2 = param_2[1];
    __ptr = (void *)*param_2;
    __src = *(void **)(param_1 + 0x10);
    if ((ulong)param_2[2] < lVar2 + __n) {
      __size = param_2[2] * 2;
      uVar1 = lVar2 + __n + 0x3e0;
      if (__size <= uVar1) {
        __size = uVar1;
      }
      param_2[2] = __size;
      __ptr = realloc(__ptr,__size);
      *param_2 = __ptr;
      if (__ptr == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
    }
    memcpy((void *)((long)__ptr + lVar2),__src,__n);
    param_2[1] = param_2[1] + __n;
  }
  return;
}



/* 001316d4 FUN_001316d4 */

long FUN_001316d4(long *param_1,undefined8 param_2,undefined1 *param_3)

{
  long lVar1;
  undefined8 *puVar2;
  short *psVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  psVar3 = (short *)*param_1;
  if (((ulong)(param_1[1] - (long)psVar3) < 2) || (*psVar3 != 0x7453)) {
    puVar4 = (undefined8 *)0x0;
    if ((short *)param_1[1] != psVar3) goto LAB_00131714;
  }
  else {
    pvVar5 = (void *)param_1[0x266];
    *param_1 = (long)(psVar3 + 1);
    lVar1 = *(long *)((long)pvVar5 + 8);
    puVar2 = pvVar5;
    if (lVar1 - 0xfd0U < 0xfffffffffffff00f || lVar1 == -0x21) {
      puVar2 = malloc(0x1000);
      if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar1 = 0;
      *puVar2 = pvVar5;
      puVar2[1] = 0;
      param_1[0x266] = (long)puVar2;
    }
    *(long *)((long)puVar2 + 8) = lVar1 + 0x20;
    puVar4 = (undefined8 *)((long)puVar2 + lVar1 + 0x10);
    *puVar4 = &PTR_LAB_00150e68;
    *(undefined8 *)((long)puVar2 + lVar1 + 0x28) = 3;
    *(ushort *)((long)puVar2 + lVar1 + 0x19) =
         *(ushort *)((long)puVar2 + lVar1 + 0x19) & 0xf000 | 0x540;
    *(undefined **)((long)puVar2 + lVar1 + 0x20) = &DAT_001140c3;
    *(undefined1 *)((long)puVar2 + lVar1 + 0x18) = 8;
    psVar3 = (short *)*param_1;
    if ((short *)param_1[1] != psVar3) {
LAB_00131714:
      if ((char)*psVar3 == 'S') {
        lVar1 = FUN_001322b4(param_1,param_2);
        if (lVar1 == 0) {
          return 0;
        }
        if (*(char *)(lVar1 + 8) != '\x1b') {
          if (param_3 == (undefined1 *)0x0) {
            return 0;
          }
          if (puVar4 == (undefined8 *)0x0) {
            *param_3 = 1;
            return lVar1;
          }
          return 0;
        }
        goto LAB_001317fc;
      }
    }
  }
  lVar1 = 0;
LAB_001317fc:
  lVar1 = FUN_00132590(param_1,param_2,puVar4,lVar1);
  return lVar1;
}



/* 00131844 FUN_00131844 */

undefined8 * FUN_00131844(long *param_1,ulong param_2)

{
  long *__src;
  ushort uVar1;
  long lVar2;
  char cVar3;
  undefined1 uVar4;
  long *plVar5;
  undefined8 *puVar6;
  long *plVar7;
  void *pvVar8;
  long lVar9;
  undefined8 *puVar10;
  ushort uVar11;
  long lVar12;
  char *pcVar13;
  long lVar14;
  char *pcVar15;
  long lVar16;
  long lVar17;
  size_t sVar18;
  long *plVar19;
  undefined1 auVar20 [16];
  
  pcVar13 = (char *)*param_1;
  pcVar15 = (char *)param_1[1];
  if ((pcVar13 == pcVar15) || (*pcVar13 != 'I')) {
    return (undefined8 *)0x0;
  }
  pcVar13 = pcVar13 + 1;
  *param_1 = (long)pcVar13;
  if ((param_2 & 1) != 0) {
    plVar5 = (long *)param_1[0x53];
    param_1[0x54] = (long)plVar5;
    if (plVar5 == (long *)param_1[0x55]) {
      if (plVar5 == param_1 + 0x56) {
        plVar5 = malloc(0);
        if (plVar5 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        param_1[0x53] = (long)plVar5;
      }
      else {
        plVar5 = realloc(plVar5,0);
        param_1[0x53] = (long)plVar5;
        if (plVar5 == (long *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      param_1[0x54] = (long)plVar5;
      param_1[0x55] = (long)plVar5;
    }
    param_1[0x54] = (long)(plVar5 + 1);
    *plVar5 = (long)(param_1 + 0x48);
    pcVar13 = (char *)*param_1;
    pcVar15 = (char *)param_1[1];
    param_1[0x49] = param_1[0x48];
  }
  lVar14 = param_1[2];
  lVar2 = param_1[3];
  plVar5 = param_1 + 5;
  __src = param_1 + 0x4b;
LAB_0013191c:
  if ((pcVar13 == pcVar15) || (*pcVar13 != 'E')) {
    puVar6 = (undefined8 *)FUN_0012fbc0(param_1);
    if ((param_2 & 1) == 0) {
      if (puVar6 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      plVar19 = (long *)param_1[3];
      if (plVar19 == (long *)param_1[4]) {
        plVar7 = (long *)param_1[2];
        sVar18 = (long)plVar19 - (long)plVar7;
        if (plVar7 == plVar5) {
          pvVar8 = malloc(sVar18 * 2);
          if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar19 != plVar5) {
            memcpy(pvVar8,plVar5,sVar18);
          }
          param_1[2] = (long)pvVar8;
        }
        else {
          pvVar8 = realloc(plVar7,sVar18 * 2);
          param_1[2] = (long)pvVar8;
          if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar19 = (long *)((long)pvVar8 + sVar18);
        param_1[3] = (long)plVar19;
        param_1[4] = (long)((long)pvVar8 + ((long)sVar18 >> 2) * 8);
      }
      param_1[3] = (long)(plVar19 + 1);
      goto LAB_00131bd8;
    }
    if (puVar6 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    plVar19 = (long *)param_1[3];
    if (plVar19 == (long *)param_1[4]) {
      plVar7 = (long *)param_1[2];
      sVar18 = (long)plVar19 - (long)plVar7;
      if (plVar7 == plVar5) {
        pvVar8 = malloc(sVar18 * 2);
        if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        if (plVar19 != plVar5) {
          memcpy(pvVar8,plVar5,sVar18);
        }
        param_1[2] = (long)pvVar8;
      }
      else {
        pvVar8 = realloc(plVar7,sVar18 * 2);
        param_1[2] = (long)pvVar8;
        if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      plVar19 = (long *)((long)pvVar8 + sVar18);
      param_1[3] = (long)plVar19;
      param_1[4] = (long)((long)pvVar8 + ((long)sVar18 >> 2) * 8);
    }
    cVar3 = *(char *)(puVar6 + 1);
    param_1[3] = (long)(plVar19 + 1);
    *plVar19 = (long)puVar6;
    if (cVar3 != ')') {
      if (cVar3 == '\"') {
        puVar6 = (undefined8 *)puVar6[3];
      }
      goto LAB_00131b14;
    }
    pvVar8 = (void *)param_1[0x266];
    plVar19 = (long *)puVar6[2];
    lVar9 = puVar6[3];
    lVar12 = *(long *)((long)pvVar8 + 8);
    puVar10 = pvVar8;
    if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
      puVar10 = malloc(0x1000);
      if (puVar10 == (void *)0x0) goto LAB_00131cf8;
      lVar12 = 0;
      *puVar10 = pvVar8;
      puVar10[1] = 0;
      param_1[0x266] = (long)puVar10;
    }
    *(long *)((long)puVar10 + 8) = lVar12 + 0x20;
    lVar16 = lVar9 << 3;
    puVar6 = (undefined8 *)((long)puVar10 + lVar12 + 0x10);
    *puVar6 = &PTR_LAB_00152c88;
    *(undefined1 *)((long)puVar10 + lVar12 + 0x18) = 0x28;
    uVar1 = *(ushort *)((long)puVar10 + lVar12 + 0x19) & 0xf000;
    *(long **)((long)puVar10 + lVar12 + 0x20) = plVar19;
    *(long *)((long)puVar10 + lVar12 + 0x28) = lVar9;
    uVar11 = uVar1 | 0xa80;
    *(ushort *)((long)puVar10 + lVar12 + 0x19) = uVar11;
    if (lVar9 != 0) {
      lVar17 = lVar16;
      plVar7 = plVar19;
      do {
        if ((*(ushort *)(*plVar7 + 9) & 0x300) != 0x100) goto LAB_00131aac;
        lVar17 = lVar17 + -8;
        plVar7 = plVar7 + 1;
      } while (lVar17 != 0);
    }
    uVar11 = uVar1 | 0x980;
    *(ushort *)((long)puVar10 + lVar12 + 0x19) = uVar11;
LAB_00131aac:
    if (lVar9 != 0) {
      lVar17 = lVar16;
      plVar7 = plVar19;
      do {
        if ((*(ushort *)(*plVar7 + 9) & 0xc00) != 0x400) goto joined_r0x00131ae4;
        lVar17 = lVar17 + -8;
        plVar7 = plVar7 + 1;
      } while (lVar17 != 0);
    }
    uVar11 = uVar11 & 0xf3ff | 0x400;
    *(ushort *)((long)puVar10 + lVar12 + 0x19) = uVar11;
joined_r0x00131ae4:
    do {
      if (lVar9 == 0) goto LAB_00131b08;
      if ((*(ushort *)(*plVar19 + 9) & 0xc0) != 0x40) goto LAB_00131b14;
      lVar16 = lVar16 + -8;
      plVar19 = plVar19 + 1;
      lVar9 = lVar16;
    } while( true );
  }
  lVar9 = 0;
  goto LAB_00131c60;
LAB_00131b08:
  *(ushort *)((long)puVar10 + lVar12 + 0x19) = uVar11 & 0xff7f | 0x40;
LAB_00131b14:
  plVar19 = (long *)param_1[0x49];
  if (plVar19 == (long *)param_1[0x4a]) {
    plVar7 = (long *)param_1[0x48];
    sVar18 = (long)plVar19 - (long)plVar7;
    if (plVar7 == __src) {
      pvVar8 = malloc(sVar18 * 2);
      if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar19 != __src) {
        memcpy(pvVar8,__src,sVar18);
      }
      param_1[0x48] = (long)pvVar8;
    }
    else {
      pvVar8 = realloc(plVar7,sVar18 * 2);
      param_1[0x48] = (long)pvVar8;
      if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    plVar19 = (long *)((long)pvVar8 + sVar18);
    param_1[0x49] = (long)plVar19;
    param_1[0x4a] = (long)((long)pvVar8 + ((long)sVar18 >> 2) * 8);
  }
  param_1[0x49] = (long)(plVar19 + 1);
LAB_00131bd8:
  *plVar19 = (long)puVar6;
  pcVar13 = (char *)*param_1;
  pcVar15 = (char *)param_1[1];
  if ((pcVar13 != pcVar15) && (*pcVar13 == 'Q')) {
    uVar4 = *(undefined1 *)((long)param_1 + 0x30a);
    *param_1 = (long)(pcVar13 + 1);
    *(undefined1 *)((long)param_1 + 0x30a) = 1;
                    /* try { // try from 00131c08 to 00131c0f has its CatchHandler @ 00131d0c */
    lVar9 = FUN_00132ffc(param_1);
    *(undefined1 *)((long)param_1 + 0x30a) = uVar4;
    if (lVar9 == 0) {
      return (undefined8 *)0x0;
    }
    pcVar13 = (char *)*param_1;
    if (pcVar13 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar13 != 'E') {
      return (undefined8 *)0x0;
    }
LAB_00131c60:
    *param_1 = (long)(pcVar13 + 1);
    auVar20 = FUN_00130060(param_1,lVar2 - lVar14 >> 3);
    pvVar8 = (void *)param_1[0x266];
    lVar14 = *(long *)((long)pvVar8 + 8);
    puVar6 = pvVar8;
    if (lVar14 - 0xfc0U < 0xfffffffffffff00f || lVar14 == -0x31) {
      puVar6 = malloc(0x1000);
      if (puVar6 == (void *)0x0) {
LAB_00131cf8:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar14 = 0;
      *puVar6 = pvVar8;
      puVar6[1] = 0;
      param_1[0x266] = (long)puVar6;
    }
    *(long *)((long)puVar6 + 8) = lVar14 + 0x30;
    puVar10 = (undefined8 *)((long)puVar6 + lVar14 + 0x10);
    *puVar10 = &PTR_LAB_00152cf8;
    *(undefined1 *)((long)puVar6 + lVar14 + 0x18) = 0x2b;
    *(undefined1 (*) [16])((long)puVar6 + lVar14 + 0x20) = auVar20;
    *(long *)((long)puVar6 + lVar14 + 0x30) = lVar9;
    *(ushort *)((long)puVar6 + lVar14 + 0x19) =
         *(ushort *)((long)puVar6 + lVar14 + 0x19) & 0xf000 | 0x540;
    return puVar10;
  }
  goto LAB_0013191c;
}



/* 00131d14 FUN_00131d14 */

void FUN_00131d14(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00152d68;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x2d;
  uVar3 = *param_2;
  uVar4 = *param_3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 00131dbc FUN_00131dbc */

undefined8 * FUN_00131dbc(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  undefined8 *puVar4;
  long *plVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  ulong uVar9;
  byte *pbVar10;
  byte *pbVar11;
  undefined8 *puVar12;
  size_t __n;
  ulong uVar13;
  void *pvVar14;
  long *plVar15;
  undefined8 local_48;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if ((pbVar1 != pbVar2) && (*pbVar1 == 0x54)) {
    pbVar11 = pbVar1 + 1;
    *param_1 = (long)pbVar11;
    if (pbVar11 != pbVar2) {
      if (*pbVar11 == 0x4c) {
        pbVar11 = pbVar1 + 2;
        *param_1 = (long)pbVar11;
        if (pbVar2 == pbVar11) {
          return (undefined8 *)0x0;
        }
        if (*pbVar11 - 0x3a < 0xfffffff6) {
          return (undefined8 *)0x0;
        }
        lVar7 = 0;
        pbVar3 = pbVar1 + 4;
        do {
          pbVar11 = pbVar3;
          pbVar10 = pbVar11 + -1;
          *param_1 = (long)pbVar10;
          lVar8 = (ulong)pbVar11[-2] + lVar7 * 10;
          lVar7 = lVar8 + -0x30;
          if (pbVar10 == pbVar2) break;
          pbVar3 = pbVar11 + 1;
        } while (pbVar11[-1] - 0x30 < 10);
        if (pbVar10 == pbVar2) {
          return (undefined8 *)0x0;
        }
        if (pbVar11[-1] != 0x5f) {
          return (undefined8 *)0x0;
        }
        uVar9 = lVar8 - 0x2f;
        *param_1 = (long)pbVar11;
      }
      else {
        uVar9 = 0;
      }
      if (pbVar11 != pbVar2) {
        if (*pbVar11 == 0x5f) {
          uVar13 = 0;
        }
        else {
          if (*pbVar11 - 0x3a < 0xfffffff6) {
            return (undefined8 *)0x0;
          }
          lVar7 = 0;
          pbVar3 = pbVar11;
          do {
            pbVar11 = pbVar3 + 1;
            *param_1 = (long)pbVar11;
            lVar8 = (ulong)*pbVar3 + lVar7 * 10;
            lVar7 = lVar8 + -0x30;
            if (pbVar11 == pbVar2) break;
            pbVar3 = pbVar11;
          } while (*pbVar11 - 0x30 < 10);
          if (pbVar11 == pbVar2) {
            return (undefined8 *)0x0;
          }
          if (*pbVar11 != 0x5f) {
            return (undefined8 *)0x0;
          }
          uVar13 = lVar8 - 0x2f;
        }
        *param_1 = (long)(pbVar11 + 1);
        if (*(char *)((long)param_1 + 0x30a) != '\0') {
          pvVar14 = (void *)param_1[0x266];
          lVar7 = *(long *)((long)pvVar14 + 8);
          puVar4 = pvVar14;
          if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
            puVar4 = malloc(0x1000);
            if (puVar4 == (void *)0x0) goto LAB_00132178;
            lVar7 = 0;
            *puVar4 = pvVar14;
            puVar4[1] = 0;
            param_1[0x266] = (long)puVar4;
          }
          *(long *)((long)puVar4 + 8) = lVar7 + 0x20;
          puVar12 = (undefined8 *)((long)puVar4 + lVar7 + 0x10);
          *puVar12 = &PTR_LAB_00150e68;
          *(undefined1 *)((long)puVar4 + lVar7 + 0x18) = 8;
          *(ushort *)((long)puVar4 + lVar7 + 0x19) =
               *(ushort *)((long)puVar4 + lVar7 + 0x19) & 0xf000 | 0x540;
          *(byte **)((long)puVar4 + lVar7 + 0x20) = pbVar1;
          *(long *)((long)puVar4 + lVar7 + 0x28) = (long)pbVar11 - (long)pbVar1;
          return puVar12;
        }
        if ((*(char *)((long)param_1 + 0x309) == '\0') || (uVar9 != 0)) {
          uVar6 = param_1[0x54] - param_1[0x53] >> 3;
          if ((uVar9 < uVar6) &&
             ((plVar15 = *(long **)(param_1[0x53] + uVar9 * 8), plVar15 != (long *)0x0 &&
              (uVar13 < (ulong)(plVar15[1] - *plVar15 >> 3))))) {
            return *(undefined8 **)(*plVar15 + uVar13 * 8);
          }
          if (uVar6 < uVar9) {
            return (undefined8 *)0x0;
          }
          if (param_1[0x62] != uVar9) {
            return (undefined8 *)0x0;
          }
          if (uVar9 == uVar6) {
            local_48 = 0;
            FUN_00132bf0(param_1 + 0x53,&local_48);
          }
          puVar4 = (undefined8 *)FUN_00132cc8(param_1,&DAT_0011221e);
          return puVar4;
        }
        pvVar14 = (void *)param_1[0x266];
        lVar7 = *(long *)((long)pvVar14 + 8);
        puVar4 = pvVar14;
        if (lVar7 - 0xfc0U < 0xfffffffffffff00f || lVar7 == -0x31) {
          puVar4 = malloc(0x1000);
          if (puVar4 == (void *)0x0) {
LAB_00132178:
                    /* WARNING: Subroutine does not return */
            std::terminate();
          }
          lVar7 = 0;
          *puVar4 = pvVar14;
          puVar4[1] = 0;
          param_1[0x266] = (long)puVar4;
        }
        *(long *)((long)puVar4 + 8) = lVar7 + 0x30;
        puVar12 = (undefined8 *)((long)puVar4 + lVar7 + 0x10);
        *puVar12 = &PTR_FUN_00150f48;
        *(ulong *)((long)puVar4 + lVar7 + 0x20) = uVar13;
        *(undefined8 *)((long)puVar4 + lVar7 + 0x28) = 0;
        *(undefined1 *)((long)puVar4 + lVar7 + 0x30) = 0;
        *(ushort *)((long)puVar4 + lVar7 + 0x19) =
             *(ushort *)((long)puVar4 + lVar7 + 0x19) & 0xf000 | 0xa80;
        plVar15 = (long *)param_1[0x5b];
        plVar5 = (long *)param_1[0x5c];
        *(undefined1 *)((long)puVar4 + lVar7 + 0x18) = 0x2c;
        if (plVar15 == plVar5) {
          plVar5 = (long *)param_1[0x5a];
          __n = (long)plVar15 - (long)plVar5;
          if (plVar5 == param_1 + 0x5d) {
            pvVar14 = malloc(__n * 2);
            if (pvVar14 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar15 != plVar5) {
              memmove(pvVar14,plVar5,__n);
            }
            param_1[0x5a] = (long)pvVar14;
          }
          else {
            pvVar14 = realloc(plVar5,__n * 2);
            param_1[0x5a] = (long)pvVar14;
            if (pvVar14 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar15 = (long *)((long)pvVar14 + __n);
          param_1[0x5c] = (long)((long)pvVar14 + ((long)__n >> 2) * 8);
        }
        param_1[0x5b] = (long)(plVar15 + 1);
        *plVar15 = (long)puVar12;
        return puVar12;
      }
    }
  }
  return (undefined8 *)0x0;
}



/* 00132180 FUN_00132180 */

undefined8 * FUN_00132180(long *param_1)

{
  char *pcVar1;
  char *pcVar2;
  long lVar3;
  undefined8 *puVar4;
  long lVar5;
  undefined8 *puVar6;
  void *pvVar7;
  
  pcVar2 = (char *)*param_1;
  if ((pcVar2 != (char *)param_1[1]) && (*pcVar2 == 'D')) {
    pcVar1 = pcVar2 + 1;
    *param_1 = (long)pcVar1;
    if ((pcVar1 != (char *)param_1[1]) && ((*pcVar1 == 't' || (*pcVar1 == 'T')))) {
      *param_1 = (long)(pcVar2 + 2);
      lVar3 = FUN_00132ffc();
      if (lVar3 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar2 = (char *)*param_1;
      if ((pcVar2 != (char *)param_1[1]) && (*pcVar2 == 'E')) {
        pvVar7 = (void *)param_1[0x266];
        *param_1 = (long)(pcVar2 + 1);
        lVar5 = *(long *)((long)pvVar7 + 8);
        puVar4 = pvVar7;
        if (lVar5 - 0xfb0U < 0xfffffffffffff00f || lVar5 == -0x41) {
          puVar4 = malloc(0x1000);
          if (puVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            std::terminate();
          }
          lVar5 = 0;
          *puVar4 = pvVar7;
          puVar4[1] = 0;
          param_1[0x266] = (long)puVar4;
        }
        *(long *)((long)puVar4 + 8) = lVar5 + 0x40;
        puVar6 = (undefined8 *)((long)puVar4 + lVar5 + 0x10);
        *puVar6 = &PTR_LAB_00151868;
        *(undefined1 *)((long)puVar4 + lVar5 + 0x18) = 0x3c;
        *(long *)((long)puVar4 + lVar5 + 0x30) = lVar3;
        *(char **)((long)puVar4 + lVar5 + 0x20) = "decltype";
        *(undefined8 *)((long)puVar4 + lVar5 + 0x28) = 8;
        *(undefined8 *)((long)puVar4 + lVar5 + 0x38) = 0;
        *(undefined8 *)((long)puVar4 + lVar5 + 0x40) = 0;
        *(ushort *)((long)puVar4 + lVar5 + 0x19) =
             *(ushort *)((long)puVar4 + lVar5 + 0x19) & 0xf000 | 0x540;
        return puVar6;
      }
    }
  }
  return (undefined8 *)0x0;
}



/* 001322b4 FUN_001322b4 */

undefined8 * FUN_001322b4(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  byte bVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  byte *pbVar6;
  long lVar7;
  uint uVar8;
  long lVar9;
  undefined4 uVar10;
  void *pvVar11;
  size_t __n;
  long *__src;
  long *plVar12;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if ((pbVar1 != pbVar2) && (*pbVar1 == 0x53)) {
    pbVar6 = pbVar1 + 1;
    *param_1 = (long)pbVar6;
    if (pbVar2 != pbVar6) {
      bVar3 = *pbVar6;
      uVar8 = (uint)bVar3;
      if (bVar3 < 0x61) {
        if (bVar3 == 0x5f) {
          *param_1 = (long)(pbVar1 + 2);
          if ((undefined8 *)param_1[0x25] == (undefined8 *)param_1[0x26]) {
            return (undefined8 *)0x0;
          }
          return *(undefined8 **)param_1[0x25];
        }
        if (uVar8 < 0x30) {
          return (undefined8 *)0x0;
        }
      }
      else if (uVar8 < 0x7b) {
        if (bVar3 < 0x69) {
          if (bVar3 == 0x61) {
            uVar10 = 0;
          }
          else if (bVar3 == 0x62) {
            uVar10 = 1;
          }
          else {
            if (uVar8 != 100) {
              return (undefined8 *)0x0;
            }
            uVar10 = 5;
          }
        }
        else if (bVar3 == 0x69) {
          uVar10 = 3;
        }
        else if (bVar3 == 0x6f) {
          uVar10 = 4;
        }
        else {
          if (bVar3 != 0x73) {
            return (undefined8 *)0x0;
          }
          uVar10 = 2;
        }
        pvVar11 = (void *)param_1[0x266];
        *param_1 = (long)(pbVar1 + 2);
        lVar7 = *(long *)((long)pvVar11 + 8);
        puVar4 = pvVar11;
        if (lVar7 - 0xfe0U < 0xfffffffffffff00f || lVar7 == -0x11) {
          puVar4 = malloc(0x1000);
          if (puVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            std::terminate();
          }
          lVar7 = 0;
          *puVar4 = pvVar11;
          puVar4[1] = 0;
          param_1[0x266] = (long)puVar4;
        }
        *(long *)((long)puVar4 + 8) = lVar7 + 0x10;
        puVar4 = (undefined8 *)(lVar7 + 0x10 + (long)puVar4);
        *(undefined1 *)(puVar4 + 1) = 0x30;
        *(undefined4 *)((long)puVar4 + 0xc) = uVar10;
        *(ushort *)((long)puVar4 + 9) = *(ushort *)((long)puVar4 + 9) & 0xf000 | 0x540;
        *puVar4 = &PTR_LAB_00152898;
        puVar5 = (undefined8 *)FUN_0013f4a8(param_1,puVar4);
        if (puVar5 == puVar4) {
          return puVar4;
        }
        plVar12 = (long *)param_1[0x26];
        if (plVar12 == (long *)param_1[0x27]) {
          __src = (long *)param_1[0x25];
          __n = (long)plVar12 - (long)__src;
          if (__src == param_1 + 0x28) {
            pvVar11 = malloc(__n * 2);
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar12 != __src) {
              memmove(pvVar11,__src,__n);
            }
            param_1[0x25] = (long)pvVar11;
          }
          else {
            pvVar11 = realloc(__src,__n * 2);
            param_1[0x25] = (long)pvVar11;
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar12 = (long *)((long)pvVar11 + __n);
          param_1[0x27] = (long)((long)pvVar11 + ((long)__n >> 2) * 8);
        }
        param_1[0x26] = (long)(plVar12 + 1);
        *plVar12 = (long)puVar5;
        return puVar5;
      }
      if ((uVar8 < 0x3a) || (uVar8 - 0x41 < 0x1a)) {
        lVar7 = 0;
        while( true ) {
          bVar3 = *pbVar6;
          if (bVar3 < 0x30) break;
          if (bVar3 < 0x3a) {
            lVar9 = -0x30;
          }
          else {
            if (0x19 < bVar3 - 0x41) break;
            lVar9 = -0x37;
          }
          pbVar6 = pbVar6 + 1;
          *param_1 = (long)pbVar6;
          lVar7 = (ulong)bVar3 + lVar7 * 0x24 + lVar9;
          if (pbVar6 == pbVar2) {
            return (undefined8 *)0x0;
          }
        }
        if ((pbVar6 != pbVar2) && (*pbVar6 == 0x5f)) {
          *param_1 = (long)(pbVar6 + 1);
          if (lVar7 + 1U < (ulong)(param_1[0x26] - param_1[0x25] >> 3)) {
            return *(undefined8 **)(param_1[0x25] + (lVar7 + 1U) * 8);
          }
        }
      }
    }
  }
  return (undefined8 *)0x0;
}



/* 00132590 FUN_00132590 */

undefined8 * FUN_00132590(long *param_1,undefined1 *param_2,undefined8 *param_3,long param_4)

{
  long *__src;
  char *pcVar1;
  undefined4 uVar2;
  byte bVar3;
  ulong uVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  long lVar7;
  long *__ptr;
  bool bVar8;
  byte *pbVar9;
  long lVar10;
  undefined8 *puVar11;
  long lVar12;
  byte *pbVar13;
  undefined **ppuVar14;
  undefined1 uVar15;
  byte *pbVar16;
  void *pvVar17;
  size_t __n;
  long *plVar18;
  bool bVar19;
  undefined1 auVar20 [16];
  long local_68;
  undefined8 *local_60;
  undefined1 local_58 [4];
  int local_54;
  
  local_68 = param_4;
  local_60 = param_3;
  uVar4 = FUN_00130dc4(param_1,&local_68);
  if ((uVar4 & 1) != 0) goto LAB_001325cc;
  pbVar9 = (byte *)*param_1;
  pbVar13 = (byte *)param_1[1];
  puVar5 = param_3;
  if (param_3 == (undefined8 *)0x0) {
LAB_00132608:
    bVar19 = true;
joined_r0x00132610:
    if (pbVar9 == pbVar13) goto LAB_00132774;
    if (*pbVar9 == 0x4c) {
      pbVar9 = pbVar9 + 1;
      *param_1 = (long)pbVar9;
    }
    if ((pbVar13 != pbVar9) && (bVar3 = *pbVar9, 0x30 < bVar3)) {
      if (bVar3 < 0x3a) {
        puVar6 = (undefined8 *)FUN_00131230(param_1);
      }
      else {
        if (bVar3 != 0x55) goto LAB_00132670;
        puVar6 = (undefined8 *)FUN_001397a0(param_1,param_2);
      }
      goto LAB_00132780;
    }
LAB_00132670:
    if ((1 < (ulong)((long)pbVar13 - (long)pbVar9)) && (*(short *)pbVar9 == 0x4344)) {
      lVar12 = param_1[2];
      lVar10 = param_1[3];
      *param_1 = (long)(pbVar9 + 2);
      lVar7 = FUN_00131230(param_1);
      if (lVar7 == 0) {
        return (undefined8 *)0x0;
      }
      __src = param_1 + 5;
      while( true ) {
        plVar18 = (long *)param_1[3];
        if (plVar18 == (long *)param_1[4]) {
          __ptr = (long *)param_1[2];
          __n = (long)plVar18 - (long)__ptr;
          if (__ptr == __src) {
            pvVar17 = malloc(__n * 2);
            if (pvVar17 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar18 != __src) {
              memcpy(pvVar17,__src,__n);
            }
            param_1[2] = (long)pvVar17;
          }
          else {
            pvVar17 = realloc(__ptr,__n * 2);
            param_1[2] = (long)pvVar17;
            if (pvVar17 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar18 = (long *)((long)pvVar17 + __n);
          param_1[4] = (long)((long)pvVar17 + ((long)__n >> 2) * 8);
        }
        param_1[3] = (long)(plVar18 + 1);
        *plVar18 = lVar7;
        pcVar1 = (char *)*param_1;
        if ((pcVar1 != (char *)param_1[1]) && (*pcVar1 == 'E')) break;
        lVar7 = FUN_00131230(param_1);
        if (lVar7 == 0) {
          return (undefined8 *)0x0;
        }
      }
      *param_1 = (long)(pcVar1 + 1);
      auVar20 = FUN_00130060(param_1,lVar10 - lVar12 >> 3);
      pvVar17 = (void *)param_1[0x266];
      lVar12 = *(long *)((long)pvVar17 + 8);
      puVar5 = pvVar17;
      if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
        puVar5 = malloc(0x1000);
        if (puVar5 == (void *)0x0) goto LAB_00132b44;
        lVar12 = 0;
        *puVar5 = pvVar17;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
      }
      *(long *)((long)puVar5 + 8) = lVar12 + 0x20;
      puVar6 = (undefined8 *)((long)puVar5 + lVar12 + 0x10);
      *puVar6 = &PTR_LAB_001529e8;
      *(undefined1 (*) [16])((long)puVar5 + lVar12 + 0x20) = auVar20;
      *(undefined1 *)((long)puVar5 + lVar12 + 0x18) = 0x35;
      *(ushort *)((long)puVar5 + lVar12 + 0x19) =
           *(ushort *)((long)puVar5 + lVar12 + 0x19) & 0xf000 | 0x540;
      goto LAB_00132784;
    }
    if ((pbVar13 == pbVar9) || (1 < *pbVar9 - 0x43)) goto LAB_00132774;
    if (param_3 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    if (local_68 != 0) {
      return (undefined8 *)0x0;
    }
    if (*(char *)(param_3 + 1) == '0') {
      pvVar17 = (void *)param_1[0x266];
      lVar12 = *(long *)((long)pvVar17 + 8);
      puVar5 = pvVar17;
      if (lVar12 - 0xfe0U < 0xfffffffffffff00f || lVar12 == -0x11) {
        puVar5 = malloc(0x1000);
        if (puVar5 == (void *)0x0) goto LAB_00132b44;
        lVar12 = 0;
        *puVar5 = pvVar17;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
      }
      *(long *)((long)puVar5 + 8) = lVar12 + 0x10;
      puVar5 = (undefined8 *)(lVar12 + 0x10 + (long)puVar5);
      uVar2 = *(undefined4 *)((long)param_3 + 0xc);
      *(undefined1 *)(puVar5 + 1) = 0x2f;
      *puVar5 = &PTR_LAB_00152920;
      *(undefined4 *)((long)puVar5 + 0xc) = uVar2;
      *(ushort *)((long)puVar5 + 9) = *(ushort *)((long)puVar5 + 9) & 0xf000 | 0x540;
      pbVar9 = (byte *)*param_1;
      pbVar13 = (byte *)param_1[1];
      local_60 = puVar5;
    }
    if (pbVar9 != pbVar13) {
      if (*pbVar9 == 0x43) {
        pbVar16 = pbVar9 + 1;
        *param_1 = (long)pbVar16;
        if (pbVar16 == pbVar13) {
          bVar8 = false;
          pbVar16 = pbVar13;
        }
        else if (*pbVar16 == 0x49) {
          bVar8 = true;
          *param_1 = (long)(pbVar9 + 2);
          pbVar16 = pbVar9 + 2;
        }
        else {
          bVar8 = false;
        }
        if ((pbVar13 == pbVar16) || (4 < *pbVar16 - 0x31)) goto LAB_001325cc;
        local_54 = *pbVar16 - 0x30;
        *param_1 = (long)(pbVar16 + 1);
        if (param_2 != (undefined1 *)0x0) {
          *param_2 = 1;
        }
        if ((bVar8) && (lVar12 = FUN_0012f48c(param_1,param_2), lVar12 == 0)) {
          puVar6 = (undefined8 *)0x0;
          param_3 = puVar5;
          goto LAB_00132784;
        }
        local_58[0] = 0;
      }
      else {
        if ((ulong)((long)pbVar13 - (long)pbVar9) < 2) {
          return (undefined8 *)0x0;
        }
        if (*pbVar9 != 0x44) {
          return (undefined8 *)0x0;
        }
        bVar3 = pbVar9[1];
        if (0x35 < bVar3) {
          return (undefined8 *)0x0;
        }
        if ((1L << ((ulong)bVar3 & 0x3f) & 0x37000000000000U) == 0) {
          return (undefined8 *)0x0;
        }
        local_54 = bVar3 - 0x30;
        *param_1 = (long)(pbVar9 + 2);
        if (param_2 != (undefined1 *)0x0) {
          *param_2 = 1;
        }
        local_58[0] = 1;
      }
      puVar6 = (undefined8 *)FUN_0013fd84(param_1,&local_60,local_58,&local_54);
      goto LAB_00132780;
    }
LAB_001325cc:
    puVar5 = (undefined8 *)0x0;
  }
  else {
    if (pbVar9 != pbVar13) {
      if (*pbVar9 != 0x46) goto LAB_00132608;
      bVar19 = false;
      pbVar9 = pbVar9 + 1;
      *param_1 = (long)pbVar9;
      goto joined_r0x00132610;
    }
    bVar19 = true;
LAB_00132774:
    puVar6 = (undefined8 *)FUN_0013eddc(param_1,param_2);
LAB_00132780:
    param_3 = puVar5;
LAB_00132784:
    lVar12 = local_68;
    if ((puVar6 == (undefined8 *)0x0) || (local_68 == 0)) {
      if (puVar6 == (undefined8 *)0x0) goto LAB_001325cc;
    }
    else {
      pvVar17 = (void *)param_1[0x266];
      lVar10 = *(long *)((long)pvVar17 + 8);
      puVar5 = pvVar17;
      if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
        puVar5 = malloc(0x1000);
        if (puVar5 == (void *)0x0) goto LAB_00132b44;
        lVar10 = 0;
        *puVar5 = pvVar17;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
      }
      *(long *)((long)puVar5 + 8) = lVar10 + 0x20;
      puVar11 = (undefined8 *)((long)puVar5 + lVar10 + 0x10);
      *puVar11 = &PTR_LAB_00152ac8;
      *(long *)((long)puVar5 + lVar10 + 0x20) = lVar12;
      *(undefined8 **)((long)puVar5 + lVar10 + 0x28) = puVar6;
      *(undefined1 *)((long)puVar5 + lVar10 + 0x18) = 0x1c;
      *(ushort *)((long)puVar5 + lVar10 + 0x19) =
           *(ushort *)((long)puVar5 + lVar10 + 0x19) & 0xf000 | 0x540;
      puVar6 = puVar11;
    }
    puVar6 = (undefined8 *)FUN_0013f4a8(param_1,puVar6);
    if (puVar6 == (undefined8 *)0x0) {
      bVar19 = true;
    }
    if (bVar19) {
      if (param_3 == (undefined8 *)0x0) {
        return puVar6;
      }
      if (puVar6 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      pvVar17 = (void *)param_1[0x266];
      lVar12 = *(long *)((long)pvVar17 + 8);
      puVar5 = pvVar17;
      if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
        puVar5 = malloc(0x1000);
        if (puVar5 == (void *)0x0) {
LAB_00132b44:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar12 = 0;
        *puVar5 = pvVar17;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
      }
      lVar10 = (long)puVar5 + lVar12;
      uVar15 = 0x18;
      *(long *)((long)puVar5 + 8) = lVar12 + 0x20;
      ppuVar14 = &PTR_LAB_00152ba8;
    }
    else {
      pvVar17 = (void *)param_1[0x266];
      lVar12 = *(long *)((long)pvVar17 + 8);
      puVar5 = pvVar17;
      if (lVar12 - 0xfd0U < 0xfffffffffffff00f || lVar12 == -0x21) {
        puVar5 = malloc(0x1000);
        if (puVar5 == (void *)0x0) goto LAB_00132b44;
        lVar12 = 0;
        *puVar5 = pvVar17;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
      }
      lVar10 = (long)puVar5 + lVar12;
      uVar15 = 0x19;
      *(long *)((long)puVar5 + 8) = lVar12 + 0x20;
      ppuVar14 = &PTR_LAB_00152b38;
    }
    puVar5 = (undefined8 *)(lVar10 + 0x10);
    *puVar5 = ppuVar14;
    *(undefined8 **)(lVar10 + 0x20) = param_3;
    *(undefined8 **)(lVar10 + 0x28) = puVar6;
    *(undefined1 *)(lVar10 + 0x18) = uVar15;
    *(ushort *)(lVar10 + 0x19) = *(ushort *)(lVar10 + 0x19) & 0xf000 | 0x540;
  }
  return puVar5;
}



/* 00132b50 FUN_00132b50 */

void FUN_00132b50(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 8;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* 00132bf0 FUN_00132bf0 */

void FUN_00132bf0(undefined8 *param_1,undefined8 *param_2)

{
  void *__dest;
  undefined8 uVar1;
  size_t __n;
  undefined8 *__src;
  undefined8 *puVar2;
  
  puVar2 = (undefined8 *)param_1[1];
  if (puVar2 == (undefined8 *)param_1[2]) {
    __src = (undefined8 *)*param_1;
    __n = (long)puVar2 - (long)__src;
    if (__src == param_1 + 3) {
      __dest = malloc(__n * 2);
      if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (puVar2 != __src) {
        memmove(__dest,__src,__n);
      }
      *param_1 = __dest;
    }
    else {
      __dest = realloc(__src,__n * 2);
      *param_1 = __dest;
      if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    puVar2 = (undefined8 *)((long)__dest + __n);
    param_1[1] = puVar2;
    param_1[2] = (void *)((long)__dest + ((long)__n >> 2) * 8);
  }
  uVar1 = *param_2;
  param_1[1] = puVar2 + 1;
  *puVar2 = uVar1;
  return;
}



/* 00132cc8 FUN_00132cc8 */

undefined8 * FUN_00132cc8(long param_1,char *param_2)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x20;
  sVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 8;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 00132d74 FUN_00132d74 */

byte FUN_00132d74(long param_1)

{
  byte bVar1;
  undefined8 *puVar2;
  
  if ((*(byte *)(param_1 + 0x20) & 1) == 0) {
    puVar2 = *(undefined8 **)(param_1 + 0x18);
    *(undefined1 *)(param_1 + 0x20) = 1;
    if ((*(byte *)((long)puVar2 + 9) & 0xc0) == 0x80) {
                    /* try { // try from 00132dbc to 00132dc3 has its CatchHandler @ 00132df0 */
      bVar1 = (**(code **)*puVar2)(puVar2);
    }
    else {
      bVar1 = *(byte *)((long)puVar2 + 9) < 0x40;
    }
    *(undefined1 *)(param_1 + 0x20) = 0;
  }
  else {
    bVar1 = 0;
  }
  return bVar1 & 1;
}



/* 00132ffc FUN_00132ffc */

undefined8 * FUN_00132ffc(long *param_1)

{
  long lVar1;
  byte bVar2;
  char cVar3;
  short sVar4;
  bool bVar5;
  bool bVar6;
  undefined8 *puVar7;
  size_t sVar8;
  long lVar9;
  long *plVar10;
  void *pvVar11;
  long lVar12;
  long lVar13;
  long lVar14;
  undefined8 *puVar15;
  long **pplVar16;
  ushort uVar17;
  int iVar18;
  byte *pbVar19;
  ushort uVar20;
  byte *pbVar21;
  ulong uVar22;
  ulong uVar23;
  ulong uVar24;
  ulong uVar25;
  long *plVar26;
  char *pcVar27;
  byte *pbVar28;
  undefined1 uVar29;
  long *plVar30;
  size_t sVar31;
  undefined1 auVar32 [16];
  byte local_9c [4];
  undefined1 local_98 [16];
  long *local_88;
  size_t sStack_80;
  long local_78;
  undefined1 local_70 [16];
  undefined1 local_48 [4];
  int local_44;
  
  pbVar19 = (byte *)*param_1;
  pbVar28 = (byte *)param_1[1];
  uVar22 = (long)pbVar28 - (long)pbVar19;
  if (uVar22 < 2) goto LAB_00133030;
  sVar4 = *(short *)pbVar19;
  if (sVar4 == 0x7367) {
    pbVar19 = pbVar19 + 2;
    uVar29 = 1;
    uVar22 = (long)pbVar28 - (long)pbVar19;
    *param_1 = (long)pbVar19;
    local_48[0] = 1;
    if (uVar22 < 2) goto LAB_00133030;
  }
  else {
    uVar29 = 0;
    local_48[0] = 0;
  }
  uVar23 = 0;
  uVar24 = 0x3d;
  pbVar21 = pbVar19 + 1;
  bVar2 = *pbVar19;
  do {
    uVar25 = uVar23 + uVar24 >> 1;
    if ((byte)(&UNK_00150fa8)[uVar25 * 0x10] < bVar2) {
      uVar23 = uVar25 + 1;
    }
    else if ((&UNK_00150fa8)[uVar25 * 0x10] == bVar2) {
      if ((byte)(&UNK_00150fa9)[uVar25 * 0x10] < *pbVar21) {
        uVar23 = uVar25 + 1;
        uVar25 = uVar24;
      }
      uVar24 = uVar25;
    }
    else {
      uVar24 = uVar25;
    }
  } while (uVar24 != uVar23);
  lVar14 = uVar23 * 0x10;
  if (((&UNK_00150fa8)[lVar14] != bVar2) || ((&UNK_00150fa9)[lVar14] != *pbVar21)) {
    if (bVar2 == 0x66) {
      if ((*pbVar21 == 0x70) ||
         (((uVar22 != 2 && (*pbVar21 == 0x4c)) && (0xfffffff5 < pbVar19[2] - 0x3a)))) {
        puVar7 = (undefined8 *)FUN_00135350(param_1);
        return puVar7;
      }
      if ((pbVar19 != pbVar28) && (*param_1 = (long)pbVar21, pbVar28 != pbVar21)) {
        bVar2 = *pbVar21;
        if (bVar2 < 0x6c) {
          if (bVar2 == 0x4c) {
            bVar6 = true;
            bVar5 = true;
          }
          else {
            if (bVar2 != 0x52) {
              return (undefined8 *)0x0;
            }
            bVar6 = false;
            bVar5 = true;
          }
        }
        else if (bVar2 == 0x6c) {
          bVar5 = false;
          bVar6 = true;
        }
        else {
          if (bVar2 != 0x72) {
            return (undefined8 *)0x0;
          }
          bVar6 = false;
          bVar5 = false;
        }
        *param_1 = (long)(pbVar19 + 2);
        if (1 < (ulong)((long)pbVar28 - (long)(pbVar19 + 2))) {
          bVar2 = pbVar19[2];
          uVar22 = 0;
          uVar23 = 0x3d;
          do {
            uVar24 = uVar22 + uVar23 >> 1;
            if ((byte)(&UNK_00150fa8)[uVar24 * 0x10] < bVar2) {
              uVar22 = uVar24 + 1;
            }
            else if ((&UNK_00150fa8)[uVar24 * 0x10] == bVar2) {
              if ((byte)(&UNK_00150fa9)[uVar24 * 0x10] < pbVar19[3]) {
                uVar22 = uVar24 + 1;
                uVar24 = uVar23;
              }
              uVar23 = uVar24;
            }
            else {
              uVar23 = uVar24;
            }
          } while (uVar23 != uVar22);
          lVar14 = uVar22 * 0x10;
          if (((&UNK_00150fa8)[lVar14] == bVar2) && ((&UNK_00150fa9)[lVar14] == pbVar19[3])) {
            cVar3 = (&UNK_00150faa)[lVar14];
            *param_1 = (long)(pbVar19 + 4);
            if ((cVar3 == '\x02') ||
               ((cVar3 == '\x04' &&
                (pcVar27 = *(char **)(&UNK_00150fb0 + lVar14), sVar8 = strlen(pcVar27),
                pcVar27[sVar8 - 1] == '*')))) {
              lVar12 = FUN_00132ffc(param_1);
              if (lVar12 == 0) {
                return (undefined8 *)0x0;
              }
              if (bVar5) {
                lVar13 = FUN_00132ffc(param_1);
                if (lVar13 == 0) {
                  return (undefined8 *)0x0;
                }
                lVar1 = lVar13;
                lVar9 = lVar12;
                if (!bVar6) {
                  lVar1 = lVar12;
                  lVar9 = lVar13;
                }
                lVar12 = lVar1;
              }
              else {
                lVar9 = 0;
              }
              plVar26 = *(long **)(&UNK_00150fb0 + lVar14);
              sVar8 = strlen((char *)plVar26);
              if ((sVar8 < 8) || (*plVar26 != 0x726f74617265706f)) goto LAB_00134334;
              lVar14 = sVar8 - 8;
              plVar30 = plVar26 + 1;
              if ((lVar14 != 0) && ((char)*plVar30 == ' ')) {
                plVar30 = (long *)((long)plVar26 + 9);
                lVar14 = sVar8 - 9;
              }
              pvVar11 = (void *)param_1[0x266];
              lVar13 = *(long *)((long)pvVar11 + 8);
              puVar7 = pvVar11;
              if (lVar13 - 0xfb0U < 0xfffffffffffff00f || lVar13 == -0x41) {
                puVar7 = malloc(0x1000);
                if (puVar7 == (void *)0x0) goto LAB_00134374;
                lVar13 = 0;
                *puVar7 = pvVar11;
                puVar7[1] = 0;
                param_1[0x266] = (long)puVar7;
              }
              *(long *)((long)puVar7 + 8) = lVar13 + 0x40;
              puVar15 = (undefined8 *)((long)puVar7 + lVar13 + 0x10);
              *puVar15 = &PTR_LAB_00152048;
              *(undefined1 *)((long)puVar7 + lVar13 + 0x18) = 0x47;
              *(long *)((long)puVar7 + lVar13 + 0x20) = lVar12;
              *(long *)((long)puVar7 + lVar13 + 0x28) = lVar9;
              *(long **)((long)puVar7 + lVar13 + 0x30) = plVar30;
              *(long *)((long)puVar7 + lVar13 + 0x38) = lVar14;
              *(ushort *)((long)puVar7 + lVar13 + 0x19) =
                   *(ushort *)((long)puVar7 + lVar13 + 0x19) & 0xf000 | 0x540;
              *(bool *)((long)puVar7 + lVar13 + 0x40) = bVar6;
              return puVar15;
            }
          }
        }
      }
      goto LAB_00133030;
    }
    if (bVar2 == 0x54) {
      puVar7 = (undefined8 *)FUN_00131dbc(param_1);
      return puVar7;
    }
    if (bVar2 == 0x4c) {
      puVar7 = (undefined8 *)FUN_001349d0(param_1);
      return puVar7;
    }
    if (*(short *)pbVar19 == 0x6c69) {
      lVar14 = param_1[2];
      lVar12 = param_1[3];
      pbVar19 = pbVar19 + 2;
      plVar26 = param_1 + 5;
      *param_1 = (long)pbVar19;
      while ((pbVar19 == pbVar28 || (*pbVar19 != 0x45))) {
        lVar9 = FUN_0013570c(param_1);
        if (lVar9 == 0) {
          return (undefined8 *)0x0;
        }
        plVar30 = (long *)param_1[3];
        if (plVar30 == (long *)param_1[4]) {
          plVar10 = (long *)param_1[2];
          sVar8 = (long)plVar30 - (long)plVar10;
          if (plVar10 == plVar26) {
            pvVar11 = malloc(sVar8 * 2);
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar30 != plVar26) {
              memcpy(pvVar11,plVar26,sVar8);
            }
            param_1[2] = (long)pvVar11;
          }
          else {
            pvVar11 = realloc(plVar10,sVar8 * 2);
            param_1[2] = (long)pvVar11;
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar30 = (long *)((long)pvVar11 + sVar8);
          param_1[3] = (long)plVar30;
          param_1[4] = (long)((long)pvVar11 + ((long)sVar8 >> 2) * 8);
        }
        param_1[3] = (long)(plVar30 + 1);
        *plVar30 = lVar9;
        pbVar28 = (byte *)param_1[1];
        pbVar19 = (byte *)*param_1;
      }
      *param_1 = (long)(pbVar19 + 1);
      local_70 = FUN_00130060(param_1,lVar12 - lVar14 >> 3);
      puVar7 = (undefined8 *)FUN_00135974(param_1,local_70);
      return puVar7;
    }
    uVar22 = (long)pbVar28 - (long)pbVar19;
    if (1 < uVar22) {
      if (*(short *)pbVar19 == 0x636d) {
        *param_1 = (long)(pbVar19 + 2);
        puVar7 = (undefined8 *)FUN_00135a18(param_1);
        return puVar7;
      }
      if (*(short *)pbVar19 == 0x786e) {
        *param_1 = (long)(pbVar19 + 2);
        local_70._0_8_ = FUN_00132ffc(param_1);
        if (local_70._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
        local_88 = (long *)CONCAT44(local_88._4_4_,2);
        puVar7 = (undefined8 *)FUN_00135b80(param_1,local_70,&local_88);
        return puVar7;
      }
    }
    if (((pbVar28 == pbVar19) || (uVar22 < 2)) || (bVar2 != 0x72)) {
      if (1 < uVar22) goto LAB_00133494;
    }
    else {
      if ((*pbVar21 | 0x20) == 0x71) {
        puVar7 = (undefined8 *)FUN_00135c40(param_1);
        return puVar7;
      }
LAB_00133494:
      if (*(short *)pbVar19 == 0x6f73) {
        *param_1 = (long)(pbVar19 + 2);
        puVar7 = (undefined8 *)FUN_00136110(param_1);
        return puVar7;
      }
    }
    uVar22 = FUN_0012d398(param_1,&DAT_00113ad8,2);
    if ((uVar22 & 1) != 0) {
      local_70._0_8_ = FUN_00132ffc(param_1);
      if (local_70._0_8_ == 0) {
        return (undefined8 *)0x0;
      }
      puVar7 = (undefined8 *)FUN_00136464(param_1,local_70);
      return puVar7;
    }
    uVar22 = FUN_0012d398(param_1,&DAT_00112309,2);
    if ((uVar22 & 1) != 0) {
      if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'T')) {
        local_70._0_8_ = FUN_00131dbc(param_1);
        if (local_70._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
        puVar7 = (undefined8 *)FUN_00136504(param_1,local_70);
        return puVar7;
      }
      local_70._0_8_ = FUN_00135350(param_1);
      if (local_70._0_8_ == 0) {
        return (undefined8 *)0x0;
      }
LAB_00134048:
      puVar7 = (undefined8 *)FUN_001365a4(param_1,local_70);
      return puVar7;
    }
    uVar22 = FUN_0012d398(param_1,&DAT_001128fb,2);
    if ((uVar22 & 1) != 0) {
      lVar14 = param_1[2];
      lVar12 = param_1[3];
      plVar26 = param_1 + 5;
      while ((pcVar27 = (char *)*param_1, pcVar27 == (char *)param_1[1] || (*pcVar27 != 'E'))) {
        lVar9 = FUN_0012fbc0(param_1);
        if (lVar9 == 0) {
          return (undefined8 *)0x0;
        }
        plVar30 = (long *)param_1[3];
        if (plVar30 == (long *)param_1[4]) {
          plVar10 = (long *)param_1[2];
          sVar8 = (long)plVar30 - (long)plVar10;
          if (plVar10 == plVar26) {
            pvVar11 = malloc(sVar8 * 2);
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar30 != plVar26) {
              memcpy(pvVar11,plVar26,sVar8);
            }
            param_1[2] = (long)pvVar11;
          }
          else {
            pvVar11 = realloc(plVar10,sVar8 * 2);
            param_1[2] = (long)pvVar11;
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar30 = (long *)((long)pvVar11 + sVar8);
          param_1[3] = (long)plVar30;
          param_1[4] = (long)((long)pvVar11 + ((long)sVar8 >> 2) * 8);
        }
        param_1[3] = (long)(plVar30 + 1);
        *plVar30 = lVar9;
      }
      *param_1 = (long)(pcVar27 + 1);
      local_70 = FUN_00130060(param_1,lVar12 - lVar14 >> 3);
      lVar14 = FUN_00136658(param_1,local_70);
      local_70._0_8_ = lVar14;
      goto LAB_00134048;
    }
    uVar22 = FUN_0012d398(param_1,&DAT_0011460a,2);
    if ((uVar22 & 1) != 0) {
      local_88 = (long *)FUN_0012df4c(param_1);
      if (local_88 == (long *)0x0) {
        return (undefined8 *)0x0;
      }
      lVar14 = param_1[2];
      lVar12 = param_1[3];
      while ((pcVar27 = (char *)*param_1, pcVar27 == (char *)param_1[1] || (*pcVar27 != 'E'))) {
        local_70._0_8_ = FUN_0013570c(param_1);
        if (local_70._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
        FUN_0012fee8(param_1 + 2,local_70);
      }
      *param_1 = (long)(pcVar27 + 1);
      local_70 = FUN_00130060(param_1,lVar12 - lVar14 >> 3);
      puVar7 = (undefined8 *)FUN_001366f4(param_1,&local_88,local_70);
      return puVar7;
    }
    uVar22 = FUN_0012d398(param_1,&DAT_001141d2,2);
    if ((uVar22 & 1) != 0) {
      puVar7 = (undefined8 *)FUN_001367a0(param_1,"throw");
      return puVar7;
    }
    uVar22 = FUN_0012d398(param_1,&DAT_00114613,2);
    if ((uVar22 & 1) != 0) {
      local_70._0_8_ = FUN_00132ffc(param_1);
      if (local_70._0_8_ == 0) {
        return (undefined8 *)0x0;
      }
      puVar7 = (undefined8 *)FUN_0013684c(param_1,local_70);
      return puVar7;
    }
    pcVar27 = (char *)*param_1;
    if ((pcVar27 == (char *)param_1[1]) || (*pcVar27 != 'u')) {
      puVar7 = (undefined8 *)FUN_001368ec(param_1,sVar4 == 0x7367);
      return puVar7;
    }
    *param_1 = (long)(pcVar27 + 1);
    local_88 = (long *)FUN_00131230(param_1);
    if (local_88 == (long *)0x0) {
      return (undefined8 *)0x0;
    }
    auVar32 = (**(code **)(*local_88 + 0x30))();
    if (((auVar32._8_8_ == 8) && (*auVar32._0_8_ == 0x666f646975755f5f)) &&
       (pcVar27 = (char *)*param_1, pcVar27 != (char *)param_1[1])) {
      if (*pcVar27 == 'z') {
        *param_1 = (long)(pcVar27 + 1);
        local_98._0_8_ = FUN_00132ffc(param_1);
      }
      else {
        if (*pcVar27 != 't') goto LAB_00134140;
        *param_1 = (long)(pcVar27 + 1);
        local_98._0_8_ = FUN_0012df4c(param_1);
      }
      if ((long *)local_98._0_8_ == (long *)0x0) {
        return (undefined8 *)0x0;
      }
      lVar14 = param_1[3] - param_1[2];
      FUN_0012fee8(param_1 + 2,local_98);
    }
    else {
LAB_00134140:
      lVar14 = param_1[3] - param_1[2];
      while( true ) {
        pcVar27 = (char *)*param_1;
        if ((pcVar27 != (char *)param_1[1]) && (*pcVar27 == 'E')) break;
        local_70._0_8_ = FUN_0012fbc0(param_1);
        if (local_70._0_8_ == 0) {
          return (undefined8 *)0x0;
        }
        FUN_0012fee8(param_1 + 2,local_70);
      }
      *param_1 = (long)(pcVar27 + 1);
    }
    local_70 = FUN_00130060(param_1,lVar14 >> 3);
    iVar18 = 1;
    pplVar16 = &local_88;
LAB_00133f64:
    local_78 = CONCAT44(local_78._4_4_,iVar18);
    puVar7 = (undefined8 *)FUN_001346c0(param_1,pplVar16,local_70,&local_78);
    return puVar7;
  }
  plVar26 = *(long **)(&UNK_00150fb0 + lVar14);
  pbVar21 = pbVar19 + 2;
  *param_1 = (long)pbVar21;
  sVar8 = strlen((char *)plVar26);
  if ((byte)(&UNK_00150faa)[lVar14] < 0xb) {
    if ((sVar8 < 8) || (*plVar26 != 0x726f74617265706f)) {
LAB_00134334:
                    /* WARNING: Subroutine does not return */
      FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0xb49,
                   "operator name does not start with \'operator\'");
    }
    sVar31 = sVar8 - 8;
    plVar30 = plVar26 + 1;
    if (sVar31 != 0) {
      if ((char)*plVar30 == ' ') {
        plVar30 = (long *)((long)plVar26 + 9);
        sVar31 = sVar8 - 9;
      }
    }
  }
  else {
    plVar30 = plVar26;
    sVar31 = sVar8;
  }
  puVar7 = (undefined8 *)0x0;
  local_88 = plVar30;
  sStack_80 = sVar31;
  local_70._0_8_ = plVar30;
  local_70._8_8_ = sVar31;
  switch((&UNK_00150faa)[lVar14]) {
  case 0:
    bVar2 = (&UNK_00150fab)[lVar14];
    lVar14 = FUN_00132ffc(param_1);
    if (lVar14 == 0) {
      return (undefined8 *)0x0;
    }
    pvVar11 = (void *)param_1[0x266];
    lVar12 = *(long *)((long)pvVar11 + 8);
    puVar15 = pvVar11;
    if (lVar12 - 0xfc0U < 0xfffffffffffff00f || lVar12 == -0x31) {
      puVar15 = malloc(0x1000);
      if (puVar15 == (void *)0x0) {
LAB_00134374:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar12 = 0;
      *puVar15 = pvVar11;
      puVar15[1] = 0;
      param_1[0x266] = (long)puVar15;
    }
    *(long *)((long)puVar15 + 8) = lVar12 + 0x30;
    puVar7 = (undefined8 *)((long)puVar15 + lVar12 + 0x10);
    *puVar7 = &PTR_LAB_00151408;
    *(undefined1 *)((long)puVar15 + lVar12 + 0x18) = 0x42;
    uVar20 = bVar2 >> 1 | 0x540;
    *(long **)((long)puVar15 + lVar12 + 0x20) = plVar30;
    *(size_t *)((long)puVar15 + lVar12 + 0x28) = sVar31;
    uVar17 = *(ushort *)((long)puVar15 + lVar12 + 0x19) & 0xf000;
    goto LAB_00133bf0;
  case 1:
    if ((pbVar21 == pbVar28) || (*pbVar21 != 0x5f)) {
      local_70._0_8_ = FUN_00132ffc(param_1);
      puVar7 = (undefined8 *)0x0;
      if (local_70._0_8_ != 0) {
        local_98._0_4_ = (int)(char)(&UNK_00150fab)[lVar14] >> 1;
        puVar7 = (undefined8 *)FUN_0013438c(param_1,local_70,&local_88,local_98);
      }
    }
    else {
      cVar3 = (&UNK_00150fab)[lVar14];
      *param_1 = (long)(pbVar19 + 3);
      local_78 = CONCAT44(local_78._4_4_,(int)cVar3 >> 1);
      local_98._0_8_ = FUN_00132ffc(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        puVar7 = (undefined8 *)FUN_00137540(param_1,local_70,local_98,&local_78);
      }
    }
    break;
  case 2:
    local_44 = (int)(char)(&UNK_00150fab)[lVar14] >> 1;
    local_98._0_8_ = FUN_00132ffc(param_1);
    puVar7 = (undefined8 *)0x0;
    if ((long *)local_98._0_8_ != (long *)0x0) {
      local_78 = FUN_00132ffc(param_1);
      puVar7 = (undefined8 *)0x0;
      if (local_78 != 0) {
        puVar7 = (undefined8 *)FUN_00136f60(param_1,local_98,local_70,&local_78,&local_44);
      }
    }
    break;
  case 3:
    local_70._0_8_ = FUN_00132ffc(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00132ffc(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_00150fab)[lVar14] >> 1);
        puVar7 = (undefined8 *)FUN_0013444c(param_1,local_70,local_98,&local_78);
      }
    }
    break;
  case 4:
    local_70._0_8_ = FUN_00132ffc(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00132ffc(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_00150fab)[lVar14] >> 1);
        puVar7 = (undefined8 *)FUN_00134508(param_1,local_70,&local_88,local_98,&local_78);
      }
    }
    break;
  case 5:
    lVar12 = param_1[2];
    lVar9 = param_1[3];
    plVar26 = param_1 + 5;
    while ((pbVar21 == pbVar28 || (*pbVar21 != 0x5f))) {
      lVar13 = FUN_00132ffc(param_1);
      if (lVar13 == 0) {
        return (undefined8 *)0x0;
      }
      plVar30 = (long *)param_1[3];
      if (plVar30 == (long *)param_1[4]) {
        plVar10 = (long *)param_1[2];
        sVar8 = (long)plVar30 - (long)plVar10;
        if (plVar10 == plVar26) {
          pvVar11 = malloc(sVar8 * 2);
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar30 != plVar26) {
            memcpy(pvVar11,plVar26,sVar8);
          }
          param_1[2] = (long)pvVar11;
        }
        else {
          pvVar11 = realloc(plVar10,sVar8 * 2);
          param_1[2] = (long)pvVar11;
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar30 = (long *)((long)pvVar11 + sVar8);
        param_1[3] = (long)plVar30;
        param_1[4] = (long)((long)pvVar11 + ((long)sVar8 >> 2) * 8);
      }
      param_1[3] = (long)(plVar30 + 1);
      *plVar30 = lVar13;
      pbVar28 = (byte *)param_1[1];
      pbVar21 = (byte *)*param_1;
    }
    *param_1 = (long)(pbVar21 + 1);
    local_70 = FUN_00130060(param_1,lVar9 - lVar12 >> 3);
    local_78 = FUN_0012df4c(param_1);
    if (local_78 == 0) {
      return (undefined8 *)0x0;
    }
    uVar22 = FUN_0012d398(param_1,&DAT_001137d7,2);
    lVar12 = param_1[2];
    lVar9 = param_1[3];
    while( true ) {
      pcVar27 = (char *)*param_1;
      if ((pcVar27 != (char *)param_1[1]) && (*pcVar27 == 'E')) {
        *param_1 = (long)(pcVar27 + 1);
        local_98 = FUN_00130060(param_1,lVar9 - lVar12 >> 3);
        local_9c[0] = (&UNK_00150fab)[lVar14] & 1;
        local_44 = (int)(char)(&UNK_00150fab)[lVar14] >> 1;
        puVar7 = (undefined8 *)
                 FUN_001345d4(param_1,local_70,&local_78,local_98,local_48,local_9c,&local_44);
        return puVar7;
      }
      if ((uVar22 & 1) == 0) break;
      lVar13 = FUN_00132ffc(param_1);
      if (lVar13 == 0) {
        return (undefined8 *)0x0;
      }
      plVar30 = (long *)param_1[3];
      if (plVar30 == (long *)param_1[4]) {
        plVar10 = (long *)param_1[2];
        sVar8 = (long)plVar30 - (long)plVar10;
        if (plVar10 == plVar26) {
          pvVar11 = malloc(sVar8 * 2);
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar30 != plVar26) {
            memcpy(pvVar11,plVar26,sVar8);
          }
          param_1[2] = (long)pvVar11;
        }
        else {
          pvVar11 = realloc(plVar10,sVar8 * 2);
          param_1[2] = (long)pvVar11;
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar30 = (long *)((long)pvVar11 + sVar8);
        param_1[3] = (long)plVar30;
        param_1[4] = (long)((long)pvVar11 + ((long)sVar8 >> 2) * 8);
      }
      param_1[3] = (long)(plVar30 + 1);
      *plVar30 = lVar13;
    }
    goto LAB_00133030;
  case 6:
    lVar12 = FUN_00132ffc(param_1);
    puVar7 = (undefined8 *)0x0;
    if (lVar12 != 0) {
      pvVar11 = (void *)param_1[0x266];
      bVar2 = (&UNK_00150fab)[lVar14];
      lVar14 = *(long *)((long)pvVar11 + 8);
      puVar15 = pvVar11;
      if (lVar14 - 0xfd0U < 0xfffffffffffff00f || lVar14 == -0x21) {
        puVar15 = malloc(0x1000);
        if (puVar15 == (void *)0x0) goto LAB_00134374;
        lVar14 = 0;
        *puVar15 = pvVar11;
        puVar15[1] = 0;
        param_1[0x266] = (long)puVar15;
      }
      *(long *)((long)puVar15 + 8) = lVar14 + 0x20;
      puVar7 = (undefined8 *)((long)puVar15 + lVar14 + 0x10);
      *puVar7 = &PTR_LAB_00151638;
      *(undefined1 *)((long)puVar15 + lVar14 + 0x18) = 0x41;
      *(long *)((long)puVar15 + lVar14 + 0x20) = lVar12;
      *(undefined1 *)((long)puVar15 + lVar14 + 0x28) = uVar29;
      *(ushort *)((long)puVar15 + lVar14 + 0x19) =
           *(ushort *)((long)puVar15 + lVar14 + 0x19) & 0xf000 | bVar2 >> 1 | 0x540;
      *(byte *)((long)puVar15 + lVar14 + 0x29) = bVar2 & 1;
    }
    break;
  case 7:
    local_98._0_8_ = FUN_00132ffc(param_1);
    puVar7 = (undefined8 *)0x0;
    if ((long *)local_98._0_8_ != (long *)0x0) {
      lVar12 = param_1[2];
      lVar9 = param_1[3];
      plVar26 = param_1 + 5;
      while( true ) {
        pcVar27 = (char *)*param_1;
        if ((pcVar27 != (char *)param_1[1]) && (*pcVar27 == 'E')) {
          *param_1 = (long)(pcVar27 + 1);
          local_70 = FUN_00130060(param_1,lVar9 - lVar12 >> 3);
          pplVar16 = (long **)local_98;
          iVar18 = (int)(char)(&UNK_00150fab)[lVar14] >> 1;
          goto LAB_00133f64;
        }
        lVar13 = FUN_00132ffc(param_1);
        puVar7 = (undefined8 *)0x0;
        if (lVar13 == 0) break;
        plVar30 = (long *)param_1[3];
        if (plVar30 == (long *)param_1[4]) {
          plVar10 = (long *)param_1[2];
          sVar8 = (long)plVar30 - (long)plVar10;
          if (plVar10 == plVar26) {
            pvVar11 = malloc(sVar8 * 2);
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar30 != plVar26) {
              memcpy(pvVar11,plVar26,sVar8);
            }
            param_1[2] = (long)pvVar11;
          }
          else {
            pvVar11 = realloc(plVar10,sVar8 * 2);
            param_1[2] = (long)pvVar11;
            if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar30 = (long *)((long)pvVar11 + sVar8);
          param_1[3] = (long)plVar30;
          param_1[4] = (long)((long)pvVar11 + ((long)sVar8 >> 2) * 8);
        }
        param_1[3] = (long)(plVar30 + 1);
        *plVar30 = lVar13;
      }
    }
    break;
  case 8:
    lVar12 = param_1[0x61];
    *(undefined1 *)(param_1 + 0x61) = 0;
                    /* try { // try from 0013363c to 00133643 has its CatchHandler @ 00134384 */
    local_98._0_8_ = FUN_0012df4c(param_1);
    *(char *)(param_1 + 0x61) = (char)lVar12;
    if ((long *)local_98._0_8_ == (long *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar27 = (char *)*param_1;
    lVar12 = param_1[3] - param_1[2] >> 3;
    if ((pcVar27 == (char *)param_1[1]) || (*pcVar27 != '_')) {
      bVar5 = false;
    }
    else {
      bVar5 = true;
      *param_1 = (long)(pcVar27 + 1);
    }
    plVar26 = param_1 + 5;
    do {
      pcVar27 = (char *)*param_1;
      if ((pcVar27 != (char *)param_1[1]) && (*pcVar27 == 'E')) {
        *param_1 = (long)(pcVar27 + 1);
        local_70 = FUN_00130060(param_1,lVar12);
        if (bVar5) goto LAB_00133ffc;
        goto LAB_00133ff4;
      }
      lVar9 = FUN_00132ffc(param_1);
      if (lVar9 == 0) {
        return (undefined8 *)0x0;
      }
      plVar30 = (long *)param_1[3];
      if (plVar30 == (long *)param_1[4]) {
        plVar10 = (long *)param_1[2];
        sVar8 = (long)plVar30 - (long)plVar10;
        if (plVar10 == plVar26) {
          pvVar11 = malloc(sVar8 * 2);
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar30 != plVar26) {
            memcpy(pvVar11,plVar26,sVar8);
          }
          param_1[2] = (long)pvVar11;
        }
        else {
          pvVar11 = realloc(plVar10,sVar8 * 2);
          param_1[2] = (long)pvVar11;
          if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar30 = (long *)((long)pvVar11 + sVar8);
        param_1[3] = (long)plVar30;
        param_1[4] = (long)((long)pvVar11 + ((long)sVar8 >> 2) * 8);
      }
      param_1[3] = (long)(plVar30 + 1);
      *plVar30 = lVar9;
    } while (bVar5);
    local_70 = FUN_00130060(param_1,lVar12);
LAB_00133ff4:
    if (local_70._8_8_ == 1) {
LAB_00133ffc:
      local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_00150fab)[lVar14] >> 1);
      puVar7 = (undefined8 *)FUN_00134780(param_1,local_98,local_70,&local_78);
      return puVar7;
    }
LAB_00133030:
    puVar7 = (undefined8 *)0x0;
    break;
  case 9:
    local_70._0_8_ = FUN_00132ffc(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00132ffc(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = FUN_00132ffc(param_1);
        puVar7 = (undefined8 *)0x0;
        if (local_78 != 0) {
          local_44 = (int)(char)(&UNK_00150fab)[lVar14] >> 1;
          puVar7 = (undefined8 *)FUN_00134840(param_1,local_70,local_98,&local_78,&local_44);
        }
      }
    }
    break;
  case 10:
    break;
  case 0xb:
    local_70._0_8_ = FUN_0012df4c(param_1);
    puVar7 = (undefined8 *)0x0;
    if (local_70._0_8_ != 0) {
      local_98._0_8_ = FUN_00132ffc(param_1);
      puVar7 = (undefined8 *)0x0;
      if ((long *)local_98._0_8_ != (long *)0x0) {
        local_78 = CONCAT44(local_78._4_4_,(int)(char)(&UNK_00150fab)[lVar14] >> 1);
        puVar7 = (undefined8 *)FUN_00134908(param_1,&local_88,local_70,local_98,&local_78);
      }
    }
    break;
  case 0xc:
    bVar2 = (&UNK_00150fab)[lVar14];
    if ((bVar2 & 1) == 0) {
      lVar14 = FUN_00132ffc(param_1);
    }
    else {
      lVar14 = FUN_0012df4c(param_1);
    }
    if (lVar14 == 0) goto LAB_00133030;
    pvVar11 = (void *)param_1[0x266];
    lVar12 = *(long *)((long)pvVar11 + 8);
    puVar15 = pvVar11;
    if (lVar12 - 0xfb0U < 0xfffffffffffff00f || lVar12 == -0x41) {
      puVar15 = malloc(0x1000);
      if (puVar15 == (void *)0x0) goto LAB_00134374;
      lVar12 = 0;
      *puVar15 = pvVar11;
      puVar15[1] = 0;
      param_1[0x266] = (long)puVar15;
    }
    *(long *)((long)puVar15 + 8) = lVar12 + 0x40;
    puVar7 = (undefined8 *)((long)puVar15 + lVar12 + 0x10);
    *puVar7 = &PTR_LAB_00151868;
    *(undefined1 *)((long)puVar15 + lVar12 + 0x18) = 0x3c;
    uVar20 = 0x540;
    *(long **)((long)puVar15 + lVar12 + 0x20) = plVar30;
    *(size_t *)((long)puVar15 + lVar12 + 0x28) = sVar31;
    uVar17 = *(ushort *)((long)puVar15 + lVar12 + 0x19) & 0xf000 | (ushort)(bVar2 >> 1);
    *(undefined8 *)((long)puVar15 + lVar12 + 0x38) = 0;
    *(undefined8 *)((long)puVar15 + lVar12 + 0x40) = 0;
LAB_00133bf0:
    puVar7[4] = lVar14;
    *(ushort *)((long)puVar7 + 9) = uVar17 | uVar20;
    break;
  default:
                    /* catch() { ... } // from try @ 0013363c with catch @ 00134384 */
    *(char *)(param_1 + 0x61) = (char)plVar26;
                    /* WARNING: Subroutine does not return */
    FUN_00146fcc();
  }
  return puVar7;
}



/* 0013438c FUN_0013438c */

void FUN_0013438c(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  void *pvVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar4 + 8);
  puVar2 = pvVar4;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar4;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00151478;
  uVar1 = *param_4;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x38;
  uVar6 = param_3[1];
  uVar5 = *param_3;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = *param_2;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar6;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = uVar5;
  return;
}



/* 0013444c FUN_0013444c */

void FUN_0013444c(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  void *pvVar6;
  
  pvVar6 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar6 + 8);
  puVar2 = pvVar6;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar6;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x20;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_001514e8;
  uVar1 = *param_4;
  uVar5 = *param_2;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x37;
  uVar4 = *param_3;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = uVar5;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = uVar4;
  return;
}



/* 00134508 FUN_00134508 */

void FUN_00134508(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 ushort *param_5)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  void *pvVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar2 = pvVar5;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar5;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00151558;
  uVar1 = *param_5;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x3a;
  uVar7 = param_3[1];
  uVar6 = *param_3;
  uVar4 = *param_4;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = *param_2;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar7;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = uVar6;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x38) = uVar4;
  return;
}



/* 001345d4 FUN_001345d4 */

void FUN_001345d4(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 undefined1 *param_5,undefined1 *param_6,ushort *param_7)

{
  undefined1 uVar1;
  undefined1 uVar2;
  ushort uVar3;
  undefined8 *puVar4;
  long lVar5;
  undefined8 uVar6;
  void *pvVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  
  pvVar7 = *(void **)(param_1 + 0x1330);
  lVar5 = *(long *)((long)pvVar7 + 8);
  puVar4 = pvVar7;
  if (lVar5 - 0xfb0U < 0xfffffffffffff00f || lVar5 == -0x41) {
    puVar4 = malloc(0x1000);
    if (puVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar5 = 0;
    *puVar4 = pvVar7;
    puVar4[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar4;
  }
  *(long *)((long)puVar4 + 8) = lVar5 + 0x40;
  uVar6 = *param_3;
  *(undefined ***)((long)puVar4 + lVar5 + 0x10) = &PTR_LAB_001515c8;
  uVar3 = *param_7;
  *(undefined1 *)((long)puVar4 + lVar5 + 0x18) = 0x40;
  uVar9 = param_2[1];
  uVar8 = *param_2;
  uVar1 = *param_5;
  uVar2 = *param_6;
  uVar11 = param_4[1];
  uVar10 = *param_4;
  *(undefined8 *)((long)puVar4 + lVar5 + 0x30) = uVar6;
  *(undefined8 *)((long)puVar4 + lVar5 + 0x28) = uVar9;
  *(undefined8 *)((long)puVar4 + lVar5 + 0x20) = uVar8;
  *(undefined1 *)((long)puVar4 + lVar5 + 0x48) = uVar1;
  *(undefined8 *)((long)puVar4 + lVar5 + 0x40) = uVar11;
  *(undefined8 *)((long)puVar4 + lVar5 + 0x38) = uVar10;
  *(ushort *)((long)puVar4 + lVar5 + 0x19) =
       *(ushort *)((long)puVar4 + lVar5 + 0x19) & 0xf000 | uVar3 & 0x3f | 0x540;
  *(undefined1 *)((long)puVar4 + lVar5 + 0x49) = uVar2;
  return;
}



/* 001346c0 FUN_001346c0 */

void FUN_001346c0(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  void *pvVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar4 + 8);
  puVar2 = pvVar4;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar4;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_001516a8;
  uVar1 = *param_4;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x3f;
  uVar6 = param_3[1];
  uVar5 = *param_3;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = *param_2;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar6;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = uVar5;
  return;
}



/* 00134780 FUN_00134780 */

void FUN_00134780(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  void *pvVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar4 + 8);
  puVar2 = pvVar4;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar4;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00151718;
  uVar1 = *param_4;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x44;
  uVar6 = param_3[1];
  uVar5 = *param_3;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = *param_2;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar6;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = uVar5;
  return;
}



/* 00134840 FUN_00134840 */

void FUN_00134840(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 ushort *param_5)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  void *pvVar7;
  
  pvVar7 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar7 + 8);
  puVar2 = pvVar7;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar7;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00151788;
  uVar1 = *param_5;
  uVar5 = *param_2;
  uVar6 = *param_3;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x39;
  uVar4 = *param_4;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = uVar5;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = uVar6;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar4;
  return;
}



/* 00134908 FUN_00134908 */

void FUN_00134908(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 ushort *param_5)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  void *pvVar6;
  undefined8 uVar7;
  
  pvVar6 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar6 + 8);
  puVar2 = pvVar6;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar6;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_001517f8;
  uVar1 = *param_5;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x3d;
  uVar4 = *param_3;
  uVar7 = *param_2;
  uVar5 = *param_4;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = param_2[1];
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = uVar7;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar4;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x38) = uVar5;
  return;
}



/* 001349d0 FUN_001349d0 */

undefined8 * FUN_001349d0(long *param_1)

{
  short *psVar1;
  short *psVar2;
  short *psVar3;
  byte *pbVar4;
  undefined8 *puVar5;
  ulong uVar6;
  char *pcVar7;
  undefined8 uVar8;
  long lVar9;
  undefined8 *puVar10;
  short *psVar11;
  byte *pbVar12;
  void *pvVar13;
  undefined8 local_40;
  long lStack_38;
  long local_18;
  
  psVar2 = (short *)*param_1;
  psVar3 = (short *)param_1[1];
  if (psVar2 == psVar3) {
    return (undefined8 *)0x0;
  }
  if ((char)*psVar2 != 'L') {
    return (undefined8 *)0x0;
  }
  psVar11 = (short *)((long)psVar2 + 1);
  uVar6 = (long)psVar3 - (long)psVar11;
  *param_1 = (long)psVar11;
  if (psVar3 == psVar11) {
code_r0x00134a84:
    local_18 = FUN_0012df4c();
    if (local_18 == 0) {
      return (undefined8 *)0x0;
    }
    local_40 = (byte *)*param_1;
    pbVar4 = (byte *)param_1[1];
    pbVar12 = local_40;
    if ((local_40 != pbVar4) && (*local_40 == 0x6e)) {
      pbVar12 = local_40 + 1;
      *param_1 = (long)pbVar12;
    }
    if (pbVar4 == pbVar12) {
      return (undefined8 *)0x0;
    }
    if (*pbVar12 - 0x3a < 0xfffffff6) {
      return (undefined8 *)0x0;
    }
    do {
      if (*pbVar12 - 0x3a < 0xfffffff6) goto LAB_00134b20;
      pbVar12 = pbVar12 + 1;
      *param_1 = (long)pbVar12;
    } while (pbVar12 != pbVar4);
    pbVar12 = pbVar4;
LAB_00134b20:
    lStack_38 = (long)pbVar12 - (long)local_40;
    if (lStack_38 == 0) {
      return (undefined8 *)0x0;
    }
    if (pbVar12 == pbVar4) {
      return (undefined8 *)0x0;
    }
    if (*pbVar12 == 0x45) {
      *param_1 = (long)(pbVar12 + 1);
      puVar5 = (undefined8 *)FUN_00139fc0(param_1,&local_18,&local_40);
      return puVar5;
    }
    return (undefined8 *)0x0;
  }
  switch(*(char *)psVar11) {
  case 'A':
    local_40 = (byte *)FUN_0012df4c();
    if (local_40 == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar7 = (char *)*param_1;
    if (pcVar7 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar7 == 'E') {
      *param_1 = (long)(pcVar7 + 1);
      puVar5 = (undefined8 *)FUN_00139654(param_1,&local_40);
      return puVar5;
    }
    return (undefined8 *)0x0;
  default:
    goto code_r0x00134a84;
  case 'D':
    if (uVar6 < 2) {
      return (undefined8 *)0x0;
    }
    if (*psVar11 != 0x6e44) {
      return (undefined8 *)0x0;
    }
    psVar11 = (short *)((long)psVar2 + 3);
    *param_1 = (long)psVar11;
    if (psVar11 == psVar3) {
      return (undefined8 *)0x0;
    }
    if (*(char *)psVar11 == '0') {
      psVar11 = psVar2 + 2;
      *param_1 = (long)psVar11;
    }
    if (psVar11 == psVar3) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar11 == 'E') {
      *param_1 = (long)((long)psVar11 + 1);
      puVar5 = (undefined8 *)FUN_001396f4(param_1,"nullptr");
      return puVar5;
    }
    return (undefined8 *)0x0;
  case 'T':
    return (undefined8 *)0x0;
  case 'U':
    if (uVar6 < 2) {
      return (undefined8 *)0x0;
    }
    if ((char)psVar2[1] != 'l') {
      return (undefined8 *)0x0;
    }
    local_40 = (byte *)FUN_001397a0(param_1,0);
    if (local_40 == (byte *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar7 = (char *)*param_1;
    if (pcVar7 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar7 == 'E') {
      *param_1 = (long)(pcVar7 + 1);
      puVar5 = (undefined8 *)FUN_00139f20(param_1,&local_40);
      return puVar5;
    }
    return (undefined8 *)0x0;
  case '_':
    if (uVar6 < 2) {
      return (undefined8 *)0x0;
    }
    if (*psVar11 != 0x5a5f) {
      return (undefined8 *)0x0;
    }
    *param_1 = (long)((long)psVar2 + 3);
    puVar5 = (undefined8 *)FUN_0012d3f8();
    if (puVar5 == (undefined8 *)0x0) {
      return (undefined8 *)0x0;
    }
    pcVar7 = (char *)*param_1;
    if (pcVar7 == (char *)param_1[1]) {
      return (undefined8 *)0x0;
    }
    if (*pcVar7 == 'E') {
      *param_1 = (long)(pcVar7 + 1);
      return puVar5;
    }
    return (undefined8 *)0x0;
  case 'a':
    pcVar7 = "signed char";
    uVar8 = 0xb;
    break;
  case 'b':
    if ((uVar6 < 3) || (*psVar11 != 0x3062 || *(char *)((long)psVar2 + 3) != 'E')) {
      uVar6 = FUN_0012d398(param_1,&DAT_001135fa,3);
      if ((uVar6 & 1) == 0) {
        return (undefined8 *)0x0;
      }
      local_40 = (byte *)CONCAT44(local_40._4_4_,1);
    }
    else {
      local_40 = (byte *)((ulong)local_40._4_4_ << 0x20);
      *param_1 = (long)(psVar2 + 2);
    }
    puVar5 = (undefined8 *)FUN_001395ac(param_1,&local_40);
    return puVar5;
  case 'c':
    pcVar7 = "char";
    uVar8 = 4;
    break;
  case 'd':
    *param_1 = (long)(psVar2 + 1);
    if ((ulong)((long)psVar3 - (long)(psVar2 + 1)) < 0x11) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 1) - 0x30) && (5 < *(byte *)(psVar2 + 1) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 3) - 0x30) && (5 < *(byte *)((long)psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 2) - 0x30) && (5 < *(byte *)(psVar2 + 2) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 5) - 0x30) && (5 < *(byte *)((long)psVar2 + 5) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 3) - 0x30) && (5 < *(byte *)(psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 7) - 0x30) && (5 < *(byte *)((long)psVar2 + 7) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 4) - 0x30) && (5 < *(byte *)(psVar2 + 4) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 9) - 0x30) && (5 < *(byte *)((long)psVar2 + 9) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 5) - 0x30) && (5 < *(byte *)(psVar2 + 5) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0xb) - 0x30) && (5 < *(byte *)((long)psVar2 + 0xb) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 6) - 0x30) && (5 < *(byte *)(psVar2 + 6) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0xd) - 0x30) && (5 < *(byte *)((long)psVar2 + 0xd) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 7) - 0x30) && (5 < *(byte *)(psVar2 + 7) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0xf) - 0x30) && (5 < *(byte *)((long)psVar2 + 0xf) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 8) - 0x30) && (5 < *(byte *)(psVar2 + 8) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 0x11) - 0x30) && (5 < *(byte *)((long)psVar2 + 0x11) - 0x61))
    {
      return (undefined8 *)0x0;
    }
    psVar11 = psVar2 + 9;
    *param_1 = (long)psVar11;
    if (psVar11 == psVar3) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar11 != 'E') {
      return (undefined8 *)0x0;
    }
    pvVar13 = (void *)param_1[0x266];
    *param_1 = (long)((long)psVar2 + 0x13);
    lVar9 = *(long *)((long)pvVar13 + 8);
    puVar5 = pvVar13;
    if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
      puVar5 = malloc(0x1000);
      if (puVar5 == (void *)0x0) {
LAB_0013534c:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar9 = 0;
      *puVar5 = pvVar13;
      puVar5[1] = 0;
      param_1[0x266] = (long)puVar5;
    }
    *(long *)((long)puVar5 + 8) = lVar9 + 0x20;
    puVar10 = (undefined8 *)((long)puVar5 + lVar9 + 0x10);
    *puVar10 = &PTR_LAB_00151a28;
    *(undefined1 *)((long)puVar5 + lVar9 + 0x18) = 0x4f;
    *(ushort *)((long)puVar5 + lVar9 + 0x19) =
         *(ushort *)((long)puVar5 + lVar9 + 0x19) & 0xf000 | 0x540;
    uVar8 = 0x10;
    goto LAB_00135050;
  case 'e':
    psVar11 = psVar2 + 1;
    *param_1 = (long)psVar11;
    if ((ulong)((long)psVar3 - (long)psVar11) < 0x21) {
      return (undefined8 *)0x0;
    }
    lVar9 = 0;
    psVar1 = psVar2 + 0x11;
    do {
      if (9 < *(byte *)((long)psVar11 + lVar9) - 0x30 && 5 < *(byte *)((long)psVar11 + lVar9) - 0x61
         ) {
        return (undefined8 *)0x0;
      }
      lVar9 = lVar9 + 1;
    } while (lVar9 != 0x20);
    *param_1 = (long)psVar1;
    if (psVar1 == psVar3) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar1 != 'E') {
      return (undefined8 *)0x0;
    }
    pvVar13 = (void *)param_1[0x266];
    *param_1 = (long)((long)psVar2 + 0x23);
    lVar9 = *(long *)((long)pvVar13 + 8);
    puVar5 = pvVar13;
    if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
      puVar5 = malloc(0x1000);
      if (puVar5 == (void *)0x0) goto LAB_0013534c;
      lVar9 = 0;
      *puVar5 = pvVar13;
      puVar5[1] = 0;
      param_1[0x266] = (long)puVar5;
    }
    *(long *)((long)puVar5 + 8) = lVar9 + 0x20;
    puVar10 = (undefined8 *)((long)puVar5 + lVar9 + 0x10);
    *puVar10 = &PTR_LAB_00151a98;
    *(undefined1 *)((long)puVar5 + lVar9 + 0x18) = 0x50;
    *(ushort *)((long)puVar5 + lVar9 + 0x19) =
         *(ushort *)((long)puVar5 + lVar9 + 0x19) & 0xf000 | 0x540;
    uVar8 = 0x20;
    goto LAB_00135050;
  case 'f':
    *param_1 = (long)(psVar2 + 1);
    if ((ulong)((long)psVar3 - (long)(psVar2 + 1)) < 9) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 1) - 0x30) && (5 < *(byte *)(psVar2 + 1) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 3) - 0x30) && (5 < *(byte *)((long)psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 2) - 0x30) && (5 < *(byte *)(psVar2 + 2) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 5) - 0x30) && (5 < *(byte *)((long)psVar2 + 5) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 3) - 0x30) && (5 < *(byte *)(psVar2 + 3) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 7) - 0x30) && (5 < *(byte *)((long)psVar2 + 7) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)(psVar2 + 4) - 0x30) && (5 < *(byte *)(psVar2 + 4) - 0x61)) {
      return (undefined8 *)0x0;
    }
    if ((9 < *(byte *)((long)psVar2 + 9) - 0x30) && (5 < *(byte *)((long)psVar2 + 9) - 0x61)) {
      return (undefined8 *)0x0;
    }
    psVar11 = psVar2 + 5;
    *param_1 = (long)psVar11;
    if (psVar11 == psVar3) {
      return (undefined8 *)0x0;
    }
    if ((char)*psVar11 != 'E') {
      return (undefined8 *)0x0;
    }
    pvVar13 = (void *)param_1[0x266];
    *param_1 = (long)((long)psVar2 + 0xb);
    lVar9 = *(long *)((long)pvVar13 + 8);
    puVar5 = pvVar13;
    if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
      puVar5 = malloc(0x1000);
      if (puVar5 == (void *)0x0) goto LAB_0013534c;
      lVar9 = 0;
      *puVar5 = pvVar13;
      puVar5[1] = 0;
      param_1[0x266] = (long)puVar5;
    }
    *(long *)((long)puVar5 + 8) = lVar9 + 0x20;
    puVar10 = (undefined8 *)((long)puVar5 + lVar9 + 0x10);
    *puVar10 = &PTR_LAB_001519b8;
    *(undefined1 *)((long)puVar5 + lVar9 + 0x18) = 0x4e;
    *(ushort *)((long)puVar5 + lVar9 + 0x19) =
         *(ushort *)((long)puVar5 + lVar9 + 0x19) & 0xf000 | 0x540;
    uVar8 = 8;
LAB_00135050:
    puVar10[2] = psVar2 + 1;
    puVar10[3] = uVar8;
    return puVar10;
  case 'h':
    pcVar7 = "unsigned char";
    uVar8 = 0xd;
    break;
  case 'i':
    pcVar7 = "";
    uVar8 = 0;
    break;
  case 'j':
    pcVar7 = "u";
    goto LAB_00134f60;
  case 'l':
    pcVar7 = "l";
LAB_00134f60:
    uVar8 = 1;
    break;
  case 'm':
    pcVar7 = "ul";
    uVar8 = 2;
    break;
  case 'n':
    pcVar7 = "__int128";
    uVar8 = 8;
    break;
  case 'o':
    pcVar7 = "unsigned __int128";
    uVar8 = 0x11;
    break;
  case 's':
    pcVar7 = "short";
    uVar8 = 5;
    break;
  case 't':
    pcVar7 = "unsigned short";
    uVar8 = 0xe;
    break;
  case 'w':
    pcVar7 = "wchar_t";
    uVar8 = 7;
    break;
  case 'x':
    pcVar7 = "ll";
    uVar8 = 2;
    break;
  case 'y':
    pcVar7 = "ull";
    uVar8 = 3;
  }
  *param_1 = (long)(psVar2 + 1);
  puVar5 = (undefined8 *)FUN_001394b8(param_1,pcVar7,uVar8);
  return puVar5;
}



/* 00135350 FUN_00135350 */

undefined8 * FUN_00135350(long *param_1)

{
  short *psVar1;
  byte *pbVar2;
  undefined8 *puVar3;
  byte *pbVar4;
  undefined8 *puVar5;
  byte *pbVar6;
  long lVar7;
  byte *pbVar8;
  long lVar9;
  void *pvVar10;
  byte *local_40;
  long lStack_38;
  
  psVar1 = (short *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if ((ulong)((long)pbVar2 - (long)psVar1) < 3) {
    if ((long)pbVar2 - (long)psVar1 != 2) {
      return (undefined8 *)0x0;
    }
  }
  else if (*psVar1 == 0x7066 && (char)psVar1[1] == 'T') {
    pvVar10 = (void *)param_1[0x266];
    *param_1 = (long)psVar1 + 3;
    lVar9 = *(long *)((long)pvVar10 + 8);
    puVar3 = pvVar10;
    if (0xfffffffffffff00e < lVar9 - 0xfd0U && lVar9 != -0x21) {
LAB_00135564:
      *(long *)((long)puVar3 + 8) = lVar9 + 0x20;
      puVar5 = (undefined8 *)((long)puVar3 + lVar9 + 0x10);
      *puVar5 = &PTR_LAB_00150e68;
      *(undefined1 *)((long)puVar3 + lVar9 + 0x18) = 8;
      *(ushort *)((long)puVar3 + lVar9 + 0x19) =
           *(ushort *)((long)puVar3 + lVar9 + 0x19) & 0xf000 | 0x540;
      *(undefined **)((long)puVar3 + lVar9 + 0x20) = &DAT_00114cab;
      *(undefined8 *)((long)puVar3 + lVar9 + 0x28) = 4;
      return puVar5;
    }
    puVar3 = malloc(0x1000);
    if (puVar3 != (void *)0x0) {
      lVar9 = 0;
      *puVar3 = pvVar10;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
      goto LAB_00135564;
    }
    goto LAB_00135708;
  }
  if (*psVar1 == 0x7066) {
    pbVar6 = (byte *)(psVar1 + 1);
    *param_1 = (long)pbVar6;
    if (pbVar6 != pbVar2) {
      if (*pbVar6 == 0x72) {
        pbVar6 = (byte *)((long)psVar1 + 3);
        *param_1 = (long)pbVar6;
      }
      if (pbVar6 != pbVar2) {
        if (*pbVar6 == 0x56) {
          pbVar6 = pbVar6 + 1;
          *param_1 = (long)pbVar6;
        }
        if (pbVar6 != pbVar2) {
          if (*pbVar6 == 0x4b) {
            pbVar6 = pbVar6 + 1;
            *param_1 = (long)pbVar6;
          }
          if (pbVar2 != pbVar6) {
            pbVar4 = pbVar6;
            if (*pbVar6 - 0x3a < 0xfffffff6) {
              lVar9 = 0;
              pbVar6 = (byte *)0x0;
            }
            else {
              pbVar8 = pbVar6;
              do {
                if (*pbVar4 - 0x3a < 0xfffffff6) goto LAB_001355e0;
                pbVar4 = pbVar4 + 1;
                pbVar8 = pbVar8 + 1;
                *param_1 = (long)pbVar4;
              } while (pbVar4 != pbVar2);
              pbVar8 = pbVar2;
              pbVar4 = pbVar2;
LAB_001355e0:
              lVar9 = (long)pbVar8 - (long)pbVar6;
            }
            if ((pbVar4 != pbVar2) && (*pbVar4 == 0x5f)) {
              pvVar10 = (void *)param_1[0x266];
              *param_1 = (long)(pbVar4 + 1);
              lVar7 = *(long *)((long)pvVar10 + 8);
              puVar3 = pvVar10;
              if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
                puVar3 = malloc(0x1000);
                if (puVar3 == (void *)0x0) {
LAB_00135708:
                    /* WARNING: Subroutine does not return */
                  std::terminate();
                }
                lVar7 = 0;
                *puVar3 = pvVar10;
                puVar3[1] = 0;
                param_1[0x266] = (long)puVar3;
              }
              *(long *)((long)puVar3 + 8) = lVar7 + 0x20;
              puVar5 = (undefined8 *)((long)puVar3 + lVar7 + 0x10);
              *puVar5 = &PTR_LAB_00151fd8;
              *(byte **)((long)puVar3 + lVar7 + 0x20) = pbVar6;
              *(long *)((long)puVar3 + lVar7 + 0x28) = lVar9;
              *(undefined1 *)((long)puVar3 + lVar7 + 0x18) = 0x43;
              *(ushort *)((long)puVar3 + lVar7 + 0x19) =
                   *(ushort *)((long)puVar3 + lVar7 + 0x19) & 0xf000 | 0x540;
              return puVar5;
            }
          }
        }
      }
    }
  }
  else if (*psVar1 == 0x4c66) {
    pbVar6 = (byte *)(psVar1 + 1);
    *param_1 = (long)pbVar6;
    if ((pbVar2 != pbVar6) && (0xfffffff5 < *pbVar6 - 0x3a)) {
      pbVar4 = pbVar6;
      do {
        if (*pbVar4 - 0x3a < 0xfffffff6) goto LAB_00135408;
        pbVar4 = pbVar4 + 1;
        *param_1 = (long)pbVar4;
      } while (pbVar4 != pbVar2);
      pbVar4 = pbVar2;
LAB_00135408:
      if (pbVar4 == pbVar6) {
        return (undefined8 *)0x0;
      }
      if (pbVar4 == pbVar2) {
        return (undefined8 *)0x0;
      }
      if (*pbVar4 == 0x70) {
        local_40 = pbVar4 + 1;
        *param_1 = (long)local_40;
        if (local_40 != pbVar2) {
          if (*local_40 == 0x72) {
            local_40 = pbVar4 + 2;
            *param_1 = (long)local_40;
          }
          if (local_40 != pbVar2) {
            if (*local_40 == 0x56) {
              local_40 = local_40 + 1;
              *param_1 = (long)local_40;
            }
            if (local_40 != pbVar2) {
              if (*local_40 == 0x4b) {
                local_40 = local_40 + 1;
                *param_1 = (long)local_40;
              }
              if (pbVar2 != local_40) {
                pbVar6 = local_40;
                if (*local_40 - 0x3a < 0xfffffff6) {
                  lStack_38 = 0;
                  local_40 = (byte *)0x0;
                }
                else {
                  pbVar4 = local_40;
                  do {
                    if (*pbVar6 - 0x3a < 0xfffffff6) goto LAB_001356ac;
                    pbVar6 = pbVar6 + 1;
                    pbVar4 = pbVar4 + 1;
                    *param_1 = (long)pbVar6;
                  } while (pbVar6 != pbVar2);
                  pbVar4 = pbVar2;
                  pbVar6 = pbVar2;
LAB_001356ac:
                  lStack_38 = (long)pbVar4 - (long)local_40;
                }
                if ((pbVar6 != pbVar2) && (*pbVar6 == 0x5f)) {
                  *param_1 = (long)(pbVar6 + 1);
                  puVar3 = (undefined8 *)FUN_0013c7dc(param_1,&local_40);
                  return puVar3;
                }
              }
            }
          }
        }
      }
    }
  }
  return (undefined8 *)0x0;
}



/* 0013570c FUN_0013570c */

void FUN_0013570c(long *param_1)

{
  char *pcVar1;
  char cVar2;
  ushort uVar3;
  long lVar4;
  long lVar5;
  undefined8 *puVar6;
  undefined8 *puVar7;
  long lVar8;
  long lVar9;
  void *pvVar10;
  
  pcVar1 = (char *)*param_1;
  if ((((char *)param_1[1] == pcVar1) || ((ulong)(param_1[1] - (long)pcVar1) < 2)) ||
     (*pcVar1 != 'd')) {
LAB_001357f8:
    FUN_00132ffc();
    return;
  }
  cVar2 = pcVar1[1];
  if (cVar2 == 'X') {
    *param_1 = (long)(pcVar1 + 2);
    lVar4 = FUN_00132ffc();
    if (lVar4 == 0) {
      return;
    }
    lVar5 = FUN_00132ffc(param_1);
    if (lVar5 == 0) {
      return;
    }
    lVar8 = FUN_0013570c(param_1);
    if (lVar8 == 0) {
      return;
    }
    pvVar10 = (void *)param_1[0x266];
    lVar9 = *(long *)((long)pvVar10 + 8);
    puVar6 = pvVar10;
    if (lVar9 - 0xfc0U < 0xfffffffffffff00f || lVar9 == -0x31) {
      puVar6 = malloc(0x1000);
      if (puVar6 == (void *)0x0) {
LAB_00135970:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar9 = 0;
      *puVar6 = pvVar10;
      puVar6[1] = 0;
      param_1[0x266] = (long)puVar6;
    }
    *(long *)((long)puVar6 + 8) = lVar9 + 0x30;
    puVar7 = (undefined8 *)((long)puVar6 + lVar9 + 0x10);
    *puVar7 = &PTR_LAB_00152198;
    uVar3 = *(ushort *)((long)puVar6 + lVar9 + 0x19);
    *(undefined1 *)((long)puVar6 + lVar9 + 0x18) = 0x52;
    *(long *)((long)puVar6 + lVar9 + 0x20) = lVar4;
    *(long *)((long)puVar6 + lVar9 + 0x28) = lVar5;
    *(long *)((long)puVar6 + lVar9 + 0x30) = lVar8;
  }
  else {
    if (cVar2 == 'x') {
      *param_1 = (long)(pcVar1 + 2);
      lVar4 = FUN_00132ffc();
      if (lVar4 == 0) {
        return;
      }
      lVar5 = FUN_0013570c(param_1);
      if (lVar5 == 0) {
        return;
      }
      pvVar10 = (void *)param_1[0x266];
      lVar8 = *(long *)((long)pvVar10 + 8);
      puVar6 = pvVar10;
      if (lVar8 - 0xfc0U < 0xfffffffffffff00f || lVar8 == -0x31) {
        puVar6 = malloc(0x1000);
        if (puVar6 == (void *)0x0) goto LAB_00135970;
        lVar8 = 0;
        *puVar6 = pvVar10;
        puVar6[1] = 0;
        param_1[0x266] = (long)puVar6;
      }
      *(long *)((long)puVar6 + 8) = lVar8 + 0x30;
      *(undefined ***)((long)puVar6 + lVar8 + 0x10) = &PTR_LAB_00152128;
      *(undefined1 *)((long)puVar6 + lVar8 + 0x18) = 0x51;
      *(long *)((long)puVar6 + lVar8 + 0x20) = lVar4;
      *(long *)((long)puVar6 + lVar8 + 0x28) = lVar5;
      *(ushort *)((long)puVar6 + lVar8 + 0x19) =
           *(ushort *)((long)puVar6 + lVar8 + 0x19) & 0xf000 | 0x540;
      *(undefined1 *)((long)puVar6 + lVar8 + 0x30) = 1;
      return;
    }
    if (cVar2 != 'i') goto LAB_001357f8;
    *param_1 = (long)(pcVar1 + 2);
    lVar4 = FUN_00131230();
    if (lVar4 == 0) {
      return;
    }
    lVar5 = FUN_0013570c(param_1);
    if (lVar5 == 0) {
      return;
    }
    pvVar10 = (void *)param_1[0x266];
    lVar8 = *(long *)((long)pvVar10 + 8);
    puVar6 = pvVar10;
    if (lVar8 - 0xfc0U < 0xfffffffffffff00f || lVar8 == -0x31) {
      puVar6 = malloc(0x1000);
      if (puVar6 == (void *)0x0) goto LAB_00135970;
      lVar8 = 0;
      *puVar6 = pvVar10;
      puVar6[1] = 0;
      param_1[0x266] = (long)puVar6;
    }
    *(long *)((long)puVar6 + 8) = lVar8 + 0x30;
    puVar7 = (undefined8 *)((long)puVar6 + lVar8 + 0x10);
    *puVar7 = &PTR_LAB_00152128;
    uVar3 = *(ushort *)((long)puVar6 + lVar8 + 0x19);
    *(undefined1 *)((long)puVar6 + lVar8 + 0x18) = 0x51;
    *(long *)((long)puVar6 + lVar8 + 0x20) = lVar4;
    *(long *)((long)puVar6 + lVar8 + 0x28) = lVar5;
    *(undefined1 *)((long)puVar6 + lVar8 + 0x30) = 0;
  }
  *(ushort *)((long)puVar7 + 9) = uVar3 & 0xf000 | 0x540;
  return;
}



/* 00135974 FUN_00135974 */

void FUN_00135974(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00152208;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x46;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = 0;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 00135a18 FUN_00135a18 */

undefined8 * FUN_00135a18(long *param_1)

{
  byte *pbVar1;
  long lVar2;
  long lVar3;
  undefined8 *puVar4;
  byte *pbVar5;
  long lVar6;
  undefined8 *puVar7;
  byte *pbVar8;
  long lVar9;
  void *pvVar10;
  
  lVar2 = FUN_0012df4c();
  if ((lVar2 != 0) && (lVar3 = FUN_00132ffc(param_1), lVar3 != 0)) {
    pbVar8 = (byte *)*param_1;
    pbVar1 = (byte *)param_1[1];
    pbVar5 = pbVar8;
    if ((pbVar8 != pbVar1) && (*pbVar8 == 0x6e)) {
      pbVar5 = pbVar8 + 1;
      *param_1 = (long)pbVar5;
    }
    if (pbVar1 != pbVar5) {
      if (*pbVar5 - 0x3a < 0xfffffff6) {
        pbVar8 = (byte *)0x0;
        lVar9 = 0;
      }
      else {
        do {
          if (*pbVar5 - 0x3a < 0xfffffff6) goto LAB_00135ac4;
          pbVar5 = pbVar5 + 1;
          *param_1 = (long)pbVar5;
        } while (pbVar5 != pbVar1);
        pbVar5 = pbVar1;
LAB_00135ac4:
        lVar9 = (long)pbVar5 - (long)pbVar8;
      }
      if ((pbVar5 != pbVar1) && (*pbVar5 == 0x45)) {
        pvVar10 = (void *)param_1[0x266];
        *param_1 = (long)(pbVar5 + 1);
        lVar6 = *(long *)((long)pvVar10 + 8);
        puVar4 = pvVar10;
        if (lVar6 - 0xfc0U < 0xfffffffffffff00f || lVar6 == -0x31) {
          puVar4 = malloc(0x1000);
          if (puVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            std::terminate();
          }
          lVar6 = 0;
          *puVar4 = pvVar10;
          puVar4[1] = 0;
          param_1[0x266] = (long)puVar4;
        }
        *(long *)((long)puVar4 + 8) = lVar6 + 0x30;
        puVar7 = (undefined8 *)((long)puVar4 + lVar6 + 0x10);
        *puVar7 = &PTR_LAB_00152278;
        *(undefined1 *)((long)puVar4 + lVar6 + 0x18) = 0x45;
        *(long *)((long)puVar4 + lVar6 + 0x20) = lVar2;
        *(long *)((long)puVar4 + lVar6 + 0x28) = lVar3;
        *(byte **)((long)puVar4 + lVar6 + 0x30) = pbVar8;
        *(long *)((long)puVar4 + lVar6 + 0x38) = lVar9;
        *(ushort *)((long)puVar4 + lVar6 + 0x19) =
             *(ushort *)((long)puVar4 + lVar6 + 0x19) & 0xf000 | 0x542;
        return puVar7;
      }
    }
  }
  return (undefined8 *)0x0;
}



/* 00135b80 FUN_00135b80 */

void FUN_00135b80(long param_1,undefined8 *param_2,ushort *param_3)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar2 = pvVar5;
  if (lVar3 - 0xfb0U < 0xfffffffffffff00f || lVar3 == -0x41) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar5;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x40;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00151868;
  uVar1 = *param_3;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x3c;
  uVar4 = *param_2;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x38) = 0;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x40) = 0;
  *(char **)((long)puVar2 + lVar3 + 0x20) = "noexcept ";
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = 9;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar4;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  return;
}



/* 00135c40 FUN_00135c40 */

undefined8 * FUN_00135c40(long *param_1)

{
  long *plVar1;
  long lVar2;
  char *pcVar3;
  long lVar4;
  undefined8 *puVar5;
  long *plVar6;
  short *psVar7;
  undefined **ppuVar8;
  char *pcVar9;
  long lVar10;
  long lVar11;
  short *psVar12;
  void *pvVar13;
  long *plVar14;
  undefined8 *puVar15;
  undefined1 uVar16;
  size_t sVar17;
  long lVar18;
  undefined1 auVar19 [16];
  undefined1 auVar20 [16];
  
  psVar7 = (short *)*param_1;
  psVar12 = (short *)param_1[1];
  if ((ulong)((long)psVar12 - (long)psVar7) < 2) {
    return (undefined8 *)0x0;
  }
  if (*psVar7 == 0x5172) {
    lVar11 = param_1[2];
    lVar2 = param_1[3];
    psVar7 = psVar7 + 1;
    plVar1 = param_1 + 5;
    *param_1 = (long)psVar7;
    while ((psVar7 == psVar12 || ((char)*psVar7 != '_'))) {
      lVar4 = FUN_0012df4c(param_1);
      if (lVar4 == 0) {
        return (undefined8 *)0x0;
      }
      plVar14 = (long *)param_1[3];
      if (plVar14 == (long *)param_1[4]) {
        plVar6 = (long *)param_1[2];
        sVar17 = (long)plVar14 - (long)plVar6;
        if (plVar6 == plVar1) {
          pvVar13 = malloc(sVar17 * 2);
          if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar14 != plVar1) {
            memcpy(pvVar13,plVar1,sVar17);
          }
          param_1[2] = (long)pvVar13;
        }
        else {
          pvVar13 = realloc(plVar6,sVar17 * 2);
          param_1[2] = (long)pvVar13;
          if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar14 = (long *)((long)pvVar13 + sVar17);
        param_1[4] = (long)((long)pvVar13 + ((long)sVar17 >> 2) * 8);
      }
      param_1[3] = (long)(plVar14 + 1);
      *plVar14 = lVar4;
      psVar12 = (short *)param_1[1];
      psVar7 = (short *)*param_1;
    }
    *param_1 = (long)((long)psVar7 + 1);
    auVar19 = FUN_00130060(param_1,lVar2 - lVar11 >> 3);
    psVar7 = (short *)*param_1;
    if (psVar7 == (short *)param_1[1]) {
      return (undefined8 *)0x0;
    }
  }
  else {
    if (*psVar7 != 0x7172) {
      return (undefined8 *)0x0;
    }
    auVar19 = ZEXT816(0);
    psVar7 = psVar7 + 1;
    *param_1 = (long)psVar7;
    if (psVar7 == psVar12) {
      return (undefined8 *)0x0;
    }
  }
  lVar11 = param_1[2];
  lVar2 = param_1[3];
  plVar1 = param_1 + 5;
  do {
    if ((char)*psVar7 == 'X') {
      *param_1 = (long)((long)psVar7 + 1);
      lVar4 = FUN_00132ffc(param_1);
      if (lVar4 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar9 = (char *)*param_1;
      pcVar3 = (char *)param_1[1];
      if ((pcVar9 == pcVar3) || (*pcVar9 != 'N')) {
        uVar16 = 0;
        if (pcVar9 != pcVar3) goto LAB_00135ec0;
LAB_00135eec:
        lVar18 = 0;
      }
      else {
        pcVar9 = pcVar9 + 1;
        uVar16 = 1;
        *param_1 = (long)pcVar9;
        if (pcVar9 == pcVar3) goto LAB_00135eec;
LAB_00135ec0:
        if (*pcVar9 != 'R') goto LAB_00135eec;
        *param_1 = (long)(pcVar9 + 1);
        lVar18 = FUN_0012f48c(param_1,0);
        if (lVar18 == 0) {
          return (undefined8 *)0x0;
        }
      }
      pvVar13 = (void *)param_1[0x266];
      lVar10 = *(long *)((long)pvVar13 + 8);
      puVar5 = pvVar13;
      if (lVar10 - 0xfc0U < 0xfffffffffffff00f || lVar10 == -0x31) {
        puVar5 = malloc(0x1000);
        if (puVar5 == (void *)0x0) goto LAB_00136100;
        lVar10 = 0;
        *puVar5 = pvVar13;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
      }
      *(long *)((long)puVar5 + 8) = lVar10 + 0x30;
      puVar15 = (undefined8 *)((long)puVar5 + lVar10 + 0x10);
      *puVar15 = &PTR_LAB_001522e8;
      *(undefined1 *)((long)puVar5 + lVar10 + 0x18) = 0x54;
      *(long *)((long)puVar5 + lVar10 + 0x20) = lVar4;
      *(undefined1 *)((long)puVar5 + lVar10 + 0x28) = uVar16;
      *(ushort *)((long)puVar5 + lVar10 + 0x19) =
           *(ushort *)((long)puVar5 + lVar10 + 0x19) & 0xf000 | 0x540;
      *(long *)((long)puVar5 + lVar10 + 0x30) = lVar18;
    }
    else {
      if ((char)*psVar7 == 'T') {
        *param_1 = (long)((long)psVar7 + 1);
        lVar4 = FUN_0012df4c(param_1);
        if (lVar4 == 0) {
          return (undefined8 *)0x0;
        }
        pvVar13 = (void *)param_1[0x266];
        lVar18 = *(long *)((long)pvVar13 + 8);
        puVar15 = pvVar13;
        if (lVar18 - 0xfd0U < 0xfffffffffffff00f || lVar18 == -0x21) {
          puVar15 = malloc(0x1000);
          if (puVar15 == (void *)0x0) goto LAB_00136100;
          lVar18 = 0;
          *puVar15 = pvVar13;
          puVar15[1] = 0;
          param_1[0x266] = (long)puVar15;
        }
        lVar10 = (long)puVar15 + lVar18;
        ppuVar8 = &PTR_LAB_00152358;
        *(long *)((long)puVar15 + 8) = lVar18 + 0x20;
        uVar16 = 0x55;
      }
      else {
        if ((char)*psVar7 != 'Q') {
          return (undefined8 *)0x0;
        }
        *param_1 = (long)((long)psVar7 + 1);
        lVar4 = FUN_00132ffc(param_1);
        if (lVar4 == 0) {
          return (undefined8 *)0x0;
        }
        pvVar13 = (void *)param_1[0x266];
        lVar18 = *(long *)((long)pvVar13 + 8);
        puVar15 = pvVar13;
        if (lVar18 - 0xfd0U < 0xfffffffffffff00f || lVar18 == -0x21) {
          puVar15 = malloc(0x1000);
          if (puVar15 == (void *)0x0) goto LAB_00136100;
          lVar18 = 0;
          *puVar15 = pvVar13;
          puVar15[1] = 0;
          param_1[0x266] = (long)puVar15;
        }
        lVar10 = (long)puVar15 + lVar18;
        ppuVar8 = &PTR_LAB_001523c8;
        *(long *)((long)puVar15 + 8) = lVar18 + 0x20;
        uVar16 = 0x56;
      }
      puVar15 = (undefined8 *)(lVar10 + 0x10);
      *puVar15 = ppuVar8;
      *(undefined1 *)(lVar10 + 0x18) = uVar16;
      *(ushort *)(lVar10 + 0x19) = *(ushort *)(lVar10 + 0x19) & 0xf000 | 0x540;
      *(long *)(lVar10 + 0x20) = lVar4;
    }
    plVar14 = (long *)param_1[3];
    if (plVar14 == (long *)param_1[4]) {
      plVar6 = (long *)param_1[2];
      sVar17 = (long)plVar14 - (long)plVar6;
      if (plVar6 == plVar1) {
        pvVar13 = malloc(sVar17 * 2);
        if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        if (plVar14 != plVar1) {
          memcpy(pvVar13,plVar1,sVar17);
        }
        param_1[2] = (long)pvVar13;
      }
      else {
        pvVar13 = realloc(plVar6,sVar17 * 2);
        param_1[2] = (long)pvVar13;
        if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
      }
      plVar14 = (long *)((long)pvVar13 + sVar17);
      param_1[4] = (long)((long)pvVar13 + ((long)sVar17 >> 2) * 8);
    }
    param_1[3] = (long)(plVar14 + 1);
    *plVar14 = (long)puVar15;
    psVar7 = (short *)*param_1;
    if ((psVar7 != (short *)param_1[1]) && ((char)*psVar7 == 'E')) {
      *param_1 = (long)((long)psVar7 + 1);
      auVar20 = FUN_00130060(param_1,lVar2 - lVar11 >> 3);
      pvVar13 = (void *)param_1[0x266];
      lVar11 = *(long *)((long)pvVar13 + 8);
      puVar15 = pvVar13;
      if (lVar11 - 0xfc0U < 0xfffffffffffff00f || lVar11 == -0x31) {
        puVar15 = malloc(0x1000);
        if (puVar15 == (void *)0x0) {
LAB_00136100:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar11 = 0;
        *puVar15 = pvVar13;
        puVar15[1] = 0;
        param_1[0x266] = (long)puVar15;
      }
      *(long *)((long)puVar15 + 8) = lVar11 + 0x30;
      puVar5 = (undefined8 *)((long)puVar15 + lVar11 + 0x10);
      *puVar5 = &PTR_LAB_00152438;
      *(undefined1 *)((long)puVar15 + lVar11 + 0x18) = 0x53;
      *(undefined1 (*) [16])((long)puVar15 + lVar11 + 0x30) = auVar20;
      *(undefined1 (*) [16])((long)puVar15 + lVar11 + 0x20) = auVar19;
      *(ushort *)((long)puVar15 + lVar11 + 0x19) =
           *(ushort *)((long)puVar15 + lVar11 + 0x19) & 0xf000 | 0x540;
      return puVar5;
    }
    if (psVar7 == (short *)param_1[1]) {
      return (undefined8 *)0x0;
    }
  } while( true );
}



/* 00136110 FUN_00136110 */

undefined8 * FUN_00136110(long *param_1)

{
  long *__src;
  long lVar1;
  long lVar2;
  long lVar3;
  long *__ptr;
  undefined8 *puVar4;
  byte *pbVar5;
  long lVar6;
  long lVar7;
  byte *pbVar8;
  long lVar9;
  long *plVar10;
  void *pvVar11;
  undefined1 uVar12;
  byte *pbVar13;
  size_t __n;
  long lVar14;
  byte *pbVar15;
  undefined8 *puVar16;
  undefined1 auVar17 [16];
  
  lVar2 = FUN_0012df4c();
  if ((lVar2 != 0) && (lVar3 = FUN_00132ffc(param_1), lVar3 != 0)) {
    pbVar15 = (byte *)*param_1;
    pbVar5 = (byte *)param_1[1];
    pbVar13 = pbVar15;
    if ((pbVar15 != pbVar5) && (*pbVar15 == 0x6e)) {
      pbVar13 = pbVar15 + 1;
      *param_1 = (long)pbVar13;
    }
    if (pbVar5 != pbVar13) {
      if (*pbVar13 - 0x3a < 0xfffffff6) {
        pbVar15 = (byte *)0x0;
        lVar9 = 0;
      }
      else {
        do {
          if (*pbVar13 - 0x3a < 0xfffffff6) goto LAB_001361c8;
          pbVar13 = pbVar13 + 1;
          *param_1 = (long)pbVar13;
        } while (pbVar13 != pbVar5);
        pbVar13 = pbVar5;
LAB_001361c8:
        lVar9 = (long)pbVar13 - (long)pbVar15;
      }
      if (pbVar13 != pbVar5) {
        lVar7 = param_1[2];
        lVar1 = param_1[3];
        __src = param_1 + 5;
        do {
          if (*pbVar13 != 0x5f) {
            if ((pbVar13 == pbVar5) || (*pbVar13 != 0x70)) {
              uVar12 = 0;
            }
            else {
              pbVar13 = pbVar13 + 1;
              uVar12 = 1;
              *param_1 = (long)pbVar13;
            }
            if (pbVar13 == pbVar5) {
              return (undefined8 *)0x0;
            }
            if (*pbVar13 != 0x45) {
              return (undefined8 *)0x0;
            }
            *param_1 = (long)(pbVar13 + 1);
            auVar17 = FUN_00130060(param_1,lVar1 - lVar7 >> 3);
            pvVar11 = (void *)param_1[0x266];
            lVar7 = *(long *)((long)pvVar11 + 8);
            puVar4 = pvVar11;
            if (lVar7 - 4000U < 0xfffffffffffff00f || lVar7 == -0x51) {
              puVar4 = malloc(0x1000);
              if (puVar4 == (void *)0x0) goto LAB_00136458;
              lVar7 = 0;
              *puVar4 = pvVar11;
              puVar4[1] = 0;
              param_1[0x266] = (long)puVar4;
            }
            *(long *)((long)puVar4 + 8) = lVar7 + 0x50;
            puVar16 = (undefined8 *)((long)puVar4 + lVar7 + 0x10);
            *puVar16 = &PTR_LAB_001524a8;
            *(undefined1 *)((long)puVar4 + lVar7 + 0x18) = 0x3b;
            *(undefined1 (*) [16])((long)puVar4 + lVar7 + 0x40) = auVar17;
            *(undefined1 *)((long)puVar4 + lVar7 + 0x50) = uVar12;
            *(ushort *)((long)puVar4 + lVar7 + 0x19) =
                 *(ushort *)((long)puVar4 + lVar7 + 0x19) & 0xf000 | 0x540;
            *(long *)((long)puVar4 + lVar7 + 0x20) = lVar2;
            *(long *)((long)puVar4 + lVar7 + 0x28) = lVar3;
            *(byte **)((long)puVar4 + lVar7 + 0x30) = pbVar15;
            *(long *)((long)puVar4 + lVar7 + 0x38) = lVar9;
            return puVar16;
          }
          pbVar13 = pbVar13 + 1;
          *param_1 = (long)pbVar13;
          if ((pbVar5 == pbVar13) || (*pbVar13 - 0x3a < 0xfffffff6)) {
            pbVar13 = (byte *)0x0;
            lVar14 = 0;
          }
          else {
            pbVar8 = pbVar13;
            do {
              if (*pbVar8 - 0x3a < 0xfffffff6) goto LAB_001362e4;
              pbVar8 = pbVar8 + 1;
              *param_1 = (long)pbVar8;
            } while (pbVar8 != pbVar5);
            pbVar8 = pbVar5;
LAB_001362e4:
            lVar14 = (long)pbVar8 - (long)pbVar13;
          }
          pvVar11 = (void *)param_1[0x266];
          lVar6 = *(long *)((long)pvVar11 + 8);
          puVar4 = pvVar11;
          if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
            puVar4 = malloc(0x1000);
            if (puVar4 == (void *)0x0) {
LAB_00136458:
                    /* WARNING: Subroutine does not return */
              std::terminate();
            }
            lVar6 = 0;
            *puVar4 = pvVar11;
            puVar4[1] = 0;
            param_1[0x266] = (long)puVar4;
          }
          *(long *)((long)puVar4 + 8) = lVar6 + 0x20;
          puVar16 = (undefined8 *)((long)puVar4 + lVar6 + 0x10);
          *puVar16 = &PTR_LAB_00150e68;
          *(byte **)((long)puVar4 + lVar6 + 0x20) = pbVar13;
          *(undefined1 *)((long)puVar4 + lVar6 + 0x18) = 8;
          *(long *)((long)puVar4 + lVar6 + 0x28) = lVar14;
          *(ushort *)((long)puVar4 + lVar6 + 0x19) =
               *(ushort *)((long)puVar4 + lVar6 + 0x19) & 0xf000 | 0x540;
          plVar10 = (long *)param_1[3];
          if (plVar10 == (long *)param_1[4]) {
            __ptr = (long *)param_1[2];
            __n = (long)plVar10 - (long)__ptr;
            if (__ptr == __src) {
              pvVar11 = malloc(__n * 2);
              if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              if (plVar10 != __src) {
                memcpy(pvVar11,__src,__n);
              }
              param_1[2] = (long)pvVar11;
            }
            else {
              pvVar11 = realloc(__ptr,__n * 2);
              param_1[2] = (long)pvVar11;
              if (pvVar11 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar10 = (long *)((long)pvVar11 + __n);
            param_1[4] = (long)((long)pvVar11 + ((long)__n >> 2) * 8);
          }
          param_1[3] = (long)(plVar10 + 1);
          *plVar10 = (long)puVar16;
          pbVar13 = (byte *)*param_1;
          pbVar5 = (byte *)param_1[1];
        } while (pbVar13 != pbVar5);
      }
    }
  }
  return (undefined8 *)0x0;
}



/* 00136464 FUN_00136464 */

void FUN_00136464(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_001520b8;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x2a;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 00136504 FUN_00136504 */

void FUN_00136504(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00152518;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x3e;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 001365a4 FUN_001365a4 */

void FUN_001365a4(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfb0U < 0xfffffffffffff00f || lVar2 == -0x41) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x40;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00151868;
  uVar3 = *param_2;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x3c;
  *(char **)((long)puVar1 + lVar2 + 0x20) = "sizeof... ";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = 10;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x38) = 0;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x40) = 0;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 00136658 FUN_00136658 */

void FUN_00136658(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00152588;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* 001366f4 FUN_001366f4 */

void FUN_001366f4(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00152208;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x46;
  uVar5 = param_3[1];
  uVar4 = *param_3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 001367a0 FUN_001367a0 */

undefined8 * FUN_001367a0(long param_1,char *param_2)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x20;
  sVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 8;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 0013684c FUN_0013684c */

void FUN_0013684c(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_001525f8;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x48;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 001368ec FUN_001368ec */

undefined8 * FUN_001368ec(long *param_1,ulong param_2)

{
  byte *pbVar1;
  short *psVar2;
  char *pcVar3;
  ushort uVar4;
  undefined8 *puVar5;
  undefined8 *puVar6;
  long lVar7;
  undefined8 *puVar8;
  undefined8 *puVar9;
  long lVar10;
  ulong uVar11;
  void *pvVar12;
  long local_70;
  undefined8 *local_68;
  
  psVar2 = (short *)*param_1;
  uVar11 = param_1[1] - (long)psVar2;
  if (uVar11 < 3) {
    if (uVar11 == 2) goto LAB_00136950;
  }
  else {
    if (*psVar2 == 0x7273 && (char)psVar2[1] == 'N') {
      *param_1 = (long)psVar2 + 3;
      puVar8 = (undefined8 *)FUN_0013e8a8(param_1);
      if (puVar8 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      puVar5 = puVar8;
      if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
        lVar7 = FUN_00131844(param_1,0);
        if (lVar7 == 0) {
          return (undefined8 *)0x0;
        }
        pvVar12 = (void *)param_1[0x266];
        lVar10 = *(long *)((long)pvVar12 + 8);
        puVar6 = pvVar12;
        if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
          puVar6 = malloc(0x1000);
          if (puVar6 == (void *)0x0) goto LAB_00136f5c;
          lVar10 = 0;
          *puVar6 = pvVar12;
          puVar6[1] = 0;
          param_1[0x266] = (long)puVar6;
        }
        *(long *)((long)puVar6 + 8) = lVar10 + 0x20;
        puVar5 = (undefined8 *)((long)puVar6 + lVar10 + 0x10);
        *puVar5 = &PTR_LAB_00152d68;
        *(undefined8 **)((long)puVar6 + lVar10 + 0x20) = puVar8;
        *(long *)((long)puVar6 + lVar10 + 0x28) = lVar7;
        *(undefined1 *)((long)puVar6 + lVar10 + 0x18) = 0x2d;
        *(ushort *)((long)puVar6 + lVar10 + 0x19) =
             *(ushort *)((long)puVar6 + lVar10 + 0x19) & 0xf000 | 0x540;
      }
      while ((pcVar3 = (char *)*param_1, pcVar3 == (char *)param_1[1] || (*pcVar3 != 'E'))) {
        puVar8 = (undefined8 *)FUN_00131230(param_1);
        if (puVar8 == (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        puVar6 = puVar8;
        if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
          lVar7 = FUN_00131844(param_1,0);
          if (lVar7 == 0) {
            return (undefined8 *)0x0;
          }
          pvVar12 = (void *)param_1[0x266];
          lVar10 = *(long *)((long)pvVar12 + 8);
          puVar9 = pvVar12;
          if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
            puVar9 = malloc(0x1000);
            if (puVar9 == (void *)0x0) goto LAB_00136f5c;
            lVar10 = 0;
            *puVar9 = pvVar12;
            puVar9[1] = 0;
            param_1[0x266] = (long)puVar9;
          }
          *(long *)((long)puVar9 + 8) = lVar10 + 0x20;
          puVar6 = (undefined8 *)((long)puVar9 + lVar10 + 0x10);
          *puVar6 = &PTR_LAB_00152d68;
          *(undefined8 **)((long)puVar9 + lVar10 + 0x20) = puVar8;
          *(long *)((long)puVar9 + lVar10 + 0x28) = lVar7;
          *(undefined1 *)((long)puVar9 + lVar10 + 0x18) = 0x2d;
          *(ushort *)((long)puVar9 + lVar10 + 0x19) =
               *(ushort *)((long)puVar9 + lVar10 + 0x19) & 0xf000 | 0x540;
        }
        pvVar12 = (void *)param_1[0x266];
        lVar7 = *(long *)((long)pvVar12 + 8);
        puVar8 = pvVar12;
        if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
          puVar8 = malloc(0x1000);
          if (puVar8 == (void *)0x0) goto LAB_00136f5c;
          lVar7 = 0;
          *puVar8 = pvVar12;
          puVar8[1] = 0;
          param_1[0x266] = (long)puVar8;
        }
        *(long *)((long)puVar8 + 8) = lVar7 + 0x20;
        puVar9 = (undefined8 *)((long)puVar8 + lVar7 + 0x10);
        *puVar9 = &PTR_LAB_00152668;
        *(undefined1 *)((long)puVar8 + lVar7 + 0x18) = 0x17;
        *(undefined8 **)((long)puVar8 + lVar7 + 0x20) = puVar5;
        *(undefined8 **)((long)puVar8 + lVar7 + 0x28) = puVar6;
        *(ushort *)((long)puVar8 + lVar7 + 0x19) =
             *(ushort *)((long)puVar8 + lVar7 + 0x19) & 0xf000 | 0x540;
        puVar5 = puVar9;
      }
      *param_1 = (long)(pcVar3 + 1);
      lVar7 = FUN_0013ea2c(param_1);
      if (lVar7 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar12 = (void *)param_1[0x266];
      lVar10 = *(long *)((long)pvVar12 + 8);
      puVar8 = pvVar12;
      if (0xfffffffffffff00e < lVar10 - 0xfd0U && lVar10 != -0x21) {
LAB_00136e8c:
        *(long *)((long)puVar8 + 8) = lVar10 + 0x20;
        puVar6 = (undefined8 *)((long)puVar8 + lVar10 + 0x10);
        *puVar6 = &PTR_LAB_00152668;
        uVar4 = *(ushort *)((long)puVar8 + lVar10 + 0x19);
        *(undefined1 *)((long)puVar8 + lVar10 + 0x18) = 0x17;
        *(undefined8 **)((long)puVar8 + lVar10 + 0x20) = puVar5;
        *(long *)((long)puVar8 + lVar10 + 0x28) = lVar7;
        goto LAB_00136f30;
      }
      puVar8 = malloc(0x1000);
      if (puVar8 != (void *)0x0) {
        lVar10 = 0;
        *puVar8 = pvVar12;
        puVar8[1] = 0;
        param_1[0x266] = (long)puVar8;
        goto LAB_00136e8c;
      }
      goto LAB_00136f5c;
    }
LAB_00136950:
    if (*psVar2 == 0x7273) {
      pbVar1 = (byte *)(psVar2 + 1);
      *param_1 = (long)pbVar1;
      if (((byte *)param_1[1] != pbVar1) && (0xfffffff5 < *pbVar1 - 0x3a)) {
        puVar5 = (undefined8 *)FUN_00131230(param_1);
        if (puVar5 == (undefined8 *)0x0) {
          return (undefined8 *)0x0;
        }
        local_68 = puVar5;
        if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
          local_70 = FUN_00131844(param_1,0);
          if (local_70 == 0) {
            return (undefined8 *)0x0;
          }
          puVar5 = (undefined8 *)FUN_00131d14(param_1,&local_68,&local_70);
        }
        puVar6 = (undefined8 *)0x0;
        do {
          puVar8 = puVar5;
          if (puVar6 == (undefined8 *)0x0) {
            if ((param_2 & 1) != 0) {
              pvVar12 = (void *)param_1[0x266];
              lVar7 = *(long *)((long)pvVar12 + 8);
              puVar5 = pvVar12;
              if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
                puVar5 = malloc(0x1000);
                if (puVar5 == (void *)0x0) goto LAB_00136f5c;
                lVar7 = 0;
                *puVar5 = pvVar12;
                puVar5[1] = 0;
                param_1[0x266] = (long)puVar5;
              }
              *(long *)((long)puVar5 + 8) = lVar7 + 0x20;
              puVar9 = (undefined8 *)((long)puVar5 + lVar7 + 0x10);
              *puVar9 = &PTR_LAB_00152828;
              *(undefined1 *)((long)puVar5 + lVar7 + 0x18) = 0x2e;
              *(ushort *)((long)puVar5 + lVar7 + 0x19) =
                   *(ushort *)((long)puVar5 + lVar7 + 0x19) & 0xf000 | 0x540;
              puVar5 = (undefined8 *)((long)puVar5 + lVar7 + 0x20);
              goto LAB_00136dac;
            }
          }
          else {
            pvVar12 = (void *)param_1[0x266];
            lVar7 = *(long *)((long)pvVar12 + 8);
            puVar5 = pvVar12;
            if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
              puVar5 = malloc(0x1000);
              if (puVar5 == (void *)0x0) goto LAB_00136f5c;
              lVar7 = 0;
              *puVar5 = pvVar12;
              puVar5[1] = 0;
              param_1[0x266] = (long)puVar5;
            }
            *(long *)((long)puVar5 + 8) = lVar7 + 0x20;
            puVar9 = (undefined8 *)((long)puVar5 + lVar7 + 0x10);
            *puVar9 = &PTR_LAB_00152668;
            *(undefined1 *)((long)puVar5 + lVar7 + 0x18) = 0x17;
            *(undefined8 **)((long)puVar5 + lVar7 + 0x20) = puVar6;
            *(ushort *)((long)puVar5 + lVar7 + 0x19) =
                 *(ushort *)((long)puVar5 + lVar7 + 0x19) & 0xf000 | 0x540;
            puVar5 = (undefined8 *)((long)puVar5 + lVar7 + 0x28);
LAB_00136dac:
            *puVar5 = puVar8;
            puVar8 = puVar9;
          }
          pcVar3 = (char *)*param_1;
          if ((pcVar3 != (char *)param_1[1]) && (*pcVar3 == 'E')) {
            *param_1 = (long)(pcVar3 + 1);
            goto LAB_00136ec0;
          }
          puVar5 = (undefined8 *)FUN_00131230(param_1);
          if (puVar5 == (undefined8 *)0x0) {
            return (undefined8 *)0x0;
          }
          puVar6 = puVar8;
          if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
            lVar7 = FUN_00131844(param_1,0);
            if (lVar7 == 0) {
              return (undefined8 *)0x0;
            }
            pvVar12 = (void *)param_1[0x266];
            lVar10 = *(long *)((long)pvVar12 + 8);
            puVar8 = pvVar12;
            if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
              puVar8 = malloc(0x1000);
              if (puVar8 == (void *)0x0) goto LAB_00136f5c;
              lVar10 = 0;
              *puVar8 = pvVar12;
              puVar8[1] = 0;
              param_1[0x266] = (long)puVar8;
            }
            *(long *)((long)puVar8 + 8) = lVar10 + 0x20;
            puVar9 = (undefined8 *)((long)puVar8 + lVar10 + 0x10);
            *puVar9 = &PTR_LAB_00152d68;
            *(undefined1 *)((long)puVar8 + lVar10 + 0x18) = 0x2d;
            *(undefined8 **)((long)puVar8 + lVar10 + 0x20) = puVar5;
            *(long *)((long)puVar8 + lVar10 + 0x28) = lVar7;
            *(ushort *)((long)puVar8 + lVar10 + 0x19) =
                 *(ushort *)((long)puVar8 + lVar10 + 0x19) & 0xf000 | 0x540;
            puVar5 = puVar9;
          }
        } while( true );
      }
      puVar8 = (undefined8 *)FUN_0013e8a8(param_1);
      if (puVar8 == (undefined8 *)0x0) {
        return (undefined8 *)0x0;
      }
      local_68 = puVar8;
      if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
        local_70 = FUN_00131844(param_1,0);
        if (local_70 == 0) {
          return (undefined8 *)0x0;
        }
        puVar8 = (undefined8 *)FUN_00131d14(param_1,&local_68,&local_70);
      }
LAB_00136ec0:
      lVar7 = FUN_0013ea2c(param_1);
      if (lVar7 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar12 = (void *)param_1[0x266];
      lVar10 = *(long *)((long)pvVar12 + 8);
      puVar5 = pvVar12;
      if (0xfffffffffffff00e < lVar10 - 0xfd0U && lVar10 != -0x21) {
LAB_00136f00:
        *(long *)((long)puVar5 + 8) = lVar10 + 0x20;
        puVar6 = (undefined8 *)((long)puVar5 + lVar10 + 0x10);
        *puVar6 = &PTR_LAB_00152668;
        uVar4 = *(ushort *)((long)puVar5 + lVar10 + 0x19);
        *(undefined8 **)((long)puVar5 + lVar10 + 0x20) = puVar8;
        *(long *)((long)puVar5 + lVar10 + 0x28) = lVar7;
        *(undefined1 *)((long)puVar5 + lVar10 + 0x18) = 0x17;
LAB_00136f30:
        *(ushort *)((long)puVar6 + 9) = uVar4 & 0xf000 | 0x540;
        return puVar6;
      }
      puVar5 = malloc(0x1000);
      if (puVar5 != (void *)0x0) {
        lVar10 = 0;
        *puVar5 = pvVar12;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
        goto LAB_00136f00;
      }
      goto LAB_00136f5c;
    }
  }
  puVar5 = (undefined8 *)FUN_0013ea2c(param_1);
  puVar8 = puVar5;
  if ((puVar5 != (undefined8 *)0x0) && ((param_2 & 1) != 0)) {
    pvVar12 = (void *)param_1[0x266];
    lVar7 = *(long *)((long)pvVar12 + 8);
    puVar6 = pvVar12;
    if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
      puVar6 = malloc(0x1000);
      if (puVar6 == (void *)0x0) {
LAB_00136f5c:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar7 = 0;
      *puVar6 = pvVar12;
      puVar6[1] = 0;
      param_1[0x266] = (long)puVar6;
    }
    *(long *)((long)puVar6 + 8) = lVar7 + 0x20;
    puVar8 = (undefined8 *)((long)puVar6 + lVar7 + 0x10);
    *puVar8 = &PTR_LAB_00152828;
    *(undefined8 **)((long)puVar6 + lVar7 + 0x20) = puVar5;
    *(undefined1 *)((long)puVar6 + lVar7 + 0x18) = 0x2e;
    *(ushort *)((long)puVar6 + lVar7 + 0x19) =
         *(ushort *)((long)puVar6 + lVar7 + 0x19) & 0xf000 | 0x540;
  }
  return puVar8;
}



/* 00136f60 FUN_00136f60 */

void FUN_00136f60(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 ushort *param_5)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  void *pvVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar2 = pvVar5;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar5;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00151398;
  uVar1 = *param_5;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x36;
  uVar7 = param_3[1];
  uVar6 = *param_3;
  uVar4 = *param_4;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = *param_2;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar7;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = uVar6;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x38) = uVar4;
  return;
}



/* 0013702c FUN_0013702c */

void FUN_0013702c(long param_1,undefined8 *param_2)

{
  uint uVar1;
  uint uVar2;
  bool bVar3;
  bool bVar4;
  void *pvVar5;
  size_t __size;
  long lVar6;
  long lVar7;
  ulong uVar8;
  long *plVar9;
  size_t sVar10;
  char *__src;
  
  if (*(int *)(param_2 + 4) == 0) {
    if (*(long *)(param_1 + 0x20) == 2) {
      if (**(short **)(param_1 + 0x18) == 0x3e3e) goto LAB_001374bc;
      goto LAB_00137054;
    }
    if ((*(long *)(param_1 + 0x20) != 1) || ((char)**(short **)(param_1 + 0x18) != '>'))
    goto LAB_00137054;
LAB_001374bc:
    lVar6 = param_2[1];
    pvVar5 = (void *)*param_2;
    *(undefined4 *)(param_2 + 4) = 1;
    uVar8 = lVar6 + 1;
    if ((ulong)param_2[2] < uVar8) {
      sVar10 = param_2[2] * 2;
      if (sVar10 <= lVar6 + 0x3e1U) {
        sVar10 = lVar6 + 0x3e1U;
      }
      param_2[2] = sVar10;
      pvVar5 = realloc(pvVar5,sVar10);
      *param_2 = pvVar5;
      if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
      uVar8 = lVar6 + 1;
    }
    bVar3 = true;
    param_2[1] = uVar8;
    *(undefined1 *)((long)pvVar5 + lVar6) = 0x28;
  }
  else {
LAB_00137054:
    bVar3 = false;
  }
  plVar9 = *(long **)(param_1 + 0x10);
  uVar2 = (uint)*(ushort *)(param_1 + 9) << 10;
  bVar4 = (uVar2 & 0xfc00) != 0x4400;
  uVar1 = 0xf;
  if (bVar4) {
    uVar1 = (int)((uint)*(ushort *)(param_1 + 9) << 0x1a) >> 0x1a;
  }
  if (bVar4) {
    uVar1 = uVar1 + 1;
  }
  if ((uint)((int)((uint)*(ushort *)((long)plVar9 + 9) << 0x1a) >> 0x1a) < uVar1) {
    (**(code **)(*plVar9 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
  }
  else {
    lVar6 = param_2[1];
    pvVar5 = (void *)*param_2;
    uVar8 = lVar6 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
    if ((ulong)param_2[2] < uVar8) {
      sVar10 = param_2[2] * 2;
      if (sVar10 <= lVar6 + 0x3e1U) {
        sVar10 = lVar6 + 0x3e1U;
      }
      param_2[2] = sVar10;
      pvVar5 = realloc(pvVar5,sVar10);
      *param_2 = pvVar5;
      if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
      uVar8 = lVar6 + 1;
    }
    param_2[1] = uVar8;
    lVar7 = *plVar9;
    *(undefined1 *)((long)pvVar5 + lVar6) = 0x28;
    (**(code **)(lVar7 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
    lVar6 = param_2[1];
    pvVar5 = (void *)*param_2;
    uVar8 = lVar6 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
    if ((ulong)param_2[2] < uVar8) {
      sVar10 = param_2[2] * 2;
      if (sVar10 <= lVar6 + 0x3e1U) {
        sVar10 = lVar6 + 0x3e1U;
      }
      param_2[2] = sVar10;
      pvVar5 = realloc(pvVar5,sVar10);
      *param_2 = pvVar5;
      if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
      uVar8 = lVar6 + 1;
    }
    param_2[1] = uVar8;
    *(undefined1 *)((long)pvVar5 + lVar6) = 0x29;
  }
  if ((*(long *)(param_1 + 0x20) == 1) && (__src = *(char **)(param_1 + 0x18), *__src == ',')) {
    sVar10 = 1;
  }
  else {
    lVar6 = param_2[1];
    pvVar5 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar6 + 1U) {
      sVar10 = param_2[2] * 2;
      if (sVar10 <= lVar6 + 0x3e1U) {
        sVar10 = lVar6 + 0x3e1U;
      }
      param_2[2] = sVar10;
      pvVar5 = realloc(pvVar5,sVar10);
      *param_2 = pvVar5;
      if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
    }
    *(undefined1 *)((long)pvVar5 + lVar6) = 0x20;
    param_2[1] = param_2[1] + 1;
    sVar10 = *(size_t *)(param_1 + 0x20);
    if (sVar10 == 0) {
      lVar6 = param_2[1];
      goto LAB_001372a8;
    }
    __src = *(char **)(param_1 + 0x18);
  }
  lVar6 = param_2[1];
  pvVar5 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar6 + sVar10) {
    __size = param_2[2] * 2;
    uVar8 = lVar6 + sVar10 + 0x3e0;
    if (__size <= uVar8) {
      __size = uVar8;
    }
    param_2[2] = __size;
    pvVar5 = realloc(pvVar5,__size);
    *param_2 = pvVar5;
    if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar6 = param_2[1];
  }
  memcpy((void *)((long)pvVar5 + lVar6),__src,sVar10);
  lVar6 = param_2[1] + sVar10;
  param_2[1] = lVar6;
LAB_001372a8:
  pvVar5 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar6 + 1U) {
    sVar10 = param_2[2] * 2;
    if (sVar10 <= lVar6 + 0x3e1U) {
      sVar10 = lVar6 + 0x3e1U;
    }
    param_2[2] = sVar10;
    pvVar5 = realloc(pvVar5,sVar10);
    *param_2 = pvVar5;
    if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar6 = param_2[1];
  }
  *(undefined1 *)((long)pvVar5 + lVar6) = 0x20;
  lVar7 = param_2[1];
  plVar9 = *(long **)(param_1 + 0x28);
  lVar6 = lVar7 + 1;
  param_2[1] = lVar6;
  uVar1 = (int)((uint)*(ushort *)(param_1 + 9) << 0x1a) >> 0x1a;
  if ((uVar2 & 0xffff) == 0x4400) {
    uVar1 = uVar1 + 1;
  }
  if ((uint)((int)((uint)*(ushort *)((long)plVar9 + 9) << 0x1a) >> 0x1a) < uVar1) {
    (**(code **)(*plVar9 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
  }
  else {
    uVar8 = lVar7 + 2;
    pvVar5 = (void *)*param_2;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
    if ((ulong)param_2[2] < uVar8) {
      sVar10 = param_2[2] * 2;
      if (sVar10 <= lVar7 + 0x3e2U) {
        sVar10 = lVar7 + 0x3e2U;
      }
      param_2[2] = sVar10;
      pvVar5 = realloc(pvVar5,sVar10);
      *param_2 = pvVar5;
      if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
      uVar8 = lVar6 + 1;
    }
    lVar7 = *plVar9;
    param_2[1] = uVar8;
    *(undefined1 *)((long)pvVar5 + lVar6) = 0x28;
    (**(code **)(lVar7 + 0x20))(plVar9,param_2);
    if ((*(ushort *)((long)plVar9 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar9 + 0x28))(plVar9,param_2);
    }
    lVar6 = param_2[1];
    pvVar5 = (void *)*param_2;
    uVar8 = lVar6 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
    if ((ulong)param_2[2] < uVar8) {
      sVar10 = param_2[2] * 2;
      if (sVar10 <= lVar6 + 0x3e1U) {
        sVar10 = lVar6 + 0x3e1U;
      }
      param_2[2] = sVar10;
      pvVar5 = realloc(pvVar5,sVar10);
      *param_2 = pvVar5;
      if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
      uVar8 = lVar6 + 1;
    }
    param_2[1] = uVar8;
    *(undefined1 *)((long)pvVar5 + lVar6) = 0x29;
  }
  if (bVar3) {
    lVar6 = param_2[1];
    pvVar5 = (void *)*param_2;
    uVar8 = lVar6 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
    if ((ulong)param_2[2] < uVar8) {
      sVar10 = param_2[2] * 2;
      if (sVar10 <= lVar6 + 0x3e1U) {
        sVar10 = lVar6 + 0x3e1U;
      }
      param_2[2] = sVar10;
      pvVar5 = realloc(pvVar5,sVar10);
      *param_2 = pvVar5;
      if (pvVar5 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar6 = param_2[1];
      uVar8 = lVar6 + 1;
    }
    param_2[1] = uVar8;
    *(undefined1 *)((long)pvVar5 + lVar6) = 0x29;
  }
  return;
}



/* 00137540 FUN_00137540 */

void FUN_00137540(long param_1,undefined8 *param_2,undefined8 *param_3,ushort *param_4)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  void *pvVar5;
  undefined8 uVar6;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar2 = pvVar5;
  if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar5;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00151408;
  uVar1 = *param_4;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x42;
  uVar6 = *param_2;
  uVar4 = *param_3;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = param_2[1];
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = uVar6;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | uVar1 & 0x3f | 0x540;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x30) = uVar4;
  return;
}



/* 00137600 FUN_00137600 */

void FUN_00137600(long param_1,undefined8 *param_2)

{
  void *pvVar1;
  size_t __size;
  long lVar2;
  long lVar3;
  ulong uVar4;
  size_t sVar5;
  long *plVar6;
  void *__src;
  
  sVar5 = *(size_t *)(param_1 + 0x18);
  if (sVar5 != 0) {
    lVar2 = param_2[1];
    pvVar1 = (void *)*param_2;
    __src = *(void **)(param_1 + 0x10);
    if ((ulong)param_2[2] < lVar2 + sVar5) {
      __size = param_2[2] * 2;
      uVar4 = lVar2 + sVar5 + 0x3e0;
      if (__size <= uVar4) {
        __size = uVar4;
      }
      param_2[2] = __size;
      pvVar1 = realloc(pvVar1,__size);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
    }
    memcpy((void *)((long)pvVar1 + lVar2),__src,sVar5);
    param_2[1] = param_2[1] + sVar5;
  }
  plVar6 = *(long **)(param_1 + 0x20);
  if ((ushort)((*(ushort *)((long)plVar6 + 9) & 0x3f) * 4) <
      (ushort)((*(ushort *)(param_1 + 9) & 0x3f) * 4)) {
    (**(code **)(*plVar6 + 0x20))(plVar6,param_2);
    if ((*(ushort *)((long)plVar6 + 9) & 0xc0) != 0x40) {
                    /* WARNING: Could not recover jumptable at 0x001376dc. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      (**(code **)(*plVar6 + 0x28))(plVar6,param_2);
      return;
    }
  }
  else {
    lVar2 = param_2[1];
    pvVar1 = (void *)*param_2;
    uVar4 = lVar2 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
    if ((ulong)param_2[2] < uVar4) {
      sVar5 = param_2[2] * 2;
      if (sVar5 <= lVar2 + 0x3e1U) {
        sVar5 = lVar2 + 0x3e1U;
      }
      param_2[2] = sVar5;
      pvVar1 = realloc(pvVar1,sVar5);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
      uVar4 = lVar2 + 1;
    }
    param_2[1] = uVar4;
    lVar3 = *plVar6;
    *(undefined1 *)((long)pvVar1 + lVar2) = 0x28;
    (**(code **)(lVar3 + 0x20))(plVar6,param_2);
    if ((*(ushort *)((long)plVar6 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar6 + 0x28))(plVar6,param_2);
    }
    lVar2 = param_2[1];
    pvVar1 = (void *)*param_2;
    uVar4 = lVar2 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
    if ((ulong)param_2[2] < uVar4) {
      sVar5 = param_2[2] * 2;
      if (sVar5 <= lVar2 + 0x3e1U) {
        sVar5 = lVar2 + 0x3e1U;
      }
      param_2[2] = sVar5;
      pvVar1 = realloc(pvVar1,sVar5);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
      uVar4 = lVar2 + 1;
    }
    param_2[1] = uVar4;
    *(undefined1 *)((long)pvVar1 + lVar2) = 0x29;
  }
  return;
}



/* 001383c4 FUN_001383c4 */

void FUN_001383c4(long *param_1,undefined8 *param_2)

{
  void *pvVar1;
  size_t sVar2;
  long lVar3;
  ulong uVar4;
  long lVar5;
  long lVar6;
  long *plVar7;
  long lVar8;
  bool bVar9;
  long lVar10;
  
  if (param_1[1] != 0) {
    lVar10 = param_2[1];
    lVar8 = 0;
    bVar9 = true;
    do {
      lVar3 = lVar10;
      if (!bVar9) {
        pvVar1 = (void *)*param_2;
        if ((ulong)param_2[2] < lVar10 + 2U) {
          sVar2 = param_2[2] * 2;
          if (sVar2 <= lVar10 + 0x3e2U) {
            sVar2 = lVar10 + 0x3e2U;
          }
          param_2[2] = sVar2;
          pvVar1 = realloc(pvVar1,sVar2);
          *param_2 = pvVar1;
          if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          lVar3 = param_2[1];
        }
        else {
        }
        *(undefined2 *)((long)pvVar1 + lVar3) = 0x202c;
        lVar3 = param_2[1] + 2;
        param_2[1] = lVar3;
      }
      plVar7 = *(long **)(*param_1 + lVar8 * 8);
      if ((*(ushort *)((long)plVar7 + 9) >> 1 & 0x1f) < 9) {
        (**(code **)(*plVar7 + 0x20))(plVar7,param_2);
        if ((*(ushort *)((long)plVar7 + 9) & 0xc0) != 0x40) {
          (**(code **)(*plVar7 + 0x28))(plVar7,param_2);
        }
      }
      else {
        uVar4 = lVar3 + 1;
        pvVar1 = (void *)*param_2;
        *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
        if ((ulong)param_2[2] < uVar4) {
          sVar2 = param_2[2] * 2;
          if (sVar2 <= lVar3 + 0x3e1U) {
            sVar2 = lVar3 + 0x3e1U;
          }
          param_2[2] = sVar2;
          pvVar1 = realloc(pvVar1,sVar2);
          *param_2 = pvVar1;
          if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          uVar4 = param_2[1] + 1;
          lVar6 = param_2[1];
        }
        else {
          lVar6 = lVar3;
        }
        param_2[1] = uVar4;
        lVar5 = *plVar7;
        *(undefined1 *)((long)pvVar1 + lVar6) = 0x28;
        (**(code **)(lVar5 + 0x20))(plVar7,param_2);
        if ((*(ushort *)((long)plVar7 + 9) & 0xc0) != 0x40) {
          (**(code **)(*plVar7 + 0x28))(plVar7,param_2);
        }
        lVar6 = param_2[1];
        pvVar1 = (void *)*param_2;
        uVar4 = lVar6 + 1;
        *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
        if ((ulong)param_2[2] < uVar4) {
          sVar2 = param_2[2] * 2;
          if (sVar2 <= lVar6 + 0x3e1U) {
            sVar2 = lVar6 + 0x3e1U;
          }
          param_2[2] = sVar2;
          pvVar1 = realloc(pvVar1,sVar2);
          *param_2 = pvVar1;
          if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          lVar6 = param_2[1];
          uVar4 = lVar6 + 1;
        }
        param_2[1] = uVar4;
        *(undefined1 *)((long)pvVar1 + lVar6) = 0x29;
      }
      if (lVar3 == param_2[1]) {
        param_2[1] = lVar10;
      }
      else {
        bVar9 = false;
        lVar10 = param_2[1];
      }
      lVar8 = lVar8 + 1;
    } while (lVar8 != param_1[1]);
  }
  return;
}



/* 001385f4 FUN_001385f4 */

void FUN_001385f4(long param_1,undefined8 *param_2)

{
  char cVar1;
  void *pvVar2;
  long lVar3;
  size_t sVar4;
  long lVar5;
  ulong uVar6;
  long *plVar7;
  
  lVar3 = param_2[1];
  if (*(char *)(param_1 + 0x18) != '\0') {
    pvVar2 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar3 + 2U) {
      sVar4 = param_2[2] * 2;
      if (sVar4 <= lVar3 + 0x3e2U) {
        sVar4 = lVar3 + 0x3e2U;
      }
      param_2[2] = sVar4;
      pvVar2 = realloc(pvVar2,sVar4);
      *param_2 = pvVar2;
      if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined2 *)((long)pvVar2 + lVar3) = 0x3a3a;
    lVar3 = param_2[1] + 2;
    param_2[1] = lVar3;
  }
  pvVar2 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar3 + 6U) {
    sVar4 = param_2[2] * 2;
    if (sVar4 <= lVar3 + 0x3e6U) {
      sVar4 = lVar3 + 0x3e6U;
    }
    param_2[2] = sVar4;
    pvVar2 = realloc(pvVar2,sVar4);
    *param_2 = pvVar2;
    if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined2 *)((undefined4 *)((long)pvVar2 + lVar3) + 1) = 0x6574;
  *(undefined4 *)((long)pvVar2 + lVar3) = 0x656c6564;
  lVar5 = param_2[1];
  cVar1 = *(char *)(param_1 + 0x19);
  lVar3 = lVar5 + 6;
  param_2[1] = lVar3;
  if (cVar1 != '\0') {
    pvVar2 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar5 + 8U) {
      sVar4 = param_2[2] * 2;
      if (sVar4 <= lVar5 + 1000U) {
        sVar4 = lVar5 + 1000U;
      }
      param_2[2] = sVar4;
      pvVar2 = realloc(pvVar2,sVar4);
      *param_2 = pvVar2;
      if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    *(undefined2 *)((long)pvVar2 + lVar3) = 0x5d5b;
    lVar3 = param_2[1] + 2;
    param_2[1] = lVar3;
  }
  uVar6 = lVar3 + 1;
  pvVar2 = (void *)*param_2;
  if ((ulong)param_2[2] < uVar6) {
    sVar4 = param_2[2] * 2;
    if (sVar4 <= lVar3 + 0x3e1U) {
      sVar4 = lVar3 + 0x3e1U;
    }
    param_2[2] = sVar4;
    pvVar2 = realloc(pvVar2,sVar4);
    *param_2 = pvVar2;
    if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
    uVar6 = lVar3 + 1;
  }
  param_2[1] = uVar6;
  *(undefined1 *)((long)pvVar2 + lVar3) = 0x20;
  plVar7 = *(long **)(param_1 + 0x10);
  (**(code **)(*plVar7 + 0x20))(plVar7,param_2);
  if ((*(ushort *)((long)plVar7 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x001387b0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar7 + 0x28))(plVar7,param_2);
  return;
}



/* 001394b8 FUN_001394b8 */

undefined8 * FUN_001394b8(long *param_1,undefined8 param_2,undefined8 param_3)

{
  char *pcVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  undefined1 auVar6 [16];
  
  auVar6 = FUN_0012de0c(param_1,1);
  if (((auVar6._8_8_ == 0) || (pcVar1 = (char *)*param_1, pcVar1 == (char *)param_1[1])) ||
     (*pcVar1 != 'E')) {
    puVar4 = (undefined8 *)0x0;
  }
  else {
    pvVar5 = (void *)param_1[0x266];
    *param_1 = (long)(pcVar1 + 1);
    lVar3 = *(long *)((long)pvVar5 + 8);
    puVar2 = pvVar5;
    if (lVar3 - 0xfc0U < 0xfffffffffffff00f || lVar3 == -0x31) {
      puVar2 = malloc(0x1000);
      if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar3 = 0;
      *puVar2 = pvVar5;
      puVar2[1] = 0;
      param_1[0x266] = (long)puVar2;
    }
    *(long *)((long)puVar2 + 8) = lVar3 + 0x30;
    puVar4 = (undefined8 *)((long)puVar2 + lVar3 + 0x10);
    *puVar4 = &PTR_LAB_001518d8;
    *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x4d;
    *(undefined1 (*) [16])((long)puVar2 + lVar3 + 0x30) = auVar6;
    *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = param_2;
    *(undefined8 *)((long)puVar2 + lVar3 + 0x28) = param_3;
    *(ushort *)((long)puVar2 + lVar3 + 0x19) =
         *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | 0x540;
  }
  return puVar4;
}



/* 001395ac FUN_001395ac */

void FUN_001395ac(long param_1,int *param_2)

{
  int iVar1;
  undefined8 *puVar2;
  long lVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar4 + 8);
  puVar2 = pvVar4;
  if (lVar3 - 0xfe0U < 0xfffffffffffff00f || lVar3 == -0x11) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar4;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  iVar1 = *param_2;
  *(long *)((long)puVar2 + 8) = lVar3 + 0x10;
  puVar2 = (undefined8 *)(lVar3 + 0x10 + (long)puVar2);
  *(undefined1 *)(puVar2 + 1) = 0x49;
  *puVar2 = &PTR_LAB_00151948;
  *(ushort *)((long)puVar2 + 9) = *(ushort *)((long)puVar2 + 9) & 0xf000 | 0x540;
  *(bool *)((long)puVar2 + 0xb) = iVar1 != 0;
  return;
}



/* 00139654 FUN_00139654 */

void FUN_00139654(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00151b08;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x4a;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 001396f4 FUN_001396f4 */

undefined8 * FUN_001396f4(long param_1,char *param_2)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x20;
  sVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 8;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 001397a0 FUN_001397a0 */

undefined8 * FUN_001397a0(long *param_1,long param_2)

{
  short *psVar1;
  undefined1 uVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  char *pcVar5;
  long lVar6;
  long *plVar7;
  long lVar8;
  uint __c;
  char cVar9;
  long lVar10;
  byte *pbVar11;
  ulong uVar12;
  char *pcVar13;
  byte *pbVar14;
  byte *pbVar15;
  void *pvVar16;
  byte *pbVar17;
  size_t sVar18;
  long lVar19;
  long *plVar20;
  long *plVar21;
  byte *local_110;
  long lStack_108;
  long local_100;
  undefined1 local_f8 [16];
  long local_e8;
  undefined1 local_e0 [16];
  long *local_d0;
  ulong uStack_c8;
  undefined8 *local_c0;
  undefined8 *puStack_b8;
  undefined1 *local_b0;
  undefined8 local_a8;
  undefined8 uStack_a0;
  undefined8 local_98;
  undefined8 uStack_90;
  undefined8 local_88;
  undefined8 uStack_80;
  undefined8 local_78;
  undefined8 uStack_70;
  undefined1 auStack_68 [8];
  
  if (param_2 != 0) {
    param_1[0x54] = param_1[0x53];
  }
  psVar1 = (short *)*param_1;
  pbVar14 = (byte *)param_1[1];
  if ((ulong)((long)pbVar14 - (long)psVar1) < 2) {
    return (undefined8 *)0x0;
  }
  if (*psVar1 == 0x7455) {
    pbVar11 = (byte *)(psVar1 + 1);
    *param_1 = (long)pbVar11;
    if (pbVar14 == pbVar11) {
      return (undefined8 *)0x0;
    }
    if (*pbVar11 - 0x3a < 0xfffffff6) {
      pbVar17 = (byte *)0x0;
      lVar10 = 0;
    }
    else {
      pbVar17 = (byte *)(psVar1 + 1);
      pbVar15 = pbVar11;
      do {
        if (*pbVar15 - 0x3a < 0xfffffff6) goto LAB_00139a04;
        pbVar15 = pbVar15 + 1;
        pbVar17 = pbVar17 + 1;
        *param_1 = (long)pbVar15;
      } while (pbVar15 != pbVar14);
      pbVar17 = pbVar14;
      pbVar15 = pbVar14;
LAB_00139a04:
      lVar10 = (long)pbVar17 - (long)pbVar11;
      pbVar17 = pbVar11;
      pbVar11 = pbVar15;
    }
    if (pbVar11 == pbVar14) {
      return (undefined8 *)0x0;
    }
    if (*pbVar11 != 0x5f) {
      return (undefined8 *)0x0;
    }
    pvVar16 = (void *)param_1[0x266];
    *param_1 = (long)(pbVar11 + 1);
    lVar19 = *(long *)((long)pvVar16 + 8);
    puVar3 = pvVar16;
    if (lVar19 - 0xfd0U < 0xfffffffffffff00f || lVar19 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) {
LAB_00139edc:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar19 = 0;
      *puVar3 = pvVar16;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar19 + 0x20;
    puVar4 = (undefined8 *)((long)puVar3 + lVar19 + 0x10);
    *puVar4 = &PTR_LAB_00151b78;
    *(byte **)((long)puVar3 + lVar19 + 0x20) = pbVar17;
    *(long *)((long)puVar3 + lVar19 + 0x28) = lVar10;
    *(undefined1 *)((long)puVar3 + lVar19 + 0x18) = 0x33;
    *(ushort *)((long)puVar3 + lVar19 + 0x19) =
         *(ushort *)((long)puVar3 + lVar19 + 0x19) & 0xf000 | 0x540;
    return puVar4;
  }
  if (*psVar1 != 0x6c55) {
    if (*psVar1 != 0x6255) {
      return (undefined8 *)0x0;
    }
    pbVar11 = (byte *)(psVar1 + 1);
    *param_1 = (long)pbVar11;
    if (pbVar14 == pbVar11) {
      return (undefined8 *)0x0;
    }
    if (0xfffffff5 < *pbVar11 - 0x3a) {
      while (0xfffffff5 < *pbVar11 - 0x3a) {
        pbVar11 = pbVar11 + 1;
        *param_1 = (long)pbVar11;
        if (pbVar11 == pbVar14) {
          return (undefined8 *)0x0;
        }
      }
    }
    if (pbVar11 == pbVar14) {
      return (undefined8 *)0x0;
    }
    if (*pbVar11 != 0x5f) {
      return (undefined8 *)0x0;
    }
    pvVar16 = (void *)param_1[0x266];
    *param_1 = (long)(pbVar11 + 1);
    lVar10 = *(long *)((long)pvVar16 + 8);
    puVar3 = pvVar16;
    if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
      puVar3 = malloc(0x1000);
      if (puVar3 == (void *)0x0) goto LAB_00139edc;
      lVar10 = 0;
      *puVar3 = pvVar16;
      puVar3[1] = 0;
      param_1[0x266] = (long)puVar3;
    }
    *(long *)((long)puVar3 + 8) = lVar10 + 0x20;
    puVar4 = (undefined8 *)((long)puVar3 + lVar10 + 0x10);
    *puVar4 = &PTR_LAB_00150e68;
    *(undefined1 *)((long)puVar3 + lVar10 + 0x18) = 8;
    *(ushort *)((long)puVar3 + lVar10 + 0x19) =
         *(ushort *)((long)puVar3 + lVar10 + 0x19) & 0xf000 | 0x540;
    *(char **)((long)puVar3 + lVar10 + 0x20) = "\'block-literal\'";
    *(undefined8 *)((long)puVar3 + lVar10 + 0x28) = 0xf;
    return puVar4;
  }
  plVar21 = (long *)param_1[0x54];
  plVar20 = (long *)param_1[0x53];
  *param_1 = (long)(psVar1 + 1);
  lVar10 = param_1[0x62];
  sVar18 = (long)plVar21 - (long)plVar20;
  uStack_c8 = (long)sVar18 >> 3;
  local_b0 = auStack_68;
  param_1[0x62] = uStack_c8;
  uStack_a0 = 0;
  local_a8 = 0;
  uStack_90 = 0;
  local_98 = 0;
  uStack_80 = 0;
  local_88 = 0;
  uStack_70 = 0;
  local_78 = 0;
  local_d0 = param_1;
  local_c0 = &local_a8;
  puStack_b8 = &local_a8;
  if (plVar21 == (long *)param_1[0x55]) {
    if (plVar20 == param_1 + 0x56) {
      pvVar16 = malloc(sVar18 * 2);
      if (pvVar16 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar21 != plVar20) {
        memmove(pvVar16,plVar20,sVar18);
      }
      param_1[0x53] = (long)pvVar16;
    }
    else {
      pvVar16 = realloc(plVar20,sVar18 * 2);
      param_1[0x53] = (long)pvVar16;
      if (pvVar16 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    plVar21 = (long *)((long)pvVar16 + sVar18);
    param_1[0x54] = (long)plVar21;
    param_1[0x55] = (long)((long)pvVar16 + ((long)sVar18 >> 2) * 8);
  }
  param_1[0x54] = (long)(plVar21 + 1);
  *plVar21 = (long)&local_c0;
  pcVar5 = (char *)*param_1;
  lVar19 = param_1[2];
  lVar8 = param_1[3];
  uVar12 = param_1[1] - (long)pcVar5;
  if (uVar12 != 0) {
    plVar21 = param_1 + 5;
    while (*pcVar5 == 'T') {
      if (uVar12 < 2) {
        __c = 0;
      }
      else {
        __c = (uint)(byte)pcVar5[1];
      }
      pcVar5 = memchr("yptnk",__c,5);
      if ((pcVar5 == (char *)0x0) || (pcVar5 == "")) break;
                    /* try { // try from 00139b7c to 00139b87 has its CatchHandler @ 00139f00 */
      lVar6 = FUN_0013aab4(param_1,&local_c0);
      puVar3 = (undefined8 *)0x0;
      if (lVar6 == 0) goto LAB_00139e44;
      plVar20 = (long *)param_1[3];
      if (plVar20 == (long *)param_1[4]) {
        plVar7 = (long *)param_1[2];
        sVar18 = (long)plVar20 - (long)plVar7;
        if (plVar7 == plVar21) {
          pvVar16 = malloc(sVar18 * 2);
          if (pvVar16 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar20 != plVar21) {
            memcpy(pvVar16,plVar21,sVar18);
          }
          param_1[2] = (long)pvVar16;
        }
        else {
          pvVar16 = realloc(plVar7,sVar18 * 2);
          param_1[2] = (long)pvVar16;
          if (pvVar16 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar20 = (long *)((long)pvVar16 + sVar18);
        param_1[3] = (long)plVar20;
        param_1[4] = (long)((long)pvVar16 + ((long)sVar18 >> 2) * 8);
      }
      param_1[3] = (long)(plVar20 + 1);
      *plVar20 = lVar6;
      pcVar5 = (char *)*param_1;
      uVar12 = param_1[1] - (long)pcVar5;
      if (uVar12 == 0) break;
    }
  }
                    /* try { // try from 00139be0 to 00139bf3 has its CatchHandler @ 00139efc */
  lVar19 = lVar8 - lVar19 >> 3;
  local_e0 = FUN_00130060(param_1,lVar19);
  if (local_e0._8_8_ == 0) {
    if (param_1[0x54] == param_1[0x53]) {
                    /* try { // try from 00139ebc to 00139edb has its CatchHandler @ 00139efc */
                    /* WARNING: Subroutine does not return */
      FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0x82,
                   "Popping empty vector!");
    }
    param_1[0x54] = param_1[0x54] + -8;
  }
  pcVar5 = (char *)*param_1;
  pcVar13 = (char *)param_1[1];
  local_e8 = 0;
  if (pcVar5 == pcVar13) {
LAB_00139c7c:
    plVar21 = param_1 + 5;
    do {
                    /* try { // try from 00139c90 to 00139c97 has its CatchHandler @ 00139f04 */
      lVar8 = FUN_0012df4c(param_1);
      puVar3 = (undefined8 *)0x0;
      if (lVar8 == 0) goto LAB_00139e44;
      plVar20 = (long *)param_1[3];
      if (plVar20 == (long *)param_1[4]) {
        plVar7 = (long *)param_1[2];
        sVar18 = (long)plVar20 - (long)plVar7;
        if (plVar7 == plVar21) {
          pvVar16 = malloc(sVar18 * 2);
          if (pvVar16 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar20 != plVar21) {
            memcpy(pvVar16,plVar21,sVar18);
          }
          param_1[2] = (long)pvVar16;
        }
        else {
          pvVar16 = realloc(plVar7,sVar18 * 2);
          param_1[2] = (long)pvVar16;
          if (pvVar16 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar20 = (long *)((long)pvVar16 + sVar18);
        param_1[3] = (long)plVar20;
        param_1[4] = (long)((long)pvVar16 + ((long)sVar18 >> 2) * 8);
      }
      param_1[3] = (long)(plVar20 + 1);
      *plVar20 = lVar8;
      if ((char *)param_1[1] == (char *)*param_1) {
        cVar9 = '\0';
      }
      else {
        cVar9 = *(char *)*param_1;
        if (cVar9 == 'E') break;
      }
    } while (cVar9 != 'Q');
  }
  else {
    if (*pcVar5 == 'Q') {
      uVar2 = *(undefined1 *)((long)param_1 + 0x30a);
      *param_1 = (long)(pcVar5 + 1);
      *(undefined1 *)((long)param_1 + 0x30a) = 1;
                    /* try { // try from 00139c44 to 00139c4b has its CatchHandler @ 00139ee8 */
      local_e8 = FUN_00132ffc(param_1);
      *(undefined1 *)((long)param_1 + 0x30a) = uVar2;
      puVar3 = (undefined8 *)0x0;
      if (local_e8 == 0) goto LAB_00139e44;
      pcVar5 = (char *)*param_1;
      pcVar13 = (char *)param_1[1];
    }
    if ((pcVar13 == pcVar5) || (*pcVar5 != 'v')) goto LAB_00139c7c;
    *param_1 = (long)(pcVar5 + 1);
  }
                    /* try { // try from 00139d34 to 00139d3f has its CatchHandler @ 00139ef4 */
  local_f8 = FUN_00130060(param_1,lVar19);
  pbVar14 = (byte *)*param_1;
  pbVar11 = (byte *)param_1[1];
  local_100 = 0;
  if (pbVar14 != pbVar11) {
    if (*pbVar14 == 0x51) {
      uVar2 = *(undefined1 *)((long)param_1 + 0x30a);
      *param_1 = (long)(pbVar14 + 1);
      *(undefined1 *)((long)param_1 + 0x30a) = 1;
                    /* try { // try from 00139d74 to 00139d7b has its CatchHandler @ 00139ee4 */
      local_100 = FUN_00132ffc(param_1);
      *(undefined1 *)((long)param_1 + 0x30a) = uVar2;
      puVar3 = (undefined8 *)0x0;
      if (local_100 == 0) goto LAB_00139e44;
      pbVar14 = (byte *)*param_1;
      pbVar11 = (byte *)param_1[1];
    }
    if ((pbVar14 != pbVar11) && (*pbVar14 == 0x45)) {
      pbVar14 = pbVar14 + 1;
      *param_1 = (long)pbVar14;
      if (pbVar11 != pbVar14) {
        pbVar17 = pbVar14;
        if (*pbVar14 - 0x3a < 0xfffffff6) {
          lStack_108 = 0;
          pbVar14 = (byte *)0x0;
        }
        else {
          do {
            if (*pbVar17 - 0x3a < 0xfffffff6) goto LAB_00139df4;
            pbVar17 = pbVar17 + 1;
            *param_1 = (long)pbVar17;
          } while (pbVar17 != pbVar11);
          pbVar17 = pbVar11;
LAB_00139df4:
          lStack_108 = (long)pbVar17 - (long)pbVar14;
        }
        local_110 = pbVar14;
        if ((pbVar17 != pbVar11) && (*pbVar17 == 0x5f)) {
          *param_1 = (long)(pbVar17 + 1);
          puVar3 = (undefined8 *)
                   FUN_0013b420(param_1,local_e0,&local_e8,local_f8,&local_100,&local_110);
          goto LAB_00139e44;
        }
      }
    }
  }
  puVar3 = (undefined8 *)0x0;
LAB_00139e44:
  if ((ulong)(local_d0[0x54] - local_d0[0x53] >> 3) < uStack_c8) {
                    /* try { // try from 00139e98 to 00139eb7 has its CatchHandler @ 00139ef8 */
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0xa4f,
                 &DAT_001128c8);
  }
  local_d0[0x54] = local_d0[0x53] + uStack_c8 * 8;
  if (local_c0 != &local_a8) {
    free(local_c0);
  }
  param_1[0x62] = lVar10;
  return puVar3;
}



/* 00139f20 FUN_00139f20 */

void FUN_00139f20(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00151ef8;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x4b;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 00139fc0 FUN_00139fc0 */

void FUN_00139fc0(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00151f68;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x4c;
  uVar5 = param_3[1];
  uVar4 = *param_3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 0013a06c FUN_0013a06c */

void FUN_0013a06c(long param_1,undefined8 *param_2)

{
  void *pvVar1;
  long lVar2;
  size_t sVar3;
  ulong uVar4;
  ulong uVar5;
  size_t sVar6;
  void *pvVar7;
  char *__src;
  ulong *puVar8;
  
  if (3 < *(ulong *)(param_1 + 0x18)) {
    lVar2 = param_2[1];
    pvVar1 = (void *)*param_2;
    uVar5 = lVar2 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
    if ((ulong)param_2[2] < uVar5) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar2 + 0x3e1U) {
        sVar6 = lVar2 + 0x3e1U;
      }
      param_2[2] = sVar6;
      pvVar1 = realloc(pvVar1,sVar6);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
      uVar5 = lVar2 + 1;
    }
    param_2[1] = uVar5;
    *(undefined1 *)((long)pvVar1 + lVar2) = 0x28;
    sVar6 = *(size_t *)(param_1 + 0x18);
    lVar2 = param_2[1];
    if (sVar6 != 0) {
      pvVar7 = *(void **)(param_1 + 0x10);
      pvVar1 = (void *)*param_2;
      if ((ulong)param_2[2] < lVar2 + sVar6) {
        sVar3 = param_2[2] * 2;
        uVar5 = lVar2 + sVar6 + 0x3e0;
        if (sVar3 <= uVar5) {
          sVar3 = uVar5;
        }
        param_2[2] = sVar3;
        pvVar1 = realloc(pvVar1,sVar3);
        *param_2 = pvVar1;
        if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          abort();
        }
        lVar2 = param_2[1];
      }
      memcpy((void *)((long)pvVar1 + lVar2),pvVar7,sVar6);
      lVar2 = param_2[1] + sVar6;
      param_2[1] = lVar2;
    }
    uVar5 = lVar2 + 1;
    pvVar1 = (void *)*param_2;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
    if ((ulong)param_2[2] < uVar5) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar2 + 0x3e1U) {
        sVar6 = lVar2 + 0x3e1U;
      }
      param_2[2] = sVar6;
      pvVar1 = realloc(pvVar1,sVar6);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
      uVar5 = lVar2 + 1;
    }
    param_2[1] = uVar5;
    *(undefined1 *)((long)pvVar1 + lVar2) = 0x29;
  }
  __src = *(char **)(param_1 + 0x20);
  if (*__src == 'n') {
    pvVar1 = (void *)*param_2;
    puVar8 = param_2 + 1;
    uVar4 = *puVar8;
    uVar5 = uVar4 + 1;
    if ((ulong)param_2[2] < uVar5) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= uVar4 + 0x3e1) {
        sVar6 = uVar4 + 0x3e1;
      }
      param_2[2] = sVar6;
      pvVar1 = realloc(pvVar1,sVar6);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      uVar4 = *puVar8;
      uVar5 = uVar4 + 1;
    }
    *puVar8 = uVar5;
    *(undefined1 *)((long)pvVar1 + uVar4) = 0x2d;
    sVar6 = *(long *)(param_1 + 0x28) - 1;
    if (sVar6 == 0) goto LAB_0013a2bc;
    uVar5 = param_2[1];
    pvVar1 = (void *)*param_2;
    lVar2 = *(long *)(param_1 + 0x20);
    if ((ulong)param_2[2] < uVar5 + sVar6) {
      sVar3 = param_2[2] * 2;
      uVar5 = uVar5 + sVar6 + 0x3e0;
      if (sVar3 <= uVar5) {
        sVar3 = uVar5;
      }
      param_2[2] = sVar3;
      pvVar1 = realloc(pvVar1,sVar3);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      uVar5 = *puVar8;
    }
    pvVar1 = (void *)((long)pvVar1 + uVar5);
    __src = (char *)(lVar2 + 1);
  }
  else {
    sVar6 = *(size_t *)(param_1 + 0x28);
    if (sVar6 == 0) goto LAB_0013a2bc;
    pvVar1 = (void *)*param_2;
    lVar2 = param_2[1];
    if ((ulong)param_2[2] < lVar2 + sVar6) {
      sVar3 = param_2[2] * 2;
      uVar5 = lVar2 + sVar6 + 0x3e0;
      if (sVar3 <= uVar5) {
        sVar3 = uVar5;
      }
      param_2[2] = sVar3;
      pvVar1 = realloc(pvVar1,sVar3);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
    }
    pvVar1 = (void *)((long)pvVar1 + lVar2);
  }
  memcpy(pvVar1,__src,sVar6);
  param_2[1] = param_2[1] + sVar6;
LAB_0013a2bc:
  uVar5 = *(ulong *)(param_1 + 0x18);
  if ((uVar5 < 4) && (uVar5 != 0)) {
    lVar2 = param_2[1];
    pvVar1 = (void *)*param_2;
    pvVar7 = *(void **)(param_1 + 0x10);
    if ((ulong)param_2[2] < lVar2 + uVar5) {
      sVar6 = param_2[2] * 2;
      uVar4 = lVar2 + uVar5 + 0x3e0;
      if (sVar6 <= uVar4) {
        sVar6 = uVar4;
      }
      param_2[2] = sVar6;
      pvVar1 = realloc(pvVar1,sVar6);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
    }
    memcpy((void *)((long)pvVar1 + lVar2),pvVar7,uVar5);
    param_2[1] = param_2[1] + uVar5;
  }
  return;
}



/* 0013aab4 FUN_0013aab4 */

undefined8 * FUN_0013aab4(long *param_1,undefined8 *param_2)

{
  short *psVar1;
  int iVar2;
  undefined8 *puVar3;
  undefined8 *puVar4;
  long lVar5;
  long *__ptr;
  ushort uVar6;
  long lVar7;
  char *pcVar8;
  long lVar9;
  undefined1 uVar10;
  char *pcVar11;
  size_t sVar12;
  void *pvVar13;
  long *plVar14;
  undefined8 *puVar15;
  long *plVar16;
  undefined8 *puVar17;
  undefined1 auVar18 [16];
  long *local_c8;
  ulong uStack_c0;
  undefined8 *local_b8;
  undefined8 *puStack_b0;
  long local_a8;
  undefined8 local_a0;
  undefined8 uStack_98;
  undefined8 uStack_90;
  undefined8 uStack_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  
  psVar1 = (short *)*param_1;
  if ((ulong)(param_1[1] - (long)psVar1) < 2) {
LAB_0013aae8:
    puVar3 = (undefined8 *)0x0;
  }
  else {
    if (*psVar1 == 0x7954) {
      lVar9 = param_1[99];
      pvVar13 = (void *)param_1[0x266];
      *param_1 = (long)(psVar1 + 1);
      *(int *)(param_1 + 99) = (int)lVar9 + 1;
      lVar7 = *(long *)((long)pvVar13 + 8);
      puVar4 = pvVar13;
      if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
        puVar4 = malloc(0x1000);
        if (puVar4 == (void *)0x0) goto LAB_0013b3b8;
        lVar7 = 0;
        *puVar4 = pvVar13;
        puVar4[1] = 0;
        param_1[0x266] = (long)puVar4;
      }
      *(long *)((long)puVar4 + 8) = lVar7 + 0x20;
      puVar17 = (undefined8 *)((long)puVar4 + lVar7 + 0x10);
      *puVar17 = &PTR_LAB_00151be8;
      *(undefined4 *)((long)puVar4 + lVar7 + 0x1c) = 0;
      *(int *)((long)puVar4 + lVar7 + 0x20) = (int)lVar9;
      *(undefined1 *)((long)puVar4 + lVar7 + 0x18) = 0x21;
      *(ushort *)((long)puVar4 + lVar7 + 0x19) =
           *(ushort *)((long)puVar4 + lVar7 + 0x19) & 0xf000 | 0x540;
      if (param_2 != (undefined8 *)0x0) {
        puVar4 = (undefined8 *)param_2[1];
        if (puVar4 == (undefined8 *)param_2[2]) {
          puVar3 = (undefined8 *)*param_2;
          sVar12 = (long)puVar4 - (long)puVar3;
          if (puVar3 == param_2 + 3) {
            pvVar13 = malloc(sVar12 * 2);
            if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (puVar4 != puVar3) {
              memmove(pvVar13,puVar3,sVar12);
            }
            *param_2 = pvVar13;
          }
          else {
            pvVar13 = realloc(puVar3,sVar12 * 2);
            *param_2 = pvVar13;
            if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          puVar4 = (undefined8 *)((long)pvVar13 + sVar12);
          param_2[1] = puVar4;
          param_2[2] = (void *)((long)pvVar13 + ((long)sVar12 >> 2) * 8);
        }
        param_2[1] = puVar4 + 1;
        *puVar4 = puVar17;
      }
      pvVar13 = (void *)param_1[0x266];
      lVar9 = *(long *)((long)pvVar13 + 8);
      puVar4 = pvVar13;
      if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
        puVar4 = malloc(0x1000);
        if (puVar4 == (void *)0x0) {
LAB_0013b3b8:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar9 = 0;
        *puVar4 = pvVar13;
        puVar4[1] = 0;
        param_1[0x266] = (long)puVar4;
      }
      *(long *)((long)puVar4 + 8) = lVar9 + 0x20;
      puVar3 = (undefined8 *)((long)puVar4 + lVar9 + 0x10);
      *puVar3 = &PTR_LAB_00151c58;
      uVar6 = *(ushort *)((long)puVar4 + lVar9 + 0x19);
      uVar10 = 0x23;
      *(undefined8 **)((long)puVar4 + lVar9 + 0x20) = puVar17;
    }
    else if (*psVar1 == 0x6b54) {
      *param_1 = (long)(psVar1 + 1);
      lVar9 = FUN_0012f48c(param_1,0);
      if (lVar9 == 0) {
        return (undefined8 *)0x0;
      }
      lVar7 = param_1[99];
      pvVar13 = (void *)param_1[0x266];
      *(int *)(param_1 + 99) = (int)lVar7 + 1;
      lVar5 = *(long *)((long)pvVar13 + 8);
      puVar4 = pvVar13;
      if (lVar5 - 0xfd0U < 0xfffffffffffff00f || lVar5 == -0x21) {
        puVar4 = malloc(0x1000);
        if (puVar4 == (void *)0x0) goto LAB_0013b3b8;
        lVar5 = 0;
        *puVar4 = pvVar13;
        puVar4[1] = 0;
        param_1[0x266] = (long)puVar4;
      }
      *(long *)((long)puVar4 + 8) = lVar5 + 0x20;
      puVar17 = (undefined8 *)((long)puVar4 + lVar5 + 0x10);
      *puVar17 = &PTR_LAB_00151be8;
      *(undefined4 *)((long)puVar4 + lVar5 + 0x1c) = 0;
      *(int *)((long)puVar4 + lVar5 + 0x20) = (int)lVar7;
      *(undefined1 *)((long)puVar4 + lVar5 + 0x18) = 0x21;
      *(ushort *)((long)puVar4 + lVar5 + 0x19) =
           *(ushort *)((long)puVar4 + lVar5 + 0x19) & 0xf000 | 0x540;
      if (param_2 != (undefined8 *)0x0) {
        puVar4 = (undefined8 *)param_2[1];
        if (puVar4 == (undefined8 *)param_2[2]) {
          puVar15 = param_2 + 3;
          puVar3 = (undefined8 *)*param_2;
          sVar12 = (long)puVar4 - (long)puVar3;
          if (puVar3 == puVar15) {
            pvVar13 = malloc(sVar12 * 2);
            if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (puVar4 != puVar15) {
              memcpy(pvVar13,puVar15,sVar12);
            }
            *param_2 = pvVar13;
          }
          else {
            pvVar13 = realloc(puVar3,sVar12 * 2);
            *param_2 = pvVar13;
            if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          puVar4 = (undefined8 *)((long)pvVar13 + sVar12);
          param_2[1] = puVar4;
          param_2[2] = (void *)((long)pvVar13 + ((long)sVar12 >> 2) * 8);
        }
        param_2[1] = puVar4 + 1;
        *puVar4 = puVar17;
      }
      pvVar13 = (void *)param_1[0x266];
      lVar7 = *(long *)((long)pvVar13 + 8);
      puVar4 = pvVar13;
      if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
        puVar4 = malloc(0x1000);
        if (puVar4 == (void *)0x0) goto LAB_0013b3b8;
        lVar7 = 0;
        *puVar4 = pvVar13;
        puVar4[1] = 0;
        param_1[0x266] = (long)puVar4;
      }
      *(long *)((long)puVar4 + 8) = lVar7 + 0x20;
      puVar3 = (undefined8 *)((long)puVar4 + lVar7 + 0x10);
      *puVar3 = &PTR_LAB_00151cc8;
      uVar6 = *(ushort *)((long)puVar4 + lVar7 + 0x19);
      uVar10 = 0x24;
      *(long *)((long)puVar4 + lVar7 + 0x20) = lVar9;
      *(undefined8 **)((long)puVar4 + lVar7 + 0x28) = puVar17;
    }
    else {
      if (*psVar1 != 0x6e54) {
        if (*psVar1 == 0x7454) {
          lVar9 = param_1[100];
          pvVar13 = (void *)param_1[0x266];
          *param_1 = (long)(psVar1 + 1);
          *(int *)(param_1 + 100) = (int)lVar9 + 1;
          lVar7 = *(long *)((long)pvVar13 + 8);
          puVar4 = pvVar13;
          if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
            puVar4 = malloc(0x1000);
            if (puVar4 == (void *)0x0) goto LAB_0013b3b8;
            lVar7 = 0;
            *puVar4 = pvVar13;
            puVar4[1] = 0;
            param_1[0x266] = (long)puVar4;
          }
          *(long *)((long)puVar4 + 8) = lVar7 + 0x20;
          puVar17 = (undefined8 *)((long)puVar4 + lVar7 + 0x10);
          *puVar17 = &PTR_LAB_00151be8;
          *(undefined1 *)((long)puVar4 + lVar7 + 0x18) = 0x21;
          *(undefined4 *)((long)puVar4 + lVar7 + 0x1c) = 2;
          *(int *)((long)puVar4 + lVar7 + 0x20) = (int)lVar9;
          *(ushort *)((long)puVar4 + lVar7 + 0x19) =
               *(ushort *)((long)puVar4 + lVar7 + 0x19) & 0xf000 | 0x540;
          if (param_2 != (undefined8 *)0x0) {
            puVar4 = (undefined8 *)param_2[1];
            if (puVar4 == (undefined8 *)param_2[2]) {
              puVar15 = param_2 + 3;
              puVar3 = (undefined8 *)*param_2;
              sVar12 = (long)puVar4 - (long)puVar3;
              if (puVar3 == puVar15) {
                pvVar13 = malloc(sVar12 * 2);
                if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                if (puVar4 != puVar15) {
                  memcpy(pvVar13,puVar15,sVar12);
                }
                *param_2 = pvVar13;
              }
              else {
                pvVar13 = realloc(puVar3,sVar12 * 2);
                *param_2 = pvVar13;
                if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
              }
              puVar4 = (undefined8 *)((long)pvVar13 + sVar12);
              param_2[1] = puVar4;
              param_2[2] = (void *)((long)pvVar13 + ((long)sVar12 >> 2) * 8);
            }
            param_2[1] = puVar4 + 1;
            *puVar4 = puVar17;
          }
          plVar16 = (long *)param_1[0x54];
          plVar14 = (long *)param_1[0x53];
          local_a8 = (long)register0x00000008 + -0x60;
          sVar12 = (long)plVar16 - (long)plVar14;
          lVar9 = param_1[2];
          lVar7 = param_1[3];
          uStack_c0 = (long)sVar12 >> 3;
          uStack_98 = 0;
          local_a0 = 0;
          uStack_88 = 0;
          uStack_90 = 0;
          uStack_78 = 0;
          local_80 = 0;
          uStack_68 = 0;
          uStack_70 = 0;
          local_c8 = param_1;
          local_b8 = &local_a0;
          puStack_b0 = &local_a0;
          if (plVar16 == (long *)param_1[0x55]) {
            if (plVar14 == param_1 + 0x56) {
              pvVar13 = malloc(sVar12 * 2);
              if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
              if (plVar16 != plVar14) {
                memmove(pvVar13,plVar14,sVar12);
              }
              param_1[0x53] = (long)pvVar13;
            }
            else {
              pvVar13 = realloc(plVar14,sVar12 * 2);
              param_1[0x53] = (long)pvVar13;
              if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                abort();
              }
            }
            plVar16 = (long *)((long)pvVar13 + sVar12);
            param_1[0x54] = (long)plVar16;
            param_1[0x55] = (long)((long)pvVar13 + ((long)sVar12 >> 2) * 8);
          }
          param_1[0x54] = (long)(plVar16 + 1);
          *plVar16 = (long)&local_b8;
          plVar16 = param_1 + 5;
          pcVar8 = (char *)*param_1;
          pcVar11 = (char *)param_1[1];
          do {
            if ((pcVar8 != pcVar11) && (*pcVar8 == 'E')) {
              lVar5 = 0;
              goto LAB_0013b2f0;
            }
                    /* try { // try from 0013b1fc to 0013b207 has its CatchHandler @ 0013b40c */
            lVar5 = FUN_0013aab4(param_1,&local_b8);
            puVar4 = (undefined8 *)0x0;
            if (lVar5 == 0) goto LAB_0013b378;
            plVar14 = (long *)param_1[3];
            if (plVar14 == (long *)param_1[4]) {
              __ptr = (long *)param_1[2];
              sVar12 = (long)plVar14 - (long)__ptr;
              if (__ptr == plVar16) {
                pvVar13 = malloc(sVar12 * 2);
                if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                if (plVar14 != plVar16) {
                  memcpy(pvVar13,plVar16,sVar12);
                }
                param_1[2] = (long)pvVar13;
              }
              else {
                pvVar13 = realloc(__ptr,sVar12 * 2);
                param_1[2] = (long)pvVar13;
                if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
                  abort();
                }
              }
              plVar14 = (long *)((long)pvVar13 + sVar12);
              param_1[3] = (long)plVar14;
              param_1[4] = (long)((long)pvVar13 + ((long)sVar12 >> 2) * 8);
            }
            param_1[3] = (long)(plVar14 + 1);
            *plVar14 = lVar5;
            pcVar8 = (char *)*param_1;
            pcVar11 = (char *)param_1[1];
          } while ((pcVar8 == pcVar11) || (*pcVar8 != 'Q'));
          uVar10 = *(undefined1 *)((long)param_1 + 0x30a);
          *param_1 = (long)(pcVar8 + 1);
          *(undefined1 *)((long)param_1 + 0x30a) = 1;
                    /* try { // try from 0013b2b8 to 0013b2bf has its CatchHandler @ 0013b3f8 */
          lVar5 = FUN_00132ffc(param_1);
          *(undefined1 *)((long)param_1 + 0x30a) = uVar10;
          if ((lVar5 == 0) ||
             ((pcVar8 = (char *)*param_1, pcVar8 == (char *)param_1[1] || (*pcVar8 != 'E')))) {
            puVar4 = (undefined8 *)0x0;
          }
          else {
LAB_0013b2f0:
            *param_1 = (long)(pcVar8 + 1);
                    /* try { // try from 0013b2f8 to 0013b303 has its CatchHandler @ 0013b404 */
            auVar18 = FUN_00130060(param_1,lVar7 - lVar9 >> 3);
            pvVar13 = (void *)param_1[0x266];
            lVar9 = *(long *)((long)pvVar13 + 8);
            puVar3 = pvVar13;
            if (lVar9 - 0xfc0U < 0xfffffffffffff00f || lVar9 == -0x31) {
              puVar3 = malloc(0x1000);
              if (puVar3 == (void *)0x0) goto LAB_0013b3b8;
              lVar9 = 0;
              *puVar3 = pvVar13;
              puVar3[1] = 0;
              param_1[0x266] = (long)puVar3;
            }
            *(long *)((long)puVar3 + 8) = lVar9 + 0x30;
            puVar4 = (undefined8 *)((long)puVar3 + lVar9 + 0x10);
            *puVar4 = &PTR_LAB_00151da8;
            *(undefined1 *)((long)puVar3 + lVar9 + 0x18) = 0x26;
            *(undefined8 **)((long)puVar3 + lVar9 + 0x20) = puVar17;
            *(undefined1 (*) [16])((long)puVar3 + lVar9 + 0x28) = auVar18;
            *(long *)((long)puVar3 + lVar9 + 0x38) = lVar5;
            *(ushort *)((long)puVar3 + lVar9 + 0x19) =
                 *(ushort *)((long)puVar3 + lVar9 + 0x19) & 0xf000 | 0x500;
          }
LAB_0013b378:
          if ((ulong)(local_c8[0x54] - local_c8[0x53] >> 3) < uStack_c0) {
                    /* try { // try from 0013b3c4 to 0013b3e3 has its CatchHandler @ 0013b408 */
                    /* WARNING: Subroutine does not return */
            FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",
                         0xa4f,&DAT_001128c8);
          }
          local_c8[0x54] = local_c8[0x53] + uStack_c0 * 8;
          if (local_b8 == &local_a0) {
            return puVar4;
          }
          free(local_b8);
          return puVar4;
        }
        if (*psVar1 == 0x7054) {
          *param_1 = (long)(psVar1 + 1);
          local_c8 = (long *)FUN_0013aab4(param_1);
          if (local_c8 == (long *)0x0) {
            return (undefined8 *)0x0;
          }
          puVar4 = (undefined8 *)FUN_0013b6cc(param_1,&local_c8);
          return puVar4;
        }
        goto LAB_0013aae8;
      }
      iVar2 = *(int *)((long)param_1 + 0x31c);
      pvVar13 = (void *)param_1[0x266];
      *param_1 = (long)(psVar1 + 1);
      *(int *)((long)param_1 + 0x31c) = iVar2 + 1;
      lVar9 = *(long *)((long)pvVar13 + 8);
      puVar4 = pvVar13;
      if (lVar9 - 0xfd0U < 0xfffffffffffff00f || lVar9 == -0x21) {
        puVar4 = malloc(0x1000);
        if (puVar4 == (void *)0x0) goto LAB_0013b3b8;
        lVar9 = 0;
        *puVar4 = pvVar13;
        puVar4[1] = 0;
        param_1[0x266] = (long)puVar4;
      }
      *(long *)((long)puVar4 + 8) = lVar9 + 0x20;
      puVar17 = (undefined8 *)((long)puVar4 + lVar9 + 0x10);
      *puVar17 = &PTR_LAB_00151be8;
      *(undefined1 *)((long)puVar4 + lVar9 + 0x18) = 0x21;
      *(undefined4 *)((long)puVar4 + lVar9 + 0x1c) = 1;
      *(int *)((long)puVar4 + lVar9 + 0x20) = iVar2;
      *(ushort *)((long)puVar4 + lVar9 + 0x19) =
           *(ushort *)((long)puVar4 + lVar9 + 0x19) & 0xf000 | 0x540;
      if (param_2 != (undefined8 *)0x0) {
        puVar4 = (undefined8 *)param_2[1];
        if (puVar4 == (undefined8 *)param_2[2]) {
          puVar15 = param_2 + 3;
          puVar3 = (undefined8 *)*param_2;
          sVar12 = (long)puVar4 - (long)puVar3;
          if (puVar3 == puVar15) {
            pvVar13 = malloc(sVar12 * 2);
            if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (puVar4 != puVar15) {
              memcpy(pvVar13,puVar15,sVar12);
            }
            *param_2 = pvVar13;
          }
          else {
            pvVar13 = realloc(puVar3,sVar12 * 2);
            *param_2 = pvVar13;
            if (pvVar13 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          puVar4 = (undefined8 *)((long)pvVar13 + sVar12);
          param_2[1] = puVar4;
          param_2[2] = (void *)((long)pvVar13 + ((long)sVar12 >> 2) * 8);
        }
        param_2[1] = puVar4 + 1;
        *puVar4 = puVar17;
      }
      lVar9 = FUN_0012df4c(param_1);
      if (lVar9 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar13 = (void *)param_1[0x266];
      lVar7 = *(long *)((long)pvVar13 + 8);
      puVar4 = pvVar13;
      if (lVar7 - 0xfd0U < 0xfffffffffffff00f || lVar7 == -0x21) {
        puVar4 = malloc(0x1000);
        if (puVar4 == (void *)0x0) goto LAB_0013b3b8;
        lVar7 = 0;
        *puVar4 = pvVar13;
        puVar4[1] = 0;
        param_1[0x266] = (long)puVar4;
      }
      *(long *)((long)puVar4 + 8) = lVar7 + 0x20;
      puVar3 = (undefined8 *)((long)puVar4 + lVar7 + 0x10);
      *puVar3 = &PTR_LAB_00151d38;
      uVar6 = *(ushort *)((long)puVar4 + lVar7 + 0x19);
      uVar10 = 0x25;
      *(undefined8 **)((long)puVar4 + lVar7 + 0x20) = puVar17;
      *(long *)((long)puVar4 + lVar7 + 0x28) = lVar9;
    }
    *(undefined1 *)(puVar3 + 1) = uVar10;
    *(ushort *)((long)puVar3 + 9) = uVar6 & 0xf000 | 0x500;
  }
  return puVar3;
}



/* 0013b420 FUN_0013b420 */

void FUN_0013b420(long param_1,undefined8 *param_2,undefined8 *param_3,undefined8 *param_4,
                 undefined8 *param_5,undefined8 *param_6)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  void *pvVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  undefined8 uVar8;
  undefined8 uVar9;
  undefined8 uVar10;
  undefined8 uVar11;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar2 - 4000U < 0xfffffffffffff00f || lVar2 == -0x51) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x50;
  uVar3 = *param_3;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00151e88;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x34;
  uVar4 = *param_5;
  uVar7 = param_2[1];
  uVar6 = *param_2;
  uVar9 = param_4[1];
  uVar8 = *param_4;
  uVar11 = param_6[1];
  uVar10 = *param_6;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar7;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar6;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x40) = uVar9;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x38) = uVar8;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x48) = uVar4;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x58) = uVar11;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x50) = uVar10;
  return;
}



/* 0013b500 FUN_0013b500 */

void FUN_0013b500(long *param_1)

{
  long lVar1;
  long *__ptr;
  
  lVar1 = *param_1;
  if ((ulong)(*(long *)(lVar1 + 0x2a0) - *(long *)(lVar1 + 0x298) >> 3) < (ulong)param_1[1]) {
                    /* try { // try from 0013b558 to 0013b577 has its CatchHandler @ 0013b578 */
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0xa4f,
                 &DAT_001128c8);
  }
  __ptr = (long *)param_1[2];
  *(long *)(lVar1 + 0x2a0) = *(long *)(lVar1 + 0x298) + param_1[1] * 8;
  if (__ptr == param_1 + 5) {
    return;
  }
  free(__ptr);
  return;
}



/* 0013b6cc FUN_0013b6cc */

void FUN_0013b6cc(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00151e18;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x27;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x500;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 0013c140 FUN_0013c140 */

void FUN_0013c140(long param_1,undefined8 *param_2)

{
  char *pcVar1;
  undefined4 uVar2;
  undefined8 uVar3;
  void *pvVar4;
  long lVar5;
  size_t sVar6;
  ulong uVar7;
  long *plVar8;
  
  if (*(long *)(param_1 + 0x18) != 0) {
    lVar5 = param_2[1];
    pvVar4 = (void *)*param_2;
    uVar2 = *(undefined4 *)(param_2 + 4);
    *(undefined4 *)(param_2 + 4) = 0;
    if ((ulong)param_2[2] < lVar5 + 1U) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar5 + 0x3e1U) {
        sVar6 = lVar5 + 0x3e1U;
      }
      param_2[2] = sVar6;
      pvVar4 = realloc(pvVar4,sVar6);
      *param_2 = pvVar4;
      if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar5 = param_2[1];
    }
    *(undefined1 *)((long)pvVar4 + lVar5) = 0x3c;
    param_2[1] = param_2[1] + 1;
                    /* try { // try from 0013c1b8 to 0013c1c3 has its CatchHandler @ 0013c498 */
    FUN_001383c4(param_1 + 0x10,param_2);
    lVar5 = param_2[1];
    pvVar4 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar5 + 1U) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar5 + 0x3e1U) {
        sVar6 = lVar5 + 0x3e1U;
      }
      param_2[2] = sVar6;
      pvVar4 = realloc(pvVar4,sVar6);
      *param_2 = pvVar4;
      if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar5 = param_2[1];
    }
    *(undefined1 *)((long)pvVar4 + lVar5) = 0x3e;
    *(undefined4 *)(param_2 + 4) = uVar2;
    param_2[1] = param_2[1] + 1;
  }
  lVar5 = param_2[1];
  if (*(long *)(param_1 + 0x20) != 0) {
    pvVar4 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar5 + 10U) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar5 + 0x3eaU) {
        sVar6 = lVar5 + 0x3eaU;
      }
      param_2[2] = sVar6;
      pvVar4 = realloc(pvVar4,sVar6);
      *param_2 = pvVar4;
      if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar5 = param_2[1];
    }
    uVar3 = s_requires_00114ca0._0_8_;
    pcVar1 = (char *)((long)pvVar4 + lVar5);
    pcVar1[8] = 's';
    pcVar1[9] = ' ';
    *(undefined8 *)pcVar1 = uVar3;
    plVar8 = *(long **)(param_1 + 0x20);
    lVar5 = *plVar8;
    param_2[1] = param_2[1] + 10;
    (**(code **)(lVar5 + 0x20))(plVar8,param_2);
    if ((*(ushort *)((long)plVar8 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar8 + 0x28))(plVar8,param_2);
    }
    lVar5 = param_2[1];
    pvVar4 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar5 + 1U) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar5 + 0x3e1U) {
        sVar6 = lVar5 + 0x3e1U;
      }
      param_2[2] = sVar6;
      pvVar4 = realloc(pvVar4,sVar6);
      *param_2 = pvVar4;
      if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar5 = param_2[1];
    }
    *(undefined1 *)((long)pvVar4 + lVar5) = 0x20;
    lVar5 = param_2[1] + 1;
    param_2[1] = lVar5;
  }
  uVar7 = lVar5 + 1;
  pvVar4 = (void *)*param_2;
  *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
  if ((ulong)param_2[2] < uVar7) {
    sVar6 = param_2[2] * 2;
    if (sVar6 <= lVar5 + 0x3e1U) {
      sVar6 = lVar5 + 0x3e1U;
    }
    param_2[2] = sVar6;
    pvVar4 = realloc(pvVar4,sVar6);
    *param_2 = pvVar4;
    if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar5 = param_2[1];
    uVar7 = lVar5 + 1;
  }
  param_2[1] = uVar7;
  *(undefined1 *)((long)pvVar4 + lVar5) = 0x28;
  FUN_001383c4(param_1 + 0x28,param_2);
  lVar5 = param_2[1];
  pvVar4 = (void *)*param_2;
  uVar7 = lVar5 + 1;
  *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
  if ((ulong)param_2[2] < uVar7) {
    sVar6 = param_2[2] * 2;
    if (sVar6 <= lVar5 + 0x3e1U) {
      sVar6 = lVar5 + 0x3e1U;
    }
    param_2[2] = sVar6;
    pvVar4 = realloc(pvVar4,sVar6);
    *param_2 = pvVar4;
    if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar5 = param_2[1];
    uVar7 = lVar5 + 1;
  }
  param_2[1] = uVar7;
  *(undefined1 *)((long)pvVar4 + lVar5) = 0x29;
  if (*(long *)(param_1 + 0x38) != 0) {
    lVar5 = param_2[1];
    pvVar4 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar5 + 10U) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar5 + 0x3eaU) {
        sVar6 = lVar5 + 0x3eaU;
      }
      param_2[2] = sVar6;
      pvVar4 = realloc(pvVar4,sVar6);
      *param_2 = pvVar4;
      if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar5 = param_2[1];
    }
    uVar3 = s_requires_00114ca0._0_8_;
    pcVar1 = (char *)((long)pvVar4 + lVar5);
    pcVar1[8] = 's';
    pcVar1[9] = ' ';
    *(undefined8 *)pcVar1 = uVar3;
    plVar8 = *(long **)(param_1 + 0x38);
    lVar5 = *plVar8;
    param_2[1] = param_2[1] + 10;
    (**(code **)(lVar5 + 0x20))(plVar8,param_2);
    if ((*(ushort *)((long)plVar8 + 9) & 0xc0) != 0x40) {
                    /* WARNING: Could not recover jumptable at 0x0013c478. Too many branches */
                    /* WARNING: Treating indirect jump as call */
      (**(code **)(*plVar8 + 0x28))(plVar8,param_2);
      return;
    }
  }
  return;
}



/* 0013c7dc FUN_0013c7dc */

void FUN_0013c7dc(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00151fd8;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x43;
  uVar5 = param_2[1];
  uVar4 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar4;
  return;
}



/* 0013c87c FUN_0013c87c */

void FUN_0013c87c(long param_1,undefined8 *param_2)

{
  ulong uVar1;
  void *pvVar2;
  size_t __size;
  long lVar3;
  size_t sVar4;
  void *__src;
  
  lVar3 = param_2[1];
  pvVar2 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar3 + 2U) {
    sVar4 = param_2[2] * 2;
    if (sVar4 <= lVar3 + 0x3e2U) {
      sVar4 = lVar3 + 0x3e2U;
    }
    param_2[2] = sVar4;
    pvVar2 = realloc(pvVar2,sVar4);
    *param_2 = pvVar2;
    if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined2 *)((long)pvVar2 + lVar3) = 0x7066;
  lVar3 = param_2[1] + 2;
  param_2[1] = lVar3;
  sVar4 = *(size_t *)(param_1 + 0x18);
  if (sVar4 != 0) {
    __src = *(void **)(param_1 + 0x10);
    pvVar2 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar3 + sVar4) {
      __size = param_2[2] * 2;
      uVar1 = lVar3 + sVar4 + 0x3e0;
      if (__size <= uVar1) {
        __size = uVar1;
      }
      param_2[2] = __size;
      pvVar2 = realloc(pvVar2,__size);
      *param_2 = pvVar2;
      if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    memcpy((void *)((long)pvVar2 + lVar3),__src,sVar4);
    param_2[1] = param_2[1] + sVar4;
  }
  return;
}



/* 0013d0f4 FUN_0013d0f4 */

void FUN_0013d0f4(long param_1,undefined8 *param_2)

{
  undefined4 uVar1;
  undefined4 uVar2;
  uint uVar3;
  void *pvVar4;
  long lVar5;
  size_t sVar6;
  long *plVar7;
  uint uVar8;
  long lVar9;
  
  plVar7 = *(long **)(param_1 + 0x10);
  lVar9 = param_2[1];
  uVar1 = *(undefined4 *)(param_2 + 3);
  uVar2 = *(undefined4 *)((long)param_2 + 0x1c);
  lVar5 = *plVar7;
  param_2[3] = 0xffffffffffffffff;
                    /* try { // try from 0013d134 to 0013d15f has its CatchHandler @ 0013d29c */
  (**(code **)(lVar5 + 0x20))(plVar7);
  if ((*(ushort *)((long)plVar7 + 9) & 0xc0) != 0x40) {
    (**(code **)(*plVar7 + 0x28))(plVar7,param_2);
  }
  uVar3 = *(uint *)((long)param_2 + 0x1c);
  if (uVar3 == 0xffffffff) {
    lVar9 = param_2[1];
    pvVar4 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar9 + 3U) {
      sVar6 = param_2[2] * 2;
      if (sVar6 <= lVar9 + 0x3e3U) {
        sVar6 = lVar9 + 0x3e3U;
      }
      param_2[2] = sVar6;
      pvVar4 = realloc(pvVar4,sVar6);
      *param_2 = pvVar4;
      if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar9 = param_2[1];
    }
    *(undefined1 *)((undefined2 *)((long)pvVar4 + lVar9) + 1) = 0x2e;
    *(undefined2 *)((long)pvVar4 + lVar9) = 0x2e2e;
    lVar9 = param_2[1] + 3;
  }
  else if (uVar3 != 0) {
    if (1 < uVar3) {
      uVar8 = 1;
      do {
        lVar9 = param_2[1];
        pvVar4 = (void *)*param_2;
        if ((ulong)param_2[2] < lVar9 + 2U) {
          sVar6 = param_2[2] * 2;
          if (sVar6 <= lVar9 + 0x3e2U) {
            sVar6 = lVar9 + 0x3e2U;
          }
          param_2[2] = sVar6;
          pvVar4 = realloc(pvVar4,sVar6);
          *param_2 = pvVar4;
          if (pvVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          lVar9 = param_2[1];
        }
        *(undefined2 *)((long)pvVar4 + lVar9) = 0x202c;
        plVar7 = *(long **)(param_1 + 0x10);
        *(uint *)(param_2 + 3) = uVar8;
        lVar9 = *plVar7;
        param_2[1] = param_2[1] + 2;
                    /* try { // try from 0013d1e8 to 0013d217 has its CatchHandler @ 0013d2a4 */
        (**(code **)(lVar9 + 0x20))(plVar7,param_2);
        if ((*(ushort *)((long)plVar7 + 9) & 0xc0) != 0x40) {
          (**(code **)(*plVar7 + 0x28))(plVar7,param_2);
        }
        uVar8 = uVar8 + 1;
      } while (uVar3 != uVar8);
    }
    goto LAB_0013d274;
  }
  param_2[1] = lVar9;
LAB_0013d274:
  *(undefined4 *)(param_2 + 3) = uVar1;
  *(undefined4 *)((long)param_2 + 0x1c) = uVar2;
  return;
}



/* 0013e8a8 FUN_0013e8a8 */

void FUN_0013e8a8(long *param_1)

{
  char cVar1;
  long lVar2;
  long *__ptr;
  void *__dest;
  size_t __n;
  long *plVar3;
  long *plVar4;
  
  if ((char *)param_1[1] == (char *)*param_1) {
LAB_0013e92c:
    FUN_001322b4();
    return;
  }
  cVar1 = *(char *)*param_1;
  if (cVar1 == 'D') {
    lVar2 = FUN_00132180();
    if (lVar2 == 0) {
      return;
    }
    plVar4 = (long *)param_1[0x26];
    if (plVar4 != (long *)param_1[0x27]) goto LAB_0013ea00;
    plVar3 = (long *)param_1[0x25];
    __n = (long)plVar4 - (long)plVar3;
    if (plVar3 == param_1 + 0x28) {
      __dest = malloc(__n * 2);
      if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar4 != plVar3) {
        memmove(__dest,plVar3,__n);
      }
LAB_0013e9e4:
      param_1[0x25] = (long)__dest;
    }
    else {
      __dest = realloc(plVar3,__n * 2);
      param_1[0x25] = (long)__dest;
      if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
  }
  else {
    if (cVar1 != 'T') goto LAB_0013e92c;
    lVar2 = FUN_00131dbc();
    if (lVar2 == 0) {
      return;
    }
    plVar4 = (long *)param_1[0x26];
    if (plVar4 != (long *)param_1[0x27]) goto LAB_0013ea00;
    __ptr = (long *)param_1[0x25];
    plVar3 = param_1 + 0x28;
    __n = (long)plVar4 - (long)__ptr;
    if (__ptr == plVar3) {
      __dest = malloc(__n * 2);
      if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (plVar4 != plVar3) {
        memcpy(__dest,plVar3,__n);
      }
      goto LAB_0013e9e4;
    }
    __dest = realloc(__ptr,__n * 2);
    param_1[0x25] = (long)__dest;
    if (__dest == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
  }
  plVar4 = (long *)((long)__dest + __n);
  param_1[0x27] = (long)((long)__dest + ((long)__n >> 2) * 8);
LAB_0013ea00:
  param_1[0x26] = (long)(plVar4 + 1);
  *plVar4 = lVar2;
  return;
}



/* 0013ea2c FUN_0013ea2c */

undefined8 * FUN_0013ea2c(long *param_1)

{
  byte *pbVar1;
  byte *pbVar2;
  undefined8 *puVar3;
  long lVar4;
  undefined8 *puVar5;
  long lVar6;
  undefined8 *puVar7;
  void *pvVar8;
  
  pbVar1 = (byte *)*param_1;
  pbVar2 = (byte *)param_1[1];
  if ((pbVar2 == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
    if (1 < (ulong)((long)pbVar2 - (long)pbVar1)) {
      if (*(short *)pbVar1 == 0x6e64) {
        pbVar1 = pbVar1 + 2;
        *param_1 = (long)pbVar1;
        if ((pbVar2 == pbVar1) || (*pbVar1 - 0x3a < 0xfffffff6)) {
          puVar3 = (undefined8 *)FUN_0013e8a8(param_1);
          if (puVar3 == (undefined8 *)0x0) {
            return (undefined8 *)0x0;
          }
        }
        else {
          puVar7 = (undefined8 *)FUN_00131230(param_1);
          if (puVar7 == (undefined8 *)0x0) {
            return (undefined8 *)0x0;
          }
          puVar3 = puVar7;
          if (((char *)param_1[1] != (char *)*param_1) && (*(char *)*param_1 == 'I')) {
            lVar4 = FUN_00131844(param_1,0);
            if (lVar4 == 0) {
              return (undefined8 *)0x0;
            }
            pvVar8 = (void *)param_1[0x266];
            lVar6 = *(long *)((long)pvVar8 + 8);
            puVar5 = pvVar8;
            if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
              puVar5 = malloc(0x1000);
              if (puVar5 == (void *)0x0) goto LAB_0013ecb8;
              lVar6 = 0;
              *puVar5 = pvVar8;
              puVar5[1] = 0;
              param_1[0x266] = (long)puVar5;
            }
            *(long *)((long)puVar5 + 8) = lVar6 + 0x20;
            puVar3 = (undefined8 *)((long)puVar5 + lVar6 + 0x10);
            *puVar3 = &PTR_LAB_00152d68;
            *(undefined8 **)((long)puVar5 + lVar6 + 0x20) = puVar7;
            *(long *)((long)puVar5 + lVar6 + 0x28) = lVar4;
            *(undefined1 *)((long)puVar5 + lVar6 + 0x18) = 0x2d;
            *(ushort *)((long)puVar5 + lVar6 + 0x19) =
                 *(ushort *)((long)puVar5 + lVar6 + 0x19) & 0xf000 | 0x540;
          }
        }
        pvVar8 = (void *)param_1[0x266];
        lVar4 = *(long *)((long)pvVar8 + 8);
        puVar7 = pvVar8;
        if (0xfffffffffffff00e < lVar4 - 0xfd0U && lVar4 != -0x21) {
LAB_0013ebbc:
          *(long *)((long)puVar7 + 8) = lVar4 + 0x20;
          puVar5 = (undefined8 *)((long)puVar7 + lVar4 + 0x10);
          *puVar5 = &PTR_LAB_001526d8;
          *(undefined8 **)((long)puVar7 + lVar4 + 0x20) = puVar3;
          *(undefined1 *)((long)puVar7 + lVar4 + 0x18) = 0x32;
          *(ushort *)((long)puVar7 + lVar4 + 0x19) =
               *(ushort *)((long)puVar7 + lVar4 + 0x19) & 0xf000 | 0x540;
          return puVar5;
        }
        puVar7 = malloc(0x1000);
        if (puVar7 != (void *)0x0) {
          lVar4 = 0;
          *puVar7 = pvVar8;
          puVar7[1] = 0;
          param_1[0x266] = (long)puVar7;
          goto LAB_0013ebbc;
        }
        goto LAB_0013ecb8;
      }
      if (*(short *)pbVar1 == 0x6e6f) {
        *param_1 = (long)(pbVar1 + 2);
      }
    }
    puVar3 = (undefined8 *)FUN_0013eddc(param_1,0);
  }
  else {
    puVar3 = (undefined8 *)FUN_00131230(param_1);
  }
  puVar7 = puVar3;
  if (((puVar3 != (undefined8 *)0x0) && ((char *)param_1[1] != (char *)*param_1)) &&
     (*(char *)*param_1 == 'I')) {
    lVar4 = FUN_00131844(param_1,0);
    puVar7 = (undefined8 *)0x0;
    if (lVar4 != 0) {
      pvVar8 = (void *)param_1[0x266];
      lVar6 = *(long *)((long)pvVar8 + 8);
      puVar5 = pvVar8;
      if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
        puVar5 = malloc(0x1000);
        if (puVar5 == (void *)0x0) {
LAB_0013ecb8:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar6 = 0;
        *puVar5 = pvVar8;
        puVar5[1] = 0;
        param_1[0x266] = (long)puVar5;
      }
      *(long *)((long)puVar5 + 8) = lVar6 + 0x20;
      puVar7 = (undefined8 *)((long)puVar5 + lVar6 + 0x10);
      *puVar7 = &PTR_LAB_00152d68;
      *(undefined8 **)((long)puVar5 + lVar6 + 0x20) = puVar3;
      *(long *)((long)puVar5 + lVar6 + 0x28) = lVar4;
      *(undefined1 *)((long)puVar5 + lVar6 + 0x18) = 0x2d;
      *(ushort *)((long)puVar5 + lVar6 + 0x19) =
           *(ushort *)((long)puVar5 + lVar6 + 0x19) & 0xf000 | 0x540;
    }
  }
  return puVar7;
}



/* 0013ecbc FUN_0013ecbc */

void FUN_0013ecbc(long param_1,undefined8 *param_2)

{
  void *__ptr;
  long lVar1;
  size_t __size;
  long *plVar2;
  
  plVar2 = *(long **)(param_1 + 0x10);
  (**(code **)(*plVar2 + 0x20))(plVar2);
  if ((*(ushort *)((long)plVar2 + 9) & 0xc0) != 0x40) {
    (**(code **)(*plVar2 + 0x28))(plVar2,param_2);
  }
  lVar1 = param_2[1];
  __ptr = (void *)*param_2;
  if ((ulong)param_2[2] < lVar1 + 2U) {
    __size = param_2[2] * 2;
    if (__size <= lVar1 + 0x3e2U) {
      __size = lVar1 + 0x3e2U;
    }
    param_2[2] = __size;
    __ptr = realloc(__ptr,__size);
    *param_2 = __ptr;
    if (__ptr == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar1 = param_2[1];
  }
  *(undefined2 *)((long)__ptr + lVar1) = 0x3a3a;
  plVar2 = *(long **)(param_1 + 0x18);
  lVar1 = *plVar2;
  param_2[1] = param_2[1] + 2;
  (**(code **)(lVar1 + 0x20))(plVar2,param_2);
  if ((*(ushort *)((long)plVar2 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x0013edb8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar2 + 0x28))(plVar2,param_2);
  return;
}



/* 0013eddc FUN_0013eddc */

undefined8 * FUN_0013eddc(long *param_1,undefined1 *param_2)

{
  byte *pbVar1;
  byte *pbVar2;
  byte *pbVar3;
  byte bVar4;
  undefined1 uVar5;
  long lVar6;
  undefined8 *puVar7;
  undefined8 *puVar8;
  size_t sVar9;
  undefined **ppuVar10;
  long lVar11;
  undefined1 uVar12;
  long lVar13;
  ulong uVar14;
  ulong uVar15;
  ulong uVar16;
  char *__s;
  void *pvVar17;
  
  pbVar2 = (byte *)*param_1;
  pbVar3 = (byte *)param_1[1];
  if (1 < (ulong)((long)pbVar3 - (long)pbVar2)) {
    bVar4 = *pbVar2;
    uVar14 = 0;
    uVar15 = 0x3d;
    do {
      uVar16 = uVar14 + uVar15 >> 1;
      if ((byte)(&UNK_00150fa8)[uVar16 * 0x10] < bVar4) {
        uVar14 = uVar16 + 1;
      }
      else if ((&UNK_00150fa8)[uVar16 * 0x10] == bVar4) {
        if ((byte)(&UNK_00150fa9)[uVar16 * 0x10] < pbVar2[1]) {
          uVar14 = uVar16 + 1;
          uVar16 = uVar15;
        }
        uVar15 = uVar16;
      }
      else {
        uVar15 = uVar16;
      }
    } while (uVar15 != uVar14);
    lVar11 = uVar14 * 0x10;
    if (((&UNK_00150fa8)[lVar11] == bVar4) && ((&UNK_00150fa9)[lVar11] == pbVar2[1])) {
      bVar4 = (&UNK_00150faa)[lVar11];
      *param_1 = (long)(pbVar2 + 2);
      if (bVar4 == 8) {
        uVar5 = *(undefined1 *)((long)param_1 + 0x309);
        lVar11 = param_1[0x61];
        *(undefined1 *)(param_1 + 0x61) = 0;
        uVar12 = uVar5;
        if (param_2 != (undefined1 *)0x0) {
          uVar12 = 1;
        }
        *(undefined1 *)((long)param_1 + 0x309) = uVar12;
                    /* try { // try from 0013eebc to 0013eec3 has its CatchHandler @ 0013f150 */
        lVar6 = FUN_0012df4c();
        if (lVar6 == 0) {
          puVar8 = (undefined8 *)0x0;
        }
        else {
          if (param_2 != (undefined1 *)0x0) {
            *param_2 = 1;
          }
          pvVar17 = (void *)param_1[0x266];
          lVar13 = *(long *)((long)pvVar17 + 8);
          puVar7 = pvVar17;
          if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
            puVar7 = malloc(0x1000);
            if (puVar7 == (void *)0x0) goto LAB_0013f14c;
            lVar13 = 0;
            *puVar7 = pvVar17;
            puVar7[1] = 0;
            param_1[0x266] = (long)puVar7;
          }
          *(long *)((long)puVar7 + 8) = lVar13 + 0x20;
          puVar8 = (undefined8 *)((long)puVar7 + lVar13 + 0x10);
          *puVar8 = &PTR_LAB_00152748;
          *(long *)((long)puVar7 + lVar13 + 0x20) = lVar6;
          *(undefined1 *)((long)puVar7 + lVar13 + 0x18) = 4;
          *(ushort *)((long)puVar7 + lVar13 + 0x19) =
               *(ushort *)((long)puVar7 + lVar13 + 0x19) & 0xf000 | 0x540;
        }
        *(undefined1 *)((long)param_1 + 0x309) = uVar5;
        *(char *)(param_1 + 0x61) = (char)lVar11;
        return puVar8;
      }
      if (10 < bVar4) {
        return (undefined8 *)0x0;
      }
      if ((bVar4 == 4) && (((&UNK_00150fab)[lVar11] & 1) == 0)) {
        return (undefined8 *)0x0;
      }
      __s = *(char **)(&UNK_00150fb0 + lVar11);
      sVar9 = strlen(__s);
      pvVar17 = (void *)param_1[0x266];
      lVar11 = *(long *)((long)pvVar17 + 8);
      puVar8 = pvVar17;
      if (0xfffffffffffff00e < lVar11 - 0xfd0U && lVar11 != -0x21) {
LAB_0013f0fc:
        *(long *)((long)puVar8 + 8) = lVar11 + 0x20;
        puVar7 = (undefined8 *)((long)puVar8 + lVar11 + 0x10);
        *puVar7 = &PTR_LAB_00150e68;
        *(char **)((long)puVar8 + lVar11 + 0x20) = __s;
        *(size_t *)((long)puVar8 + lVar11 + 0x28) = sVar9;
        *(undefined1 *)((long)puVar8 + lVar11 + 0x18) = 8;
        *(ushort *)((long)puVar8 + lVar11 + 0x19) =
             *(ushort *)((long)puVar8 + lVar11 + 0x19) & 0xf000 | 0x540;
        return puVar7;
      }
      puVar8 = malloc(0x1000);
      if (puVar8 != (void *)0x0) {
        lVar11 = 0;
        *puVar8 = pvVar17;
        puVar8[1] = 0;
        param_1[0x266] = (long)puVar8;
        goto LAB_0013f0fc;
      }
      goto LAB_0013f14c;
    }
    if (*(short *)pbVar2 == 0x696c) {
      *param_1 = (long)(pbVar2 + 2);
      lVar11 = FUN_00131230();
      if (lVar11 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar17 = (void *)param_1[0x266];
      lVar6 = *(long *)((long)pvVar17 + 8);
      puVar8 = pvVar17;
      if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
        puVar8 = malloc(0x1000);
        if (puVar8 == (void *)0x0) goto LAB_0013f14c;
        lVar6 = 0;
        *puVar8 = pvVar17;
        puVar8[1] = 0;
        param_1[0x266] = (long)puVar8;
      }
      lVar13 = (long)puVar8 + lVar6;
      ppuVar10 = &PTR_LAB_001527b8;
      *(long *)((long)puVar8 + 8) = lVar6 + 0x20;
      uVar12 = 0x14;
      goto LAB_0013f05c;
    }
  }
  if ((pbVar2 != pbVar3) && (*pbVar2 == 0x76)) {
    pbVar1 = pbVar2 + 1;
    *param_1 = (long)pbVar1;
    if ((pbVar3 != pbVar1) && (*pbVar1 - 0x30 < 10)) {
      *param_1 = (long)(pbVar2 + 2);
      lVar11 = FUN_00131230();
      if (lVar11 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar17 = (void *)param_1[0x266];
      lVar6 = *(long *)((long)pvVar17 + 8);
      puVar8 = pvVar17;
      if (lVar6 - 0xfd0U < 0xfffffffffffff00f || lVar6 == -0x21) {
        puVar8 = malloc(0x1000);
        if (puVar8 == (void *)0x0) {
LAB_0013f14c:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar6 = 0;
        *puVar8 = pvVar17;
        puVar8[1] = 0;
        param_1[0x266] = (long)puVar8;
      }
      lVar13 = (long)puVar8 + lVar6;
      ppuVar10 = &PTR_LAB_00152748;
      *(long *)((long)puVar8 + 8) = lVar6 + 0x20;
      uVar12 = 4;
LAB_0013f05c:
      *(undefined8 *)(lVar13 + 0x10) = ppuVar10;
      *(undefined1 *)(lVar13 + 0x18) = uVar12;
      *(long *)(lVar13 + 0x20) = lVar11;
      *(ushort *)(lVar13 + 0x19) = *(ushort *)(lVar13 + 0x19) & 0xf000 | 0x540;
      return (undefined8 *)(lVar13 + 0x10);
    }
  }
  return (undefined8 *)0x0;
}



/* 0013f4a8 FUN_0013f4a8 */

undefined8 * FUN_0013f4a8(long *param_1,undefined8 *param_2)

{
  ushort uVar1;
  undefined8 *puVar2;
  undefined8 *puVar3;
  char *pcVar4;
  long lVar5;
  void *pvVar6;
  undefined1 auVar7 [16];
  
  pcVar4 = (char *)*param_1;
  puVar2 = param_2;
  if (pcVar4 != (char *)param_1[1]) {
    do {
      puVar2 = param_2;
      if (*pcVar4 != 'B') break;
      *param_1 = (long)(pcVar4 + 1);
      auVar7 = FUN_0013fac0(param_1);
      if (auVar7._8_8_ == 0) {
        return (undefined8 *)0x0;
      }
      pvVar6 = (void *)param_1[0x266];
      lVar5 = *(long *)((long)pvVar6 + 8);
      puVar3 = pvVar6;
      if (lVar5 - 0xfc0U < 0xfffffffffffff00f || lVar5 == -0x31) {
        puVar3 = malloc(0x1000);
        if (puVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar5 = 0;
        *puVar3 = pvVar6;
        puVar3[1] = 0;
        param_1[0x266] = (long)puVar3;
      }
      *(long *)((long)puVar3 + 8) = lVar5 + 0x30;
      uVar1 = *(ushort *)((long)param_2 + 9);
      puVar2 = (undefined8 *)((long)puVar3 + lVar5 + 0x10);
      *puVar2 = &PTR_LAB_00152978;
      *(long *)((long)puVar3 + lVar5 + 0x28) = auVar7._0_8_;
      *(undefined8 **)((long)puVar3 + lVar5 + 0x20) = param_2;
      *(undefined1 *)((long)puVar3 + lVar5 + 0x18) = 9;
      *(long *)((long)puVar3 + lVar5 + 0x30) = auVar7._8_8_;
      *(ushort *)((long)puVar3 + lVar5 + 0x19) =
           *(ushort *)((long)puVar3 + lVar5 + 0x19) & 0xf000 | uVar1 & 0xfc0;
      pcVar4 = (char *)*param_1;
      param_2 = puVar2;
    } while (pcVar4 != (char *)param_1[1]);
  }
  return puVar2;
}



/* 0013f5b8 FUN_0013f5b8 */

void FUN_0013f5b8(long param_1,undefined8 *param_2)

{
  ulong uVar1;
  int iVar2;
  void *pvVar3;
  size_t __size;
  long lVar4;
  size_t sVar5;
  char *pcVar6;
  
  lVar4 = param_2[1];
  pvVar3 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar4 + 5U) {
    sVar5 = param_2[2] * 2;
    if (sVar5 <= lVar4 + 0x3e5U) {
      sVar5 = lVar4 + 0x3e5U;
    }
    param_2[2] = sVar5;
    pvVar3 = realloc(pvVar3,sVar5);
    *param_2 = pvVar3;
    if (pvVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar4 = param_2[1];
  }
  *(undefined1 *)((undefined4 *)((long)pvVar3 + lVar4) + 1) = 0x3a;
  *(undefined4 *)((long)pvVar3 + lVar4) = 0x3a647473;
  iVar2 = *(int *)(param_1 + 0xc);
  lVar4 = param_2[1] + 5;
  param_2[1] = lVar4;
  if (iVar2 < 3) {
    if (iVar2 == 0) {
      pcVar6 = "allocator";
      sVar5 = 9;
      goto LAB_0013f6e0;
    }
    if (iVar2 == 1) {
      pcVar6 = "basic_string";
      sVar5 = 0xc;
      goto LAB_0013f6e0;
    }
    pcVar6 = "basic_string";
    sVar5 = 6;
  }
  else if (iVar2 == 3) {
    pcVar6 = "basic_istream";
    sVar5 = 7;
  }
  else if (iVar2 == 4) {
    pcVar6 = "basic_ostream";
    sVar5 = 7;
  }
  else {
    pcVar6 = "basic_iostream";
    sVar5 = 8;
  }
  if (*(int *)pcVar6 != 0x69736162 || (short)*(int *)((long)pcVar6 + 4) != 0x5f63) {
                    /* WARNING: Subroutine does not return */
    FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0x6a9,
                 &DAT_001128c8);
  }
  pcVar6 = (char *)((long)pcVar6 + 6);
LAB_0013f6e0:
  pvVar3 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar4 + sVar5) {
    __size = param_2[2] * 2;
    uVar1 = lVar4 + sVar5 + 0x3e0;
    if (__size <= uVar1) {
      __size = uVar1;
    }
    param_2[2] = __size;
    pvVar3 = realloc(pvVar3,__size);
    *param_2 = pvVar3;
    if (pvVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar4 = param_2[1];
  }
  memcpy((void *)((long)pvVar3 + lVar4),pcVar6,sVar5);
  param_2[1] = param_2[1] + sVar5;
  return;
}



/* 0013fac0 FUN_0013fac0 */

undefined1  [16] FUN_0013fac0(long *param_1)

{
  ulong uVar1;
  long lVar2;
  ulong uVar3;
  undefined1 auVar4 [16];
  ulong local_8;
  
  local_8 = 0;
  uVar1 = FUN_001313dc(param_1,&local_8);
  lVar2 = 0;
  uVar3 = 0;
  if ((uVar1 & 1) == 0) {
    lVar2 = *param_1;
    if ((ulong)(param_1[1] - lVar2) < local_8) {
      lVar2 = 0;
      uVar3 = 0;
    }
    else {
      *param_1 = lVar2 + local_8;
      uVar3 = local_8;
    }
  }
  auVar4._8_8_ = uVar3;
  auVar4._0_8_ = lVar2;
  return auVar4;
}



/* 0013fb28 FUN_0013fb28 */

void FUN_0013fb28(long param_1,undefined8 *param_2)

{
  ulong uVar1;
  void *pvVar2;
  long lVar3;
  size_t __size;
  size_t sVar4;
  void *__src;
  
  (**(code **)(**(long **)(param_1 + 0x10) + 0x20))();
  lVar3 = param_2[1];
  pvVar2 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar3 + 5U) {
    sVar4 = param_2[2] * 2;
    if (sVar4 <= lVar3 + 0x3e5U) {
      sVar4 = lVar3 + 0x3e5U;
    }
    param_2[2] = sVar4;
    pvVar2 = realloc(pvVar2,sVar4);
    *param_2 = pvVar2;
    if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined1 *)((undefined4 *)((long)pvVar2 + lVar3) + 1) = 0x3a;
  *(undefined4 *)((long)pvVar2 + lVar3) = 0x6962615b;
  lVar3 = param_2[1] + 5;
  param_2[1] = lVar3;
  sVar4 = *(size_t *)(param_1 + 0x20);
  if (sVar4 != 0) {
    __src = *(void **)(param_1 + 0x18);
    pvVar2 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar3 + sVar4) {
      __size = param_2[2] * 2;
      uVar1 = lVar3 + sVar4 + 0x3e0;
      if (__size <= uVar1) {
        __size = uVar1;
      }
      param_2[2] = __size;
      pvVar2 = realloc(pvVar2,__size);
      *param_2 = pvVar2;
      if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar3 = param_2[1];
    }
    memcpy((void *)((long)pvVar2 + lVar3),__src,sVar4);
    lVar3 = param_2[1] + sVar4;
    param_2[1] = lVar3;
  }
  pvVar2 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar3 + 1U) {
    sVar4 = param_2[2] * 2;
    if (sVar4 <= lVar3 + 0x3e1U) {
      sVar4 = lVar3 + 0x3e1U;
    }
    param_2[2] = sVar4;
    pvVar2 = realloc(pvVar2,sVar4);
    *param_2 = pvVar2;
    if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined1 *)((long)pvVar2 + lVar3) = 0x5d;
  param_2[1] = param_2[1] + 1;
  return;
}



/* 0013fd84 FUN_0013fd84 */

void FUN_0013fd84(long param_1,undefined8 *param_2,undefined1 *param_3,undefined4 *param_4)

{
  undefined4 uVar1;
  undefined1 uVar2;
  undefined8 *puVar3;
  long lVar4;
  undefined8 uVar5;
  void *pvVar6;
  
  pvVar6 = *(void **)(param_1 + 0x1330);
  lVar4 = *(long *)((long)pvVar6 + 8);
  puVar3 = pvVar6;
  if (lVar4 - 0xfd0U < 0xfffffffffffff00f || lVar4 == -0x21) {
    puVar3 = malloc(0x1000);
    if (puVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar4 = 0;
    *puVar3 = pvVar6;
    puVar3[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar3;
  }
  uVar5 = *param_2;
  *(long *)((long)puVar3 + 8) = lVar4 + 0x20;
  *(undefined ***)((long)puVar3 + lVar4 + 0x10) = &PTR_LAB_00152a58;
  uVar2 = *param_3;
  *(undefined8 *)((long)puVar3 + lVar4 + 0x20) = uVar5;
  *(undefined1 *)((long)puVar3 + lVar4 + 0x18) = 0x31;
  uVar1 = *param_4;
  *(undefined1 *)((long)puVar3 + lVar4 + 0x28) = uVar2;
  *(ushort *)((long)puVar3 + lVar4 + 0x19) =
       *(ushort *)((long)puVar3 + lVar4 + 0x19) & 0xf000 | 0x540;
  *(undefined4 *)((long)puVar3 + lVar4 + 0x2c) = uVar1;
  return;
}



/* 0013fe44 FUN_0013fe44 */

void FUN_0013fe44(long param_1,undefined8 *param_2)

{
  ulong uVar1;
  void *pvVar2;
  size_t sVar3;
  size_t __size;
  long lVar4;
  undefined1 auVar5 [16];
  
  if (*(char *)(param_1 + 0x18) != '\0') {
    lVar4 = param_2[1];
    pvVar2 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar4 + 1U) {
      sVar3 = param_2[2] * 2;
      if (sVar3 <= lVar4 + 0x3e1U) {
        sVar3 = lVar4 + 0x3e1U;
      }
      param_2[2] = sVar3;
      pvVar2 = realloc(pvVar2,sVar3);
      *param_2 = pvVar2;
      if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    *(undefined1 *)((long)pvVar2 + lVar4) = 0x7e;
    param_2[1] = param_2[1] + 1;
  }
  auVar5 = (**(code **)(**(long **)(param_1 + 0x10) + 0x30))();
  sVar3 = auVar5._8_8_;
  if (sVar3 != 0) {
    lVar4 = param_2[1];
    pvVar2 = (void *)*param_2;
    if ((ulong)param_2[2] < lVar4 + sVar3) {
      __size = param_2[2] * 2;
      uVar1 = lVar4 + sVar3 + 0x3e0;
      if (__size <= uVar1) {
        __size = uVar1;
      }
      param_2[2] = __size;
      pvVar2 = realloc(pvVar2,__size);
      *param_2 = pvVar2;
      if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar4 = param_2[1];
    }
    memcpy((void *)((long)pvVar2 + lVar4),auVar5._0_8_,sVar3);
    param_2[1] = param_2[1] + sVar3;
  }
  return;
}



/* 001402c0 FUN_001402c0 */

byte * FUN_001402c0(byte *param_1,byte *param_2)

{
  uint uVar1;
  byte *pbVar2;
  
  if (param_1 != param_2) {
    uVar1 = (uint)*param_1;
    pbVar2 = param_1;
    if (uVar1 == 0x5f) {
      if (param_1 + 1 != param_2) {
        uVar1 = (uint)param_1[1];
        if (0xfffffff5 < uVar1 - 0x3a) {
          return param_1 + 2;
        }
        if (uVar1 == 0x5f) {
          for (pbVar2 = param_1 + 2; pbVar2 != param_2; pbVar2 = pbVar2 + 1) {
            if (*pbVar2 - 0x3a < 0xfffffff6) {
              if (*pbVar2 == 0x5f) {
                param_1 = pbVar2 + 1;
              }
              return param_1;
            }
          }
        }
      }
    }
    else {
      while (0xfffffff5 < uVar1 - 0x3a) {
        pbVar2 = pbVar2 + 1;
        if (pbVar2 == param_2) {
          return param_2;
        }
        uVar1 = (uint)*pbVar2;
      }
    }
  }
  return param_1;
}



/* 00140370 FUN_00140370 */

undefined8 * FUN_00140370(long param_1,char *param_2)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x20;
  sVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 8;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 0014041c FUN_0014041c */

void FUN_0014041c(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00152c18;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x1a;
  uVar3 = *param_2;
  uVar4 = *param_3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 001404c4 FUN_001404c4 */

void FUN_001404c4(long param_1,undefined8 *param_2)

{
  void *__ptr;
  long lVar1;
  size_t __size;
  long *plVar2;
  
  plVar2 = *(long **)(param_1 + 0x10);
  (**(code **)(*plVar2 + 0x20))(plVar2);
  if ((*(ushort *)((long)plVar2 + 9) & 0xc0) != 0x40) {
    (**(code **)(*plVar2 + 0x28))(plVar2,param_2);
  }
  lVar1 = param_2[1];
  __ptr = (void *)*param_2;
  if ((ulong)param_2[2] < lVar1 + 2U) {
    __size = param_2[2] * 2;
    if (__size <= lVar1 + 0x3e2U) {
      __size = lVar1 + 0x3e2U;
    }
    param_2[2] = __size;
    __ptr = realloc(__ptr,__size);
    *param_2 = __ptr;
    if (__ptr == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar1 = param_2[1];
  }
  *(undefined2 *)((long)__ptr + lVar1) = 0x3a3a;
  plVar2 = *(long **)(param_1 + 0x18);
  lVar1 = *plVar2;
  param_2[1] = param_2[1] + 2;
  (**(code **)(lVar1 + 0x20))(plVar2,param_2);
  if ((*(ushort *)((long)plVar2 + 9) & 0xc0) == 0x40) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x001405c0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*plVar2 + 0x28))(plVar2,param_2);
  return;
}



/* 001412c0 FUN_001412c0 */

undefined8 * FUN_001412c0(long *param_1)

{
  long *plVar1;
  short *psVar2;
  char *pcVar3;
  long lVar4;
  long lVar5;
  long lVar6;
  long *plVar7;
  void *pvVar8;
  undefined8 *puVar9;
  undefined8 *puVar10;
  ushort uVar11;
  short *psVar12;
  long lVar13;
  undefined1 uVar14;
  short *psVar15;
  long *plVar16;
  size_t sVar17;
  uint uVar18;
  undefined8 *puVar19;
  undefined1 auVar20 [16];
  
  psVar15 = (short *)*param_1;
  psVar12 = (short *)param_1[1];
  if ((psVar15 == psVar12) || ((char)*psVar15 != 'r')) {
    uVar18 = 0;
    if (psVar15 != psVar12) goto LAB_00141324;
LAB_00141360:
    psVar15 = psVar12;
  }
  else {
    psVar15 = (short *)((long)psVar15 + 1);
    uVar18 = 4;
    *param_1 = (long)psVar15;
    if (psVar15 == psVar12) goto LAB_00141360;
LAB_00141324:
    if ((char)*psVar15 == 'V') {
      psVar15 = (short *)((long)psVar15 + 1);
      uVar18 = uVar18 | 2;
      *param_1 = (long)psVar15;
    }
    if (psVar15 == psVar12) goto LAB_00141360;
    if ((char)*psVar15 == 'K') {
      psVar15 = (short *)((long)psVar15 + 1);
      uVar18 = uVar18 | 1;
      *param_1 = (long)psVar15;
    }
  }
  if ((ulong)((long)psVar12 - (long)psVar15) < 2) {
LAB_00141370:
    puVar19 = (undefined8 *)0x0;
  }
  else {
    if (*psVar15 == 0x6f44) {
      pvVar8 = (void *)param_1[0x266];
      *param_1 = (long)(psVar15 + 1);
      lVar5 = *(long *)((long)pvVar8 + 8);
      puVar9 = pvVar8;
      if (lVar5 - 0xfd0U < 0xfffffffffffff00f || lVar5 == -0x21) {
        puVar9 = malloc(0x1000);
        if (puVar9 == (void *)0x0) {
LAB_00141864:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar5 = 0;
        *puVar9 = pvVar8;
        puVar9[1] = 0;
        param_1[0x266] = (long)puVar9;
      }
      *(long *)((long)puVar9 + 8) = lVar5 + 0x20;
      puVar19 = (undefined8 *)((long)puVar9 + lVar5 + 0x10);
      *puVar19 = &PTR_LAB_00150e68;
      *(undefined1 *)((long)puVar9 + lVar5 + 0x18) = 8;
      *(ushort *)((long)puVar9 + lVar5 + 0x19) =
           *(ushort *)((long)puVar9 + lVar5 + 0x19) & 0xf000 | 0x540;
      *(char **)((long)puVar9 + lVar5 + 0x20) = "noexcept";
      *(undefined8 *)((long)puVar9 + lVar5 + 0x28) = 8;
      goto LAB_00141600;
    }
    if (*psVar15 == 0x4f44) {
      *param_1 = (long)(psVar15 + 1);
      lVar5 = FUN_00132ffc(param_1);
      if (lVar5 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar3 = (char *)*param_1;
      if (pcVar3 == (char *)param_1[1]) {
        return (undefined8 *)0x0;
      }
      if (*pcVar3 != 'E') {
        return (undefined8 *)0x0;
      }
      pvVar8 = (void *)param_1[0x266];
      *param_1 = (long)(pcVar3 + 1);
      lVar13 = *(long *)((long)pvVar8 + 8);
      puVar9 = pvVar8;
      if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
        puVar9 = malloc(0x1000);
        if (puVar9 == (void *)0x0) goto LAB_00141864;
        lVar13 = 0;
        *puVar9 = pvVar8;
        puVar9[1] = 0;
        param_1[0x266] = (long)puVar9;
      }
      *(long *)((long)puVar9 + 8) = lVar13 + 0x20;
      puVar19 = (undefined8 *)((long)puVar9 + lVar13 + 0x10);
      *puVar19 = &PTR_LAB_00153078;
      uVar11 = *(ushort *)((long)puVar9 + lVar13 + 0x19);
      uVar14 = 0x11;
      *(long *)((long)puVar9 + lVar13 + 0x20) = lVar5;
    }
    else {
      if (*psVar15 != 0x7744) goto LAB_00141370;
      lVar5 = param_1[2];
      lVar13 = param_1[3];
      psVar15 = psVar15 + 1;
      plVar1 = param_1 + 5;
      *param_1 = (long)psVar15;
      while ((psVar15 == psVar12 || ((char)*psVar15 != 'E'))) {
        lVar4 = FUN_0012df4c(param_1);
        if (lVar4 == 0) {
          return (undefined8 *)0x0;
        }
        plVar16 = (long *)param_1[3];
        if (plVar16 == (long *)param_1[4]) {
          plVar7 = (long *)param_1[2];
          sVar17 = (long)plVar16 - (long)plVar7;
          if (plVar7 == plVar1) {
            pvVar8 = malloc(sVar17 * 2);
            if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
            if (plVar16 != plVar1) {
              memcpy(pvVar8,plVar1,sVar17);
            }
            param_1[2] = (long)pvVar8;
          }
          else {
            pvVar8 = realloc(plVar7,sVar17 * 2);
            param_1[2] = (long)pvVar8;
            if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
              abort();
            }
          }
          plVar16 = (long *)((long)pvVar8 + sVar17);
          param_1[4] = (long)((long)pvVar8 + ((long)sVar17 >> 2) * 8);
        }
        param_1[3] = (long)(plVar16 + 1);
        *plVar16 = lVar4;
        psVar12 = (short *)param_1[1];
        psVar15 = (short *)*param_1;
      }
      *param_1 = (long)((long)psVar15 + 1);
      auVar20 = FUN_00130060(param_1,lVar13 - lVar5 >> 3);
      pvVar8 = (void *)param_1[0x266];
      lVar5 = *(long *)((long)pvVar8 + 8);
      puVar9 = pvVar8;
      if (lVar5 - 0xfd0U < 0xfffffffffffff00f || lVar5 == -0x21) {
        puVar9 = malloc(0x1000);
        if (puVar9 == (void *)0x0) goto LAB_00141864;
        lVar5 = 0;
        *puVar9 = pvVar8;
        puVar9[1] = 0;
        param_1[0x266] = (long)puVar9;
      }
      *(long *)((long)puVar9 + 8) = lVar5 + 0x20;
      puVar19 = (undefined8 *)((long)puVar9 + lVar5 + 0x10);
      *puVar19 = &PTR_LAB_001530e8;
      uVar11 = *(ushort *)((long)puVar9 + lVar5 + 0x19);
      uVar14 = 0x12;
      *(undefined1 (*) [16])((long)puVar9 + lVar5 + 0x20) = auVar20;
    }
    *(undefined1 *)(puVar19 + 1) = uVar14;
    *(ushort *)((long)puVar19 + 9) = uVar11 & 0xf000 | 0x540;
  }
LAB_00141600:
  psVar15 = (short *)*param_1;
  psVar12 = (short *)param_1[1];
  if ((1 < (ulong)((long)psVar12 - (long)psVar15)) && (*psVar15 == 0x7844)) {
    psVar15 = psVar15 + 1;
    *param_1 = (long)psVar15;
  }
  if ((psVar15 == psVar12) || ((char)*psVar15 != 'F')) {
    return (undefined8 *)0x0;
  }
  psVar2 = (short *)((long)psVar15 + 1);
  *param_1 = (long)psVar2;
  if ((psVar2 != psVar12) && (*(char *)psVar2 == 'Y')) {
    *param_1 = (long)(psVar15 + 1);
  }
  lVar5 = FUN_0012df4c(param_1);
  if (lVar5 == 0) {
    return (undefined8 *)0x0;
  }
  lVar13 = param_1[2];
  lVar4 = param_1[3];
  plVar1 = param_1 + 5;
  do {
    while( true ) {
      psVar15 = (short *)*param_1;
      if (psVar15 != (short *)param_1[1]) break;
LAB_001416e4:
      if (1 < (ulong)(param_1[1] - (long)psVar15)) {
        if (*psVar15 == 0x4552) {
          uVar14 = 1;
          lVar6 = 2;
          goto LAB_001417c0;
        }
        if (*psVar15 == 0x454f) {
          lVar6 = 2;
          uVar14 = 2;
          goto LAB_001417c0;
        }
      }
      lVar6 = FUN_0012df4c(param_1);
      if (lVar6 == 0) {
        return (undefined8 *)0x0;
      }
      plVar16 = (long *)param_1[3];
      if (plVar16 == (long *)param_1[4]) {
        plVar7 = (long *)param_1[2];
        sVar17 = (long)plVar16 - (long)plVar7;
        if (plVar7 == plVar1) {
          pvVar8 = malloc(sVar17 * 2);
          if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (plVar16 != plVar1) {
            memcpy(pvVar8,plVar1,sVar17);
          }
          param_1[2] = (long)pvVar8;
        }
        else {
          pvVar8 = realloc(plVar7,sVar17 * 2);
          param_1[2] = (long)pvVar8;
          if (pvVar8 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        plVar16 = (long *)((long)pvVar8 + sVar17);
        param_1[4] = (long)((long)pvVar8 + ((long)sVar17 >> 2) * 8);
      }
      param_1[3] = (long)(plVar16 + 1);
      *plVar16 = lVar6;
    }
    if ((char)*psVar15 == 'E') break;
    if ((char)*psVar15 != 'v') goto LAB_001416e4;
    *param_1 = (long)((long)psVar15 + 1);
  } while( true );
  uVar14 = 0;
  lVar6 = 1;
LAB_001417c0:
  *param_1 = (long)((long)psVar15 + lVar6);
  auVar20 = FUN_00130060(param_1,lVar4 - lVar13 >> 3);
  pvVar8 = (void *)param_1[0x266];
  lVar13 = *(long *)((long)pvVar8 + 8);
  puVar9 = pvVar8;
  if (0xfffffffffffff00e < lVar13 - 0xfb0U && lVar13 != -0x41) {
LAB_0014180c:
    *(long *)((long)puVar9 + 8) = lVar13 + 0x40;
    puVar10 = (undefined8 *)((long)puVar9 + lVar13 + 0x10);
    *puVar10 = &PTR_LAB_00153158;
    *(undefined1 *)((long)puVar9 + lVar13 + 0x18) = 0x10;
    *(long *)((long)puVar9 + lVar13 + 0x20) = lVar5;
    *(undefined1 (*) [16])((long)puVar9 + lVar13 + 0x28) = auVar20;
    *(uint *)((long)puVar9 + lVar13 + 0x38) = uVar18;
    *(ushort *)((long)puVar9 + lVar13 + 0x19) =
         *(ushort *)((long)puVar9 + lVar13 + 0x19) & 0xf000 | 0x100;
    *(undefined1 *)((long)puVar9 + lVar13 + 0x3c) = uVar14;
    *(undefined8 **)((long)puVar9 + lVar13 + 0x40) = puVar19;
    return puVar10;
  }
  puVar9 = malloc(0x1000);
  if (puVar9 != (void *)0x0) {
    lVar13 = 0;
    *puVar9 = pvVar8;
    puVar9[1] = 0;
    param_1[0x266] = (long)puVar9;
    goto LAB_0014180c;
  }
  goto LAB_00141864;
}



/* 00141868 FUN_00141868 */

/* WARNING: Type propagation algorithm not settling */

undefined8 * FUN_00141868(long *param_1)

{
  byte *pbVar1;
  byte bVar2;
  ushort uVar3;
  long lVar4;
  undefined8 *puVar5;
  long lVar6;
  undefined8 *puVar7;
  undefined8 *puVar8;
  long lVar9;
  byte *pbVar10;
  byte *pbVar11;
  ulong uVar12;
  ulong uVar13;
  byte *pbVar14;
  uint uVar15;
  ulong uVar16;
  byte *pbVar17;
  byte *pbVar18;
  void *pvVar19;
  
  pbVar10 = (byte *)*param_1;
  pbVar1 = (byte *)param_1[1];
  if (pbVar10 == pbVar1) {
LAB_001419b8:
    uVar15 = 0;
  }
  else {
    if (*pbVar10 == 0x55) {
      pbVar18 = pbVar10 + 1;
      *param_1 = (long)pbVar18;
      if ((pbVar1 == pbVar18) || (*pbVar18 - 0x3a < 0xfffffff6)) {
        return (undefined8 *)0x0;
      }
      lVar4 = 0;
      pbVar18 = (byte *)0x0;
      do {
        pbVar17 = pbVar18;
        lVar6 = lVar4;
        pbVar14 = pbVar10 + lVar6 + 2;
        *param_1 = (long)pbVar14;
        uVar12 = (ulong)pbVar10[lVar6 + 1];
        pbVar18 = (byte *)(uVar12 + (long)pbVar17 * 10 + -0x30);
        if (pbVar14 == pbVar1) break;
        lVar4 = lVar6 + 1;
      } while (*pbVar14 - 0x30 < 10);
      if (pbVar1 + (-lVar6 - (long)pbVar10) + -2 < pbVar18) {
        return (undefined8 *)0x0;
      }
      pbVar11 = pbVar10 + uVar12 + (long)pbVar17 * 10 + lVar6 + -0x2e;
      *param_1 = (long)pbVar11;
      if (pbVar18 == (byte *)0x0) {
        return (undefined8 *)0x0;
      }
      if (((byte *)0x8 < pbVar18) &&
         (*(long *)(pbVar10 + lVar6 + 2) == 0x746f7270636a626f && pbVar10[lVar6 + 10] == 0x6f)) {
        *param_1 = (long)(pbVar10 + lVar6 + 0xb);
        param_1[1] = (long)pbVar11;
        if ((pbVar18 != (byte *)0x9) && (0xfffffff5 < pbVar10[lVar6 + 0xb] - 0x3a)) {
          uVar16 = 0;
          pbVar18 = pbVar10 + lVar6 + 0xc;
          uVar12 = (uVar12 + (long)pbVar17 * 10) - 0x3a;
          pbVar10 = pbVar10 + lVar6 + 0xc;
          do {
            pbVar14 = pbVar10;
            uVar13 = uVar12;
            *param_1 = (long)pbVar18;
            uVar16 = ((ulong)pbVar18[-1] + uVar16 * 10) - 0x30;
            if (uVar13 == 0) break;
            bVar2 = *pbVar18;
            pbVar18 = pbVar18 + 1;
            uVar12 = uVar13 - 1;
            pbVar10 = pbVar14 + 1;
          } while (bVar2 - 0x30 < 10);
          if (uVar16 <= uVar13) {
            *param_1 = (long)pbVar11;
            param_1[1] = (long)pbVar1;
            if (uVar16 == 0) {
              return (undefined8 *)0x0;
            }
            lVar4 = FUN_00141868(param_1);
            if (lVar4 == 0) {
              return (undefined8 *)0x0;
            }
            pvVar19 = (void *)param_1[0x266];
            lVar6 = *(long *)((long)pvVar19 + 8);
            puVar7 = pvVar19;
            if (lVar6 - 0xfc0U < 0xfffffffffffff00f || lVar6 == -0x31) {
              puVar7 = malloc(0x1000);
              if (puVar7 == (void *)0x0) goto LAB_00141c3c;
              lVar6 = 0;
              *puVar7 = pvVar19;
              puVar7[1] = 0;
              param_1[0x266] = (long)puVar7;
            }
            *(long *)((long)puVar7 + 8) = lVar6 + 0x30;
            puVar8 = (undefined8 *)((long)puVar7 + lVar6 + 0x10);
            *puVar8 = &PTR_LAB_001531c8;
            *(undefined1 *)((long)puVar7 + lVar6 + 0x18) = 0xb;
            *(long *)((long)puVar7 + lVar6 + 0x20) = lVar4;
            *(byte **)((long)puVar7 + lVar6 + 0x28) = pbVar14;
            *(ulong *)((long)puVar7 + lVar6 + 0x30) = uVar16;
            *(ushort *)((long)puVar7 + lVar6 + 0x19) =
                 *(ushort *)((long)puVar7 + lVar6 + 0x19) & 0xf000 | 0x540;
            return puVar8;
          }
        }
        *param_1 = (long)pbVar11;
        param_1[1] = (long)pbVar1;
        return (undefined8 *)0x0;
      }
      if ((pbVar11 == pbVar1) || (*pbVar11 != 0x49)) {
        lVar4 = 0;
      }
      else {
        lVar4 = FUN_00131844(param_1,0);
        if (lVar4 == 0) {
          return (undefined8 *)0x0;
        }
      }
      lVar6 = FUN_00141868(param_1);
      if (lVar6 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar19 = (void *)param_1[0x266];
      lVar9 = *(long *)((long)pvVar19 + 8);
      puVar7 = pvVar19;
      if (0xfffffffffffff00e < lVar9 - 0xfc0U && lVar9 != -0x31) {
LAB_00141ad0:
        *(long *)((long)puVar7 + 8) = lVar9 + 0x30;
        puVar8 = (undefined8 *)((long)puVar7 + lVar9 + 0x10);
        *puVar8 = &PTR_LAB_00153238;
        *(undefined1 *)((long)puVar7 + lVar9 + 0x18) = 2;
        *(long *)((long)puVar7 + lVar9 + 0x20) = lVar6;
        *(byte **)((long)puVar7 + lVar9 + 0x28) = pbVar14;
        *(byte **)((long)puVar7 + lVar9 + 0x30) = pbVar18;
        *(long *)((long)puVar7 + lVar9 + 0x38) = lVar4;
        *(ushort *)((long)puVar7 + lVar9 + 0x19) =
             *(ushort *)((long)puVar7 + lVar9 + 0x19) & 0xf000 | 0x540;
        return puVar8;
      }
      puVar7 = malloc(0x1000);
      if (puVar7 != (void *)0x0) {
        lVar9 = 0;
        *puVar7 = pvVar19;
        puVar7[1] = 0;
        param_1[0x266] = (long)puVar7;
        goto LAB_00141ad0;
      }
      goto LAB_00141c3c;
    }
    if (*pbVar10 != 0x72) goto LAB_001419b8;
    pbVar10 = pbVar10 + 1;
    uVar15 = 4;
    *param_1 = (long)pbVar10;
  }
  if (pbVar10 != pbVar1) {
    if (*pbVar10 == 0x56) {
      pbVar10 = pbVar10 + 1;
      uVar15 = uVar15 | 2;
      *param_1 = (long)pbVar10;
    }
    if ((pbVar10 != pbVar1) && (*pbVar10 == 0x4b)) {
      uVar15 = uVar15 | 1;
      *param_1 = (long)(pbVar10 + 1);
    }
  }
  puVar8 = (undefined8 *)FUN_0012df4c(param_1);
  puVar7 = puVar8;
  if ((puVar8 != (undefined8 *)0x0) && (uVar15 != 0)) {
    pvVar19 = (void *)param_1[0x266];
    lVar4 = *(long *)((long)pvVar19 + 8);
    puVar5 = pvVar19;
    if (lVar4 - 0xfd0U < 0xfffffffffffff00f || lVar4 == -0x21) {
      puVar5 = malloc(0x1000);
      if (puVar5 == (void *)0x0) {
LAB_00141c3c:
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar4 = 0;
      *puVar5 = pvVar19;
      puVar5[1] = 0;
      param_1[0x266] = (long)puVar5;
    }
    *(long *)((long)puVar5 + 8) = lVar4 + 0x20;
    uVar3 = *(ushort *)((long)puVar8 + 9);
    puVar7 = (undefined8 *)((long)puVar5 + lVar4 + 0x10);
    *puVar7 = &PTR_LAB_001532a8;
    *(undefined8 **)((long)puVar5 + lVar4 + 0x20) = puVar8;
    *(undefined1 *)((long)puVar5 + lVar4 + 0x18) = 3;
    *(uint *)((long)puVar5 + lVar4 + 0x1c) = uVar15;
    *(ushort *)((long)puVar5 + lVar4 + 0x19) =
         *(ushort *)((long)puVar5 + lVar4 + 0x19) & 0xf000 | uVar3 & 0xfc0;
  }
  return puVar7;
}



/* 00141c40 FUN_00141c40 */

undefined8 * FUN_00141c40(long param_1,char *param_2)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x20;
  sVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 8;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 00141cec FUN_00141cec */

undefined8 * FUN_00141cec(long param_1,char *param_2)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x20;
  sVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 8;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 00141d98 FUN_00141d98 */

undefined8 * FUN_00141d98(long param_1,char *param_2)

{
  undefined8 *puVar1;
  size_t sVar2;
  long lVar3;
  undefined8 *puVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar3 + 0x20;
  sVar2 = strlen(param_2);
  puVar4 = (undefined8 *)((long)puVar1 + lVar3 + 0x10);
  *puVar4 = &PTR_LAB_00150e68;
  *(undefined1 *)((long)puVar1 + lVar3 + 0x18) = 8;
  *(char **)((long)puVar1 + lVar3 + 0x20) = param_2;
  *(size_t *)((long)puVar1 + lVar3 + 0x28) = sVar2;
  *(ushort *)((long)puVar1 + lVar3 + 0x19) =
       *(ushort *)((long)puVar1 + lVar3 + 0x19) & 0xf000 | 0x540;
  return puVar4;
}



/* 00141e44 FUN_00141e44 */

void FUN_00141e44(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  undefined8 uVar5;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00153318;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 7;
  uVar3 = *param_3;
  uVar5 = *param_2;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = param_2[1];
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar5;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar3;
  return;
}



/* 00141ef0 FUN_00141ef0 */

void FUN_00141ef0(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00153388;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x1f;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 00141f90 FUN_00141f90 */

void FUN_00141f90(long param_1,undefined8 *param_2,undefined1 *param_3)

{
  undefined1 uVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 uVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar2 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar5;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  *(long *)((long)puVar2 + 8) = lVar3 + 0x20;
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_001533f8;
  uVar4 = *param_2;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0x20;
  uVar1 = *param_3;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = uVar4;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000 | 0x540;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x28) = uVar1;
  return;
}



/* 0014203c FUN_0014203c */

void FUN_0014203c(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  void *pvVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  
  pvVar3 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar3 + 8);
  puVar1 = pvVar3;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar3;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00153468;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 5;
  uVar5 = param_3[1];
  uVar4 = *param_3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = uVar5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 001420e8 FUN_001420e8 */

undefined8 * FUN_001420e8(long *param_1)

{
  byte *pbVar1;
  char *pcVar2;
  short *psVar3;
  char *pcVar4;
  byte *pbVar5;
  byte bVar6;
  undefined8 *puVar7;
  undefined8 *puVar8;
  ushort uVar9;
  long lVar10;
  long lVar11;
  byte *pbVar12;
  long lVar13;
  byte *pbVar14;
  void *pvVar15;
  long local_40;
  undefined8 *local_38;
  
  psVar3 = (short *)*param_1;
  pbVar5 = (byte *)param_1[1];
  if (((ulong)((long)pbVar5 - (long)psVar3) < 2) || (*psVar3 != 0x7644)) {
LAB_00142120:
    puVar7 = (undefined8 *)0x0;
  }
  else {
    pbVar1 = (byte *)(psVar3 + 1);
    *param_1 = (long)pbVar1;
    if ((pbVar5 == pbVar1) || (bVar6 = *pbVar1, bVar6 < 0x31)) {
LAB_001422d4:
      lVar13 = FUN_00132ffc();
      if (lVar13 == 0) {
        return (undefined8 *)0x0;
      }
      pcVar4 = (char *)*param_1;
      if ((pcVar4 == (char *)param_1[1]) || (*pcVar4 != '_')) goto LAB_00142120;
      *param_1 = (long)(pcVar4 + 1);
      lVar10 = FUN_0012df4c(param_1);
      if (lVar10 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar15 = (void *)param_1[0x266];
      lVar11 = *(long *)((long)pvVar15 + 8);
      puVar8 = pvVar15;
      if (lVar11 - 0xfd0U < 0xfffffffffffff00f || lVar11 == -0x21) {
        puVar8 = malloc(0x1000);
        if (puVar8 == (void *)0x0) {
LAB_001423a0:
                    /* WARNING: Subroutine does not return */
          std::terminate();
        }
        lVar11 = 0;
        *puVar8 = pvVar15;
        puVar8[1] = 0;
        param_1[0x266] = (long)puVar8;
      }
      *(long *)((long)puVar8 + 8) = lVar11 + 0x20;
      puVar7 = (undefined8 *)((long)puVar8 + lVar11 + 0x10);
      *puVar7 = &PTR_LAB_00153548;
      uVar9 = *(ushort *)((long)puVar8 + lVar11 + 0x19);
      *(long *)((long)puVar8 + lVar11 + 0x20) = lVar10;
      *(long *)((long)puVar8 + lVar11 + 0x28) = lVar13;
    }
    else {
      if (bVar6 < 0x3a) {
        pbVar14 = (byte *)(psVar3 + 1);
        pbVar12 = pbVar1;
        do {
          if (*pbVar12 - 0x3a < 0xfffffff6) goto LAB_00142194;
          pbVar12 = pbVar12 + 1;
          pbVar14 = pbVar14 + 1;
          *param_1 = (long)pbVar12;
        } while (pbVar12 != pbVar5);
        pbVar14 = pbVar5;
LAB_00142194:
        pvVar15 = (void *)param_1[0x266];
        lVar13 = *(long *)((long)pvVar15 + 8);
        puVar7 = pvVar15;
        if (lVar13 - 0xfd0U < 0xfffffffffffff00f || lVar13 == -0x21) {
          puVar7 = malloc(0x1000);
          if (puVar7 == (void *)0x0) goto LAB_001423a0;
          lVar13 = 0;
          *puVar7 = pvVar15;
          puVar7[1] = 0;
          param_1[0x266] = (long)puVar7;
        }
        *(long *)((long)puVar7 + 8) = lVar13 + 0x20;
        local_38 = (undefined8 *)((long)puVar7 + lVar13 + 0x10);
        *local_38 = &PTR_LAB_00150e68;
        *(byte **)((long)puVar7 + lVar13 + 0x20) = pbVar1;
        *(undefined1 *)((long)puVar7 + lVar13 + 0x18) = 8;
        *(long *)((long)puVar7 + lVar13 + 0x28) = (long)pbVar14 - (long)pbVar1;
        *(ushort *)((long)puVar7 + lVar13 + 0x19) =
             *(ushort *)((long)puVar7 + lVar13 + 0x19) & 0xf000 | 0x540;
        pcVar4 = (char *)*param_1;
        if ((pcVar4 != (char *)param_1[1]) && (*pcVar4 == '_')) {
          pcVar2 = pcVar4 + 1;
          *param_1 = (long)pcVar2;
          if ((pcVar2 != (char *)param_1[1]) && (*pcVar2 == 'p')) {
            *param_1 = (long)(pcVar4 + 2);
            puVar7 = (undefined8 *)FUN_00143ab0(param_1,&local_38);
            return puVar7;
          }
          local_40 = FUN_0012df4c();
          if (local_40 == 0) {
            return (undefined8 *)0x0;
          }
          puVar7 = (undefined8 *)FUN_00143b50(param_1,&local_40,&local_38);
          return puVar7;
        }
        goto LAB_00142120;
      }
      if (bVar6 != 0x5f) goto LAB_001422d4;
      *param_1 = (long)psVar3 + 3;
      lVar13 = FUN_0012df4c();
      if (lVar13 == 0) {
        return (undefined8 *)0x0;
      }
      pvVar15 = (void *)param_1[0x266];
      lVar10 = *(long *)((long)pvVar15 + 8);
      puVar8 = pvVar15;
      if (lVar10 - 0xfd0U < 0xfffffffffffff00f || lVar10 == -0x21) {
        puVar8 = malloc(0x1000);
        if (puVar8 == (void *)0x0) goto LAB_001423a0;
        lVar10 = 0;
        *puVar8 = pvVar15;
        puVar8[1] = 0;
        param_1[0x266] = (long)puVar8;
      }
      *(long *)((long)puVar8 + 8) = lVar10 + 0x20;
      puVar7 = (undefined8 *)((long)puVar8 + lVar10 + 0x10);
      *puVar7 = &PTR_LAB_00153548;
      uVar9 = *(ushort *)((long)puVar8 + lVar10 + 0x19);
      *(long *)((long)puVar8 + lVar10 + 0x20) = lVar13;
      *(undefined8 *)((long)puVar8 + lVar10 + 0x28) = 0;
    }
    *(undefined1 *)(puVar7 + 1) = 0x1d;
    *(ushort *)((long)puVar7 + 9) = uVar9 & 0xf000 | 0x540;
  }
  return puVar7;
}



/* 001423a4 FUN_001423a4 */

undefined8 * FUN_001423a4(long *param_1)

{
  short *psVar1;
  undefined8 *puVar2;
  long lVar3;
  undefined8 *puVar4;
  long lVar5;
  char *pcVar6;
  undefined8 uVar7;
  void *pvVar8;
  
  psVar1 = (short *)*param_1;
  if ((ulong)(param_1[1] - (long)psVar1) < 2) {
LAB_001423cc:
    puVar2 = (undefined8 *)FUN_0012f48c(param_1,0);
    return puVar2;
  }
  if (*psVar1 == 0x7354) {
    pcVar6 = "struct";
    uVar7 = 6;
  }
  else if (*psVar1 == 0x7554) {
    pcVar6 = "union";
    uVar7 = 5;
  }
  else {
    if (*psVar1 != 0x6554) goto LAB_001423cc;
    pcVar6 = "enum";
    uVar7 = 4;
  }
  *param_1 = (long)(psVar1 + 1);
  lVar3 = FUN_0012f48c(param_1,0);
  puVar2 = (undefined8 *)0x0;
  if (lVar3 != 0) {
    pvVar8 = (void *)param_1[0x266];
    lVar5 = *(long *)((long)pvVar8 + 8);
    puVar4 = pvVar8;
    if (lVar5 - 0xfc0U < 0xfffffffffffff00f || lVar5 == -0x31) {
      puVar4 = malloc(0x1000);
      if (puVar4 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        std::terminate();
      }
      lVar5 = 0;
      *puVar4 = pvVar8;
      puVar4[1] = 0;
      param_1[0x266] = (long)puVar4;
    }
    *(long *)((long)puVar4 + 8) = lVar5 + 0x30;
    puVar2 = (undefined8 *)((long)puVar4 + lVar5 + 0x10);
    *puVar2 = &PTR_LAB_00153698;
    *(undefined1 *)((long)puVar4 + lVar5 + 0x18) = 6;
    *(long *)((long)puVar4 + lVar5 + 0x30) = lVar3;
    *(char **)((long)puVar4 + lVar5 + 0x20) = pcVar6;
    *(undefined8 *)((long)puVar4 + lVar5 + 0x28) = uVar7;
    *(ushort *)((long)puVar4 + lVar5 + 0x19) =
         *(ushort *)((long)puVar4 + lVar5 + 0x19) & 0xf000 | 0x540;
  }
  return puVar2;
}



/* 001424f4 FUN_001424f4 */

void FUN_001424f4(long param_1,long *param_2)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  long lVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar5 + 8);
  puVar2 = pvVar5;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar5;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  lVar4 = *param_2;
  *(long *)((long)puVar2 + 8) = lVar3 + 0x20;
  uVar1 = *(ushort *)(lVar4 + 9);
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00153708;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0xc;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       uVar1 & 0xc0 | 0x500 | *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000;
  *(long *)((long)puVar2 + lVar3 + 0x20) = lVar4;
  return;
}



/* 001425a0 FUN_001425a0 */

void FUN_001425a0(long param_1,long *param_2,undefined4 *param_3)

{
  undefined4 uVar1;
  ushort uVar2;
  undefined8 *puVar3;
  long lVar4;
  long lVar5;
  void *pvVar6;
  
  pvVar6 = *(void **)(param_1 + 0x1330);
  lVar4 = *(long *)((long)pvVar6 + 8);
  puVar3 = pvVar6;
  if (lVar4 - 0xfd0U < 0xfffffffffffff00f || lVar4 == -0x21) {
    puVar3 = malloc(0x1000);
    if (puVar3 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar4 = 0;
    *puVar3 = pvVar6;
    puVar3[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar3;
  }
  lVar5 = *param_2;
  *(long *)((long)puVar3 + 8) = lVar4 + 0x20;
  uVar2 = *(ushort *)(lVar5 + 9);
  uVar1 = *param_3;
  *(undefined ***)((long)puVar3 + lVar4 + 0x10) = &PTR_LAB_00153778;
  *(undefined1 *)((long)puVar3 + lVar4 + 0x18) = 0xd;
  *(long *)((long)puVar3 + lVar4 + 0x20) = lVar5;
  *(undefined4 *)((long)puVar3 + lVar4 + 0x28) = uVar1;
  *(ushort *)((long)puVar3 + lVar4 + 0x19) =
       uVar2 & 0xc0 | 0x500 | *(ushort *)((long)puVar3 + lVar4 + 0x19) & 0xf000;
  *(undefined1 *)((long)puVar3 + lVar4 + 0x2c) = 0;
  return;
}



/* 0014265c FUN_0014265c */

void FUN_0014265c(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00153468;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  *(char **)((long)puVar1 + lVar2 + 0x28) = " complex";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = 8;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 0014270c FUN_0014270c */

void FUN_0014270c(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfc0U < 0xfffffffffffff00f || lVar2 == -0x31) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x30;
  uVar3 = *param_2;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00153468;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 5;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  *(char **)((long)puVar1 + lVar2 + 0x28) = " imaginary";
  *(undefined8 *)((long)puVar1 + lVar2 + 0x30) = 10;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  return;
}



/* 001427bc FUN_001427bc */

void FUN_001427bc(long param_1,undefined8 *param_2)

{
  void *pvVar1;
  long lVar2;
  long lVar3;
  ulong uVar4;
  size_t sVar5;
  long *plVar6;
  
  lVar2 = param_2[1];
  pvVar1 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar2 + 8U) {
    sVar5 = param_2[2] * 2;
    if (sVar5 <= lVar2 + 1000U) {
      sVar5 = lVar2 + 1000U;
    }
    param_2[2] = sVar5;
    pvVar1 = realloc(pvVar1,sVar5);
    *param_2 = pvVar1;
    if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
  }
  *(undefined8 *)((long)pvVar1 + lVar2) = 0x7470656378656f6e;
  lVar3 = param_2[1];
  pvVar1 = (void *)*param_2;
  uVar4 = lVar3 + 9;
  lVar2 = lVar3 + 8;
  *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
  param_2[1] = lVar2;
  if ((ulong)param_2[2] < uVar4) {
    sVar5 = param_2[2] * 2;
    if (sVar5 <= lVar3 + 0x3e9U) {
      sVar5 = lVar3 + 0x3e9U;
    }
    param_2[2] = sVar5;
    pvVar1 = realloc(pvVar1,sVar5);
    *param_2 = pvVar1;
    if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
    uVar4 = lVar2 + 1;
  }
  param_2[1] = uVar4;
  *(undefined1 *)((long)pvVar1 + lVar2) = 0x28;
  plVar6 = *(long **)(param_1 + 0x10);
  if ((*(ushort *)((long)plVar6 + 9) & 0x3f) < 0x13) {
    (**(code **)(*plVar6 + 0x20))(plVar6,param_2);
    if ((*(ushort *)((long)plVar6 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar6 + 0x28))(plVar6,param_2);
    }
  }
  else {
    lVar2 = param_2[1];
    pvVar1 = (void *)*param_2;
    uVar4 = lVar2 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + 1;
    if ((ulong)param_2[2] < uVar4) {
      sVar5 = param_2[2] * 2;
      if (sVar5 <= lVar2 + 0x3e1U) {
        sVar5 = lVar2 + 0x3e1U;
      }
      param_2[2] = sVar5;
      pvVar1 = realloc(pvVar1,sVar5);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
      uVar4 = lVar2 + 1;
    }
    param_2[1] = uVar4;
    lVar3 = *plVar6;
    *(undefined1 *)((long)pvVar1 + lVar2) = 0x28;
    (**(code **)(lVar3 + 0x20))(plVar6,param_2);
    if ((*(ushort *)((long)plVar6 + 9) & 0xc0) != 0x40) {
      (**(code **)(*plVar6 + 0x28))(plVar6,param_2);
    }
    lVar2 = param_2[1];
    pvVar1 = (void *)*param_2;
    uVar4 = lVar2 + 1;
    *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
    if ((ulong)param_2[2] < uVar4) {
      sVar5 = param_2[2] * 2;
      if (sVar5 <= lVar2 + 0x3e1U) {
        sVar5 = lVar2 + 0x3e1U;
      }
      param_2[2] = sVar5;
      pvVar1 = realloc(pvVar1,sVar5);
      *param_2 = pvVar1;
      if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      lVar2 = param_2[1];
      uVar4 = lVar2 + 1;
    }
    param_2[1] = uVar4;
    *(undefined1 *)((long)pvVar1 + lVar2) = 0x29;
  }
  lVar2 = param_2[1];
  pvVar1 = (void *)*param_2;
  uVar4 = lVar2 + 1;
  *(int *)(param_2 + 4) = *(int *)(param_2 + 4) + -1;
  if ((ulong)param_2[2] < uVar4) {
    sVar5 = param_2[2] * 2;
    if (sVar5 <= lVar2 + 0x3e1U) {
      sVar5 = lVar2 + 0x3e1U;
    }
    param_2[2] = sVar5;
    pvVar1 = realloc(pvVar1,sVar5);
    *param_2 = pvVar1;
    if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar2 = param_2[1];
    uVar4 = lVar2 + 1;
  }
  param_2[1] = uVar4;
  *(undefined1 *)((long)pvVar1 + lVar2) = 0x29;
  return;
}



/* 00143ab0 FUN_00143ab0 */

void FUN_00143ab0(long param_1,undefined8 *param_2)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  void *pvVar4;
  
  pvVar4 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar4 + 8);
  puVar1 = pvVar4;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar4;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_001534d8;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x1e;
  uVar3 = *param_2;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  return;
}



/* 00143b50 FUN_00143b50 */

void FUN_00143b50(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_00153548;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0x1d;
  uVar3 = *param_2;
  uVar4 = *param_3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x540;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar3;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar4;
  return;
}



/* 00143bf8 FUN_00143bf8 */

void FUN_00143bf8(long param_1,undefined8 *param_2)

{
  undefined8 uVar1;
  void *pvVar2;
  long lVar3;
  size_t sVar4;
  long *plVar5;
  
  lVar3 = param_2[1];
  pvVar2 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar3 + 0xdU) {
    sVar4 = param_2[2] * 2;
    if (sVar4 <= lVar3 + 0x3edU) {
      sVar4 = lVar3 + 0x3edU;
    }
    param_2[2] = sVar4;
    pvVar2 = realloc(pvVar2,sVar4);
    *param_2 = pvVar2;
    if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  uVar1 = CONCAT53(s_pixel_vector__00114b8e._8_5_,s_pixel_vector__00114b8e._5_3_);
  *(undefined8 *)((long)pvVar2 + lVar3) =
       CONCAT35(s_pixel_vector__00114b8e._5_3_,s_pixel_vector__00114b8e._0_5_);
  *(undefined8 *)((long)pvVar2 + lVar3 + 5) = uVar1;
  plVar5 = *(long **)(param_1 + 0x10);
  lVar3 = *plVar5;
  param_2[1] = param_2[1] + 0xd;
  (**(code **)(lVar3 + 0x20))(plVar5,param_2);
  if ((*(ushort *)((long)plVar5 + 9) & 0xc0) != 0x40) {
    (**(code **)(*plVar5 + 0x28))(plVar5,param_2);
  }
  lVar3 = param_2[1];
  pvVar2 = (void *)*param_2;
  if ((ulong)param_2[2] < lVar3 + 1U) {
    sVar4 = param_2[2] * 2;
    if (sVar4 <= lVar3 + 0x3e1U) {
      sVar4 = lVar3 + 0x3e1U;
    }
    param_2[2] = sVar4;
    pvVar2 = realloc(pvVar2,sVar4);
    *param_2 = pvVar2;
    if (pvVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    lVar3 = param_2[1];
  }
  *(undefined1 *)((long)pvVar2 + lVar3) = 0x5d;
  param_2[1] = param_2[1] + 1;
  return;
}



/* 00143e7c FUN_00143e7c */

void FUN_00143e7c(long param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 *puVar1;
  long lVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  void *pvVar5;
  
  pvVar5 = *(void **)(param_1 + 0x1330);
  lVar2 = *(long *)((long)pvVar5 + 8);
  puVar1 = pvVar5;
  if (lVar2 - 0xfd0U < 0xfffffffffffff00f || lVar2 == -0x21) {
    puVar1 = malloc(0x1000);
    if (puVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar2 = 0;
    *puVar1 = pvVar5;
    puVar1[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar1;
  }
  *(long *)((long)puVar1 + 8) = lVar2 + 0x20;
  *(undefined ***)((long)puVar1 + lVar2 + 0x10) = &PTR_LAB_001535b8;
  uVar4 = *param_2;
  *(undefined1 *)((long)puVar1 + lVar2 + 0x18) = 0xf;
  uVar3 = *param_3;
  *(ushort *)((long)puVar1 + lVar2 + 0x19) =
       *(ushort *)((long)puVar1 + lVar2 + 0x19) & 0xf000 | 0x400;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x20) = uVar4;
  *(undefined8 *)((long)puVar1 + lVar2 + 0x28) = uVar3;
  return;
}



/* 001440f8 FUN_001440f8 */

void FUN_001440f8(long param_1,undefined8 *param_2,long *param_3)

{
  ushort uVar1;
  undefined8 *puVar2;
  long lVar3;
  long lVar4;
  undefined8 uVar5;
  void *pvVar6;
  
  pvVar6 = *(void **)(param_1 + 0x1330);
  lVar3 = *(long *)((long)pvVar6 + 8);
  puVar2 = pvVar6;
  if (lVar3 - 0xfd0U < 0xfffffffffffff00f || lVar3 == -0x21) {
    puVar2 = malloc(0x1000);
    if (puVar2 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    lVar3 = 0;
    *puVar2 = pvVar6;
    puVar2[1] = 0;
    *(undefined8 **)(param_1 + 0x1330) = puVar2;
  }
  lVar4 = *param_3;
  *(long *)((long)puVar2 + 8) = lVar3 + 0x20;
  uVar1 = *(ushort *)(lVar4 + 9);
  *(undefined ***)((long)puVar2 + lVar3 + 0x10) = &PTR_LAB_00153628;
  uVar5 = *param_2;
  *(undefined1 *)((long)puVar2 + lVar3 + 0x18) = 0xe;
  *(ushort *)((long)puVar2 + lVar3 + 0x19) =
       uVar1 & 0xc0 | 0x500 | *(ushort *)((long)puVar2 + lVar3 + 0x19) & 0xf000;
  *(undefined8 *)((long)puVar2 + lVar3 + 0x20) = uVar5;
  *(long *)((long)puVar2 + lVar3 + 0x28) = lVar4;
  return;
}



/* 00144df4 FUN_00144df4 */

int FUN_00144df4(long param_1,undefined8 param_2)

{
  undefined8 *puVar1;
  long lVar2;
  ulong uVar3;
  ulong uVar4;
  long *plVar5;
  size_t __n;
  int iVar6;
  int iVar7;
  undefined8 *local_98;
  undefined8 *local_90;
  undefined8 *local_88;
  undefined8 local_80;
  undefined8 uStack_78;
  undefined8 uStack_70;
  undefined8 uStack_68;
  undefined8 local_60;
  undefined8 uStack_58;
  undefined8 uStack_50;
  undefined8 uStack_48;
  
  plVar5 = *(long **)(param_1 + 0x10);
  local_88 = (undefined8 *)((long)register0x00000008 + -0x40);
  uStack_78 = 0;
  local_80 = 0;
  uStack_68 = 0;
  uStack_70 = 0;
  uStack_58 = 0;
  local_60 = 0;
  uStack_48 = 0;
  uStack_50 = 0;
  iVar6 = *(int *)(param_1 + 0x18);
  local_98 = &local_80;
  local_90 = &local_80;
  do {
    do {
                    /* try { // try from 00144e44 to 00144e4f has its CatchHandler @ 00144f84 */
      lVar2 = (**(code **)(*plVar5 + 0x18))(plVar5,param_2);
      if (*(char *)(lVar2 + 8) != '\r') {
        if (local_98 == &local_80) {
          return iVar6;
        }
        goto LAB_00144f30;
      }
      plVar5 = *(long **)(lVar2 + 0x10);
      iVar7 = *(int *)(lVar2 + 0x18);
      if (iVar6 <= *(int *)(lVar2 + 0x18)) {
        iVar7 = iVar6;
      }
      if (local_90 == local_88) {
        __n = (long)local_90 - (long)local_98;
        if (local_98 == &local_80) {
          local_98 = malloc(__n * 2);
          if (local_98 == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
          if (local_90 != &local_80) {
            memcpy(local_98,&local_80,__n);
          }
        }
        else {
          local_98 = realloc(local_98,__n * 2);
          if (local_98 == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
            abort();
          }
        }
        local_90 = (undefined8 *)((long)local_98 + __n);
        local_88 = local_98 + ((long)__n >> 2);
      }
      puVar1 = local_90 + 1;
      *local_90 = plVar5;
      uVar3 = (long)puVar1 - (long)local_98 >> 3;
      iVar6 = iVar7;
      local_90 = puVar1;
    } while (uVar3 < 2);
    uVar4 = uVar3 - 1 >> 1;
    if (uVar3 <= uVar4) {
                    /* try { // try from 00144f58 to 00144f77 has its CatchHandler @ 00144f80 */
                    /* WARNING: Subroutine does not return */
      FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/demangle/ItaniumDemangle.h",0x95,
                   "Invalid access!");
    }
  } while (plVar5 != (long *)local_98[uVar4]);
  if (local_98 != &local_80) {
LAB_00144f30:
    free(local_98);
    iVar7 = iVar6;
  }
  return iVar7;
}



/* 00144fa0 operator.new */

/* operator new(unsigned long, std::nothrow_t const&) */

void * operator_new(ulong param_1,nothrow_t *param_2)

{
  void *pvVar1;
  
                    /* try { // try from 00144fac to 00144faf has its CatchHandler @ 00144fbc */
  pvVar1 = operator_new(param_1);
  return pvVar1;
}



/* 00144fd0 operator.new[] */

/* operator new[](unsigned long, std::nothrow_t const&) */

void * operator_new__(ulong param_1,nothrow_t *param_2)

{
  void *pvVar1;
  
                    /* try { // try from 00144fdc to 00144fdf has its CatchHandler @ 00144fec */
  pvVar1 = operator_new__(param_1);
  return pvVar1;
}



/* 00145000 operator.delete */

/* operator delete(void*) */

void operator_delete(void *param_1)

{
  free(param_1);
  return;
}



/* 00145008 operator.delete */

/* operator delete(void*, std::nothrow_t const&) */

void operator_delete(void *param_1,nothrow_t *param_2)

{
  operator_delete(param_1);
  return;
}



/* 00145010 operator.delete */

/* operator delete(void*, unsigned long) */

void operator_delete(void *param_1,ulong param_2)

{
  operator_delete(param_1);
  return;
}



/* 00145018 operator.delete[] */

/* operator delete[](void*) */

void operator_delete__(void *param_1)

{
  operator_delete(param_1);
  return;
}



/* 00145020 operator.delete[] */

/* operator delete[](void*, std::nothrow_t const&) */

void operator_delete__(void *param_1,nothrow_t *param_2)

{
  operator_delete__(param_1);
  return;
}



/* 00145028 operator.delete[] */

/* operator delete[](void*, unsigned long) */

void operator_delete__(void *param_1,ulong param_2)

{
  operator_delete__(param_1);
  return;
}



/* 00145030 operator.new */

/* operator new(unsigned long, std::align_val_t, std::nothrow_t const&) */

void * operator_new(void)

{
  void *pvVar1;
  
                    /* try { // try from 0014503c to 0014503f has its CatchHandler @ 0014504c */
  pvVar1 = operator_new();
  return pvVar1;
}



/* 00145060 operator.new[] */

/* operator new[](unsigned long, std::align_val_t, std::nothrow_t const&) */

void * operator_new__(void)

{
  void *pvVar1;
  
                    /* try { // try from 0014506c to 0014506f has its CatchHandler @ 0014507c */
  pvVar1 = operator_new__();
  return pvVar1;
}



/* 00145090 operator.delete */

/* operator delete(void*, std::align_val_t) */

void operator_delete(void *param_1)

{
  free(param_1);
  return;
}



/* 00145098 operator.delete */

/* operator delete(void*, std::align_val_t, std::nothrow_t const&) */

void operator_delete(void)

{
  operator_delete();
  return;
}



/* 001450a0 operator.delete */

/* operator delete(void*, unsigned long, std::align_val_t) */

void operator_delete(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  operator_delete(param_1,param_3);
  return;
}



/* 001450ac operator.delete[] */

/* operator delete[](void*, std::align_val_t) */

void operator_delete__(void)

{
  operator_delete();
  return;
}



/* 001450b4 operator.delete[] */

/* operator delete[](void*, std::align_val_t, std::nothrow_t const&) */

void operator_delete__(void)

{
  operator_delete__();
  return;
}



/* 001450bc operator.delete[] */

/* operator delete[](void*, unsigned long, std::align_val_t) */

void operator_delete__(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  operator_delete__(param_1,param_3);
  return;
}



/* 001450c8 FUN_001450c8 */

undefined8 FUN_001450c8(undefined8 *param_1)

{
  return *param_1;
}



/* 001450d4 FUN_001450d4 */

bool FUN_001450d4(ulong *param_1)

{
  return *param_1 >> 8 == 0x434c4e47432b2b;
}



/* 001450f8 __cxa_allocate_exception */

long __cxa_allocate_exception(long param_1)

{
  void *__s;
  
                    /* try { // try from 0014510c to 00145113 has its CatchHandler @ 00145144 */
  __s = (void *)FUN_001458c4(param_1 + 0x8fU & 0xfffffffffffffff0);
  if (__s == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
    std::terminate();
  }
  memset(__s,0,param_1 + 0x8fU & 0xfffffffffffffff0);
  return (long)__s + 0x80;
}



/* 00145148 __cxa_begin_catch */

ulong * __cxa_begin_catch(ulong *param_1)

{
  int iVar1;
  int iVar2;
  long *plVar3;
  ulong *puVar4;
  ulong *puVar5;
  ulong uVar6;
  
  uVar6 = *param_1;
                    /* try { // try from 0014515c to 0014515f has its CatchHandler @ 001451e0 */
  plVar3 = (long *)__cxa_get_globals();
  puVar4 = param_1 + -0xc;
  if (uVar6 >> 8 == 0x434c4e47432b2b) {
    iVar2 = (int)param_1[-5];
    puVar5 = (ulong *)*plVar3;
    iVar1 = -iVar2;
    if (-1 < iVar2) {
      iVar1 = iVar2;
    }
    *(int *)(param_1 + -5) = iVar1 + 1;
    if (puVar4 != puVar5) {
      param_1[-6] = (ulong)puVar5;
      *plVar3 = (long)puVar4;
    }
    param_1 = (ulong *)param_1[-1];
    *(int *)(plVar3 + 1) = (int)plVar3[1] + -1;
  }
  else {
    if (*plVar3 != 0) {
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    *plVar3 = (long)puVar4;
    param_1 = param_1 + 4;
  }
  return param_1;
}



/* 001451e4 __cxa_free_exception */

void __cxa_free_exception(long param_1)

{
                    /* try { // try from 001451f4 to 001451f7 has its CatchHandler @ 00145204 */
  FUN_00145a98(param_1 + -0x80);
  return;
}



/* 00145208 __cxa_init_primary_exception */

long __cxa_init_primary_exception(long param_1,undefined8 param_2,undefined8 param_3)

{
  undefined8 uVar1;
  
  *(undefined8 *)(param_1 + -0x78) = 0;
  uVar1 = std::get_unexpected();
  *(undefined8 *)(param_1 + -0x60) = uVar1;
  uVar1 = std::get_terminate();
  *(undefined8 *)(param_1 + -0x70) = param_2;
  *(undefined8 *)(param_1 + -0x68) = param_3;
  *(undefined8 *)(param_1 + -0x58) = uVar1;
  *(undefined8 *)(param_1 + -0x20) = 0x434c4e47432b2b00;
  *(code **)(param_1 + -0x18) = FUN_00145278;
  return param_1 + -0x80;
}



/* 00145278 FUN_00145278 */

void FUN_00145278(int param_1,long param_2)

{
  long lVar1;
  
  if (param_1 != 1) {
    FUN_0012ab60(*(undefined8 *)(param_2 + -0x38));
                    /* WARNING: Subroutine does not return */
                    /* catch(type#1 @ 00000000) { ... } // from try @ 001452b0 with catch @ 001452d8
                        */
    FUN_00121e4c();
  }
  lVar1 = FUN_00146d70(0xffffffffffffffff,param_2 + -0x58);
  if (lVar1 == 1) {
    if (*(code **)(param_2 + -0x48) != (code *)0x0) {
                    /* try { // try from 001452b0 to 001452b7 has its CatchHandler @ 001452d8 */
      (**(code **)(param_2 + -0x48))(param_2 + 0x20);
    }
                    /* try { // try from 001452bc to 001452bf has its CatchHandler @ 001452dc */
    FUN_00145a98(param_2 + -0x60);
  }
  return;
}



/* 001452e0 __cxa_allocate_dependent_exception */

void __cxa_allocate_dependent_exception(void)

{
  undefined8 *puVar1;
  
  puVar1 = (undefined8 *)FUN_001458c4(0x80);
  if (puVar1 == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
    std::terminate();
  }
  puVar1[5] = 0;
  puVar1[4] = 0;
  puVar1[7] = 0;
  puVar1[6] = 0;
  puVar1[9] = 0;
  puVar1[8] = 0;
  puVar1[0xb] = 0;
  puVar1[10] = 0;
  puVar1[0xd] = 0;
  puVar1[0xc] = 0;
  puVar1[0xf] = 0;
  puVar1[0xe] = 0;
  puVar1[1] = 0;
  *puVar1 = 0;
  puVar1[3] = 0;
  puVar1[2] = 0;
  return;
}



/* 00145324 __cxa_throw */

undefined8 __cxa_throw(undefined8 param_1,undefined8 param_2,undefined8 param_3)

{
  long lVar1;
  
  lVar1 = __cxa_get_globals();
  *(int *)(lVar1 + 8) = *(int *)(lVar1 + 8) + 1;
  lVar1 = __cxa_init_primary_exception(param_1,param_2,param_3);
  *(undefined8 *)(lVar1 + 8) = 1;
  FUN_00146da0(lVar1 + 0x60);
  lVar1 = FUN_00145380(lVar1);
  __cxa_begin_catch(lVar1 + 0x60);
  lVar1 = FUN_0012ab60(*(undefined8 *)(lVar1 + 0x28));
  return *(undefined8 *)(lVar1 + -8);
}



/* 00145380 FUN_00145380 */

undefined8 FUN_00145380(long param_1)

{
  long lVar1;
  
  __cxa_begin_catch(param_1 + 0x60);
  lVar1 = FUN_0012ab60(*(undefined8 *)(param_1 + 0x28));
  return *(undefined8 *)(lVar1 + -8);
}



/* 001453a4 __cxa_get_exception_ptr */

undefined8 __cxa_get_exception_ptr(long param_1)

{
  return *(undefined8 *)(param_1 + -8);
}



/* 001453b0 __cxa_end_catch */

void __cxa_end_catch(void)

{
  int iVar1;
  long *plVar2;
  long lVar3;
  long lVar4;
  
  plVar2 = (long *)__cxa_get_globals_fast();
  lVar3 = *plVar2;
  if (lVar3 == 0) {
    return;
  }
  if (*(ulong *)(lVar3 + 0x60) >> 8 == 0x434c4e47432b2b) {
    iVar1 = *(int *)(lVar3 + 0x38);
    if (-1 < iVar1) {
      *(int *)(lVar3 + 0x38) = iVar1 + -1;
      if (iVar1 + -1 != 0) {
        return;
      }
      *plVar2 = *(long *)(lVar3 + 0x30);
      lVar4 = lVar3;
      if (*(char *)(lVar3 + 0x60) == '\x01') {
        lVar4 = *(long *)(lVar3 + 8) + -0x80;
        FUN_00145a98(lVar3);
      }
      lVar3 = FUN_00146d70(0xffffffffffffffff,lVar4 + 8);
      if (lVar3 != 1) {
        return;
      }
      if (*(code **)(lVar4 + 0x18) != (code *)0x0) {
                    /* try { // try from 00145444 to 0014544b has its CatchHandler @ 00145494 */
        (**(code **)(lVar4 + 0x18))(lVar4 + 0x80);
      }
                    /* try { // try from 0014544c to 00145453 has its CatchHandler @ 00145498 */
      FUN_00145a98(lVar4);
      return;
    }
    *(int *)(lVar3 + 0x38) = iVar1 + 1;
    if (iVar1 != -1) {
      return;
    }
    lVar3 = *(long *)(lVar3 + 0x30);
  }
  else {
    FUN_001471ac((ulong *)(lVar3 + 0x60));
    lVar3 = 0;
  }
  *plVar2 = lVar3;
  return;
}



/* 0014549c __cxa_decrement_exception_refcount */

void __cxa_decrement_exception_refcount(long param_1)

{
  long lVar1;
  
  if ((param_1 != 0) && (lVar1 = FUN_00146d70(0xffffffffffffffff,param_1 + -0x78), lVar1 == 1)) {
    if (*(code **)(param_1 + -0x68) != (code *)0x0) {
                    /* try { // try from 001454d0 to 001454d7 has its CatchHandler @ 001454f0 */
      (**(code **)(param_1 + -0x68))(param_1);
    }
                    /* try { // try from 001454dc to 001454df has its CatchHandler @ 001454f4 */
    FUN_00145a98(param_1 + -0x80);
  }
  return;
}



/* 001454f8 __cxa_current_exception_type */

undefined8 __cxa_current_exception_type(void)

{
  long *plVar1;
  undefined8 uVar2;
  long lVar3;
  
  plVar1 = (long *)__cxa_get_globals_fast();
  uVar2 = 0;
  if (plVar1 != (long *)0x0) {
    lVar3 = *plVar1;
    if ((lVar3 == 0) || (*(ulong *)(lVar3 + 0x60) >> 8 != 0x434c4e47432b2b)) {
      uVar2 = 0;
    }
    else {
      uVar2 = *(undefined8 *)(lVar3 + 0x10);
    }
  }
  return uVar2;
}



/* 00145548 __cxa_rethrow */

void __cxa_rethrow(void)

{
  int iVar1;
  int iVar2;
  long *plVar3;
  ulong uVar4;
  long lVar5;
  ulong *puVar6;
  ulong uVar7;
  long lVar8;
  
  plVar3 = (long *)__cxa_get_globals();
  lVar8 = *plVar3;
  if (lVar8 != 0) {
    puVar6 = (ulong *)(lVar8 + 0x60);
    uVar4 = *puVar6;
    if ((uVar4 & 0xffffffffffffff00) == 0x434c4e47432b2b00) {
      lVar5 = plVar3[1];
      *(int *)(lVar8 + 0x38) = -*(int *)(lVar8 + 0x38);
      *(int *)(plVar3 + 1) = (int)lVar5 + 1;
    }
    else {
      *plVar3 = 0;
    }
    FUN_00146da0(puVar6);
    uVar7 = *puVar6;
                    /* try { // try from 001455bc to 001455bf has its CatchHandler @ 00145628 */
    plVar3 = (long *)__cxa_get_globals();
    if ((uVar7 & 0xffffffffffffff00) == 0x434c4e47432b2b00) {
      iVar2 = *(int *)(lVar8 + 0x38);
      lVar5 = *plVar3;
      iVar1 = -iVar2;
      if (-1 < iVar2) {
        iVar1 = iVar2;
      }
      *(int *)(lVar8 + 0x38) = iVar1 + 1;
      if (lVar8 != lVar5) {
        *(long *)(lVar8 + 0x30) = lVar5;
        *plVar3 = lVar8;
      }
      *(int *)(plVar3 + 1) = (int)plVar3[1] + -1;
    }
    else {
      if (*plVar3 != 0) goto LAB_00145568;
      *plVar3 = lVar8;
    }
    if ((uVar4 & 0xffffffffffffff00) == 0x434c4e47432b2b00) {
      FUN_0012ab60(*(undefined8 *)(lVar8 + 0x28));
                    /* WARNING: Subroutine does not return */
                    /* catch(type#1 @ 00000000) { ... } // from try @ 001455bc with catch @ 00145628
                        */
      FUN_00121e4c();
    }
  }
LAB_00145568:
                    /* WARNING: Subroutine does not return */
  std::terminate();
}



/* 0014562c __cxa_increment_exception_refcount */

void __cxa_increment_exception_refcount(long param_1)

{
  if (param_1 != 0) {
    FUN_00146d70(1,param_1 + -0x78);
  }
  return;
}



/* 00145658 __cxa_current_primary_exception */

long __cxa_current_primary_exception(void)

{
  long *plVar1;
  long lVar2;
  long lVar3;
  
                    /* try { // try from 00145668 to 0014566b has its CatchHandler @ 001456d4 */
  plVar1 = (long *)__cxa_get_globals_fast();
  lVar2 = 0;
  if (plVar1 != (long *)0x0) {
    lVar3 = *plVar1;
    if ((lVar3 == 0) || (*(ulong *)(lVar3 + 0x60) >> 8 != 0x434c4e47432b2b)) {
      lVar2 = 0;
    }
    else {
      if ((*(ulong *)(lVar3 + 0x60) & 0xff) == 1) {
        lVar3 = *(long *)(lVar3 + 8) + -0x80;
      }
      lVar2 = lVar3 + 0x80;
      FUN_00146d70(1,lVar3 + 8);
    }
  }
  return lVar2;
}



/* 001456d8 __cxa_rethrow_primary_exception */

void __cxa_rethrow_primary_exception(long param_1)

{
  int iVar1;
  int iVar2;
  undefined8 *puVar3;
  undefined8 uVar4;
  long lVar5;
  long *plVar6;
  undefined8 *puVar7;
  ulong uVar8;
  ulong *puVar9;
  
  if (param_1 != 0) {
    puVar3 = (undefined8 *)FUN_001458c4(0x80);
    if (puVar3 == (undefined8 *)0x0) {
LAB_001457f0:
                    /* WARNING: Subroutine does not return */
      std::terminate();
    }
    puVar3[0xf] = 0;
    puVar3[0xe] = 0;
    puVar3[1] = 0;
    *puVar3 = 0;
    puVar3[3] = 0;
    puVar3[2] = 0;
    puVar3[5] = 0;
    puVar3[4] = 0;
    puVar3[7] = 0;
    puVar3[6] = 0;
    puVar3[9] = 0;
    puVar3[8] = 0;
    puVar3[0xb] = 0;
    puVar3[10] = 0;
    puVar9 = puVar3 + 0xc;
    puVar3[0xd] = 0;
    *puVar9 = 0;
    puVar3[1] = param_1;
    FUN_00146d70(1,param_1 + -0x78);
    puVar3[2] = *(undefined8 *)(param_1 + -0x70);
    uVar4 = std::get_unexpected();
    puVar3[4] = uVar4;
    uVar4 = std::get_terminate();
    puVar3[5] = uVar4;
    *puVar9 = 0x434c4e47432b2b01;
    lVar5 = __cxa_get_globals();
    iVar1 = *(int *)(lVar5 + 8);
    puVar3[0xd] = &LAB_001457f8;
    *(int *)(lVar5 + 8) = iVar1 + 1;
    FUN_00146da0(puVar9);
    uVar8 = *puVar9;
                    /* try { // try from 00145788 to 0014578b has its CatchHandler @ 001457f4 */
    plVar6 = (long *)__cxa_get_globals();
    if ((uVar8 & 0xffffffffffffff00) == 0x434c4e47432b2b00) {
      iVar2 = *(int *)(puVar3 + 7);
      puVar7 = (undefined8 *)*plVar6;
      iVar1 = -iVar2;
      if (-1 < iVar2) {
        iVar1 = iVar2;
      }
      *(int *)(puVar3 + 7) = iVar1 + 1;
      if (puVar3 != puVar7) {
        puVar3[6] = puVar7;
        *plVar6 = (long)puVar3;
      }
      *(int *)(plVar6 + 1) = (int)plVar6[1] + -1;
    }
    else {
      if (*plVar6 != 0) goto LAB_001457f0;
      *plVar6 = (long)puVar3;
    }
  }
  return;
}



/* 0014586c __cxa_uncaught_exception */

bool __cxa_uncaught_exception(void)

{
  bool bVar1;
  long lVar2;
  
                    /* try { // try from 00145878 to 0014587b has its CatchHandler @ 00145898 */
  lVar2 = __cxa_get_globals_fast();
  bVar1 = false;
  if (lVar2 != 0) {
    bVar1 = *(int *)(lVar2 + 8) != 0;
  }
  return bVar1;
}



/* 0014589c __cxa_uncaught_exceptions */

undefined4 __cxa_uncaught_exceptions(void)

{
  undefined4 uVar1;
  long lVar2;
  
                    /* try { // try from 001458a8 to 001458ab has its CatchHandler @ 001458c0 */
  lVar2 = __cxa_get_globals_fast();
  uVar1 = 0;
  if (lVar2 != 0) {
    uVar1 = *(undefined4 *)(lVar2 + 8);
  }
  return uVar1;
}



/* 001458c4 FUN_001458c4 */

void FUN_001458c4(size_t param_1)

{
  void *local_8;
  
  local_8 = (void *)0x0;
  if (param_1 < 2) {
    param_1 = 1;
  }
  posix_memalign(&local_8,0x10,param_1);
  if (local_8 == (void *)0x0) {
    FUN_00145910(param_1);
  }
  return;
}



/* 00145910 FUN_00145910 */

ushort * FUN_00145910(long param_1)

{
  ulong uVar1;
  ushort uVar2;
  ushort uVar3;
  ushort *puVar4;
  ulong uVar5;
  ushort *puVar6;
  ulong uVar7;
  ulong uVar8;
  ushort *puVar9;
  
  pthread_mutex_lock((pthread_mutex_t *)&DAT_001585d0);
  if (DAT_001585f8 == (ushort *)0x0) {
    DAT_001585f8 = (ushort *)&DAT_0015860c;
    DAT_0015860c = 0x7d0080;
  }
  else if (DAT_001585f8 == (ushort *)&DAT_00158800) goto LAB_001459cc;
  uVar5 = param_1 + 3U >> 2;
  uVar1 = uVar5 + 1;
  puVar4 = (ushort *)0x0;
  puVar6 = DAT_001585f8;
  do {
    puVar9 = puVar6 + 2;
    if (((ulong)puVar9 & 0xf) != 0) {
                    /* try { // try from 00145a54 to 00145a73 has its CatchHandler @ 00145a7c */
                    /* WARNING: Subroutine does not return */
      FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/fallback_malloc.cpp",0x92,
                   &DAT_001128c8);
    }
    uVar2 = puVar6[1];
    uVar8 = (ulong)uVar2;
    uVar7 = (ulong)((uint)uVar2 - (int)uVar1 & 3);
    if (uVar8 <= uVar1) {
      uVar7 = 0;
    }
    if (uVar7 + uVar1 < uVar8) {
      uVar3 = (ushort)(uVar7 + uVar1);
      uVar2 = uVar2 - uVar3;
      puVar4 = puVar6 + (ulong)uVar2 * 2;
      puVar6[1] = uVar2;
      puVar9 = puVar4 + 2;
      *puVar4 = 0;
      puVar4[1] = uVar3;
      if (((ulong)puVar9 & 0xf) != 0) {
                    /* try { // try from 001459f4 to 00145a13 has its CatchHandler @ 00145a74 */
                    /* WARNING: Subroutine does not return */
        FUN_0012b1a0("%s:%d: %s","out/llvm-project/libcxxabi/src/fallback_malloc.cpp",0xa7,
                     &DAT_001128c8);
      }
      goto code_r0x00145a38;
    }
    if (uVar5 < uVar8) {
      if (puVar4 == (ushort *)0x0) {
        DAT_001585f8 = (ushort *)(&DAT_00158600 + (ulong)*puVar6 * 4);
        *puVar6 = 0;
      }
      else {
        *puVar4 = *puVar6;
        *puVar6 = 0;
      }
      goto code_r0x00145a38;
    }
    uVar2 = *puVar6;
    puVar4 = puVar6;
    puVar6 = (ushort *)(&DAT_00158600 + (ulong)uVar2 * 4);
  } while ((ulong)uVar2 != 0x80);
LAB_001459cc:
  puVar9 = (ushort *)0x0;
code_r0x00145a38:
  pthread_mutex_unlock((pthread_mutex_t *)&DAT_001585d0);
  return puVar9;
}



/* 00145a98 FUN_00145a98 */

ulong FUN_00145a98(undefined *param_1)

{
  ushort uVar1;
  uint uVar2;
  ulong extraout_x0;
  int iVar3;
  ushort *puVar4;
  ushort *puVar5;
  ushort *puVar6;
  
  if ((param_1 < &DAT_00158600) || ((undefined *)0x1587ff < param_1)) {
    free(param_1);
    return extraout_x0;
  }
  puVar6 = (ushort *)(param_1 + -4);
  pthread_mutex_lock((pthread_mutex_t *)&DAT_001585d0);
  if ((DAT_001585f8 != (ushort *)0x0) && (DAT_001585f8 != (ushort *)&DAT_00158800)) {
    puVar4 = (ushort *)0x0;
    puVar5 = DAT_001585f8;
    do {
      uVar1 = puVar5[1];
      if (puVar5 + (ulong)uVar1 * 2 == puVar6) {
        puVar5[1] = *(short *)(param_1 + -2) + uVar1;
        goto code_r0x00145bac;
      }
      if (puVar6 + (ulong)*(ushort *)(param_1 + -2) * 2 == puVar5) {
        *(ushort *)(param_1 + -2) = *(ushort *)(param_1 + -2) + uVar1;
        if (puVar4 == (ushort *)0x0) {
          DAT_001585f8 = puVar6;
          *puVar6 = *puVar5;
        }
        else {
          *puVar4 = (ushort)((int)puVar6 - 0x158600U >> 2);
        }
        goto code_r0x00145bac;
      }
      uVar1 = *puVar5;
      puVar4 = puVar5;
      puVar5 = (ushort *)(&DAT_00158600 + (ulong)uVar1 * 4);
    } while ((ulong)uVar1 != 0x80);
  }
  iVar3 = (int)DAT_001585f8;
  DAT_001585f8 = puVar6;
  *puVar6 = (ushort)(iVar3 - 0x158600U >> 2);
code_r0x00145bac:
  uVar2 = pthread_mutex_unlock((pthread_mutex_t *)&DAT_001585d0);
  return (ulong)uVar2;
}



/* 00145bc8 __gxx_personality_v0 */

undefined8 __gxx_personality_v0(int param_1,uint param_2,ulong param_3,long param_4,long param_5)

{
  byte bVar1;
  int iVar2;
  ulong uVar3;
  byte *pbVar4;
  byte bVar5;
  char *pcVar6;
  byte *pbVar7;
  byte *pbVar8;
  undefined8 uVar9;
  long *plVar10;
  byte *pbVar11;
  byte *extraout_x9;
  ulong uVar12;
  ulong uVar13;
  undefined8 uVar14;
  undefined8 uVar15;
  long lVar16;
  byte *pbVar17;
  long lVar18;
  ulong uVar19;
  byte *pbVar20;
  byte *unaff_x28;
  long lVar21;
  undefined *puStack_130;
  byte *pbStack_128;
  long lStack_120;
  code *pcStack_118;
  byte *pbStack_110;
  byte *pbStack_108;
  ulong uStack_100;
  undefined8 uStack_f8;
  byte *pbStack_f0;
  byte *pbStack_e8;
  byte *pbStack_e0;
  ulong uStack_d8;
  long lStack_d0;
  long lStack_c8;
  long local_b8;
  char *local_b0;
  byte *local_a8;
  byte *local_a0;
  undefined8 local_98;
  ulong local_90;
  ulong local_88;
  byte *local_80;
  byte *local_78;
  byte *local_70;
  undefined8 local_68;
  
  if (param_1 != 1) {
    return 3;
  }
  if (param_4 == 0) {
    return 3;
  }
  if (param_5 == 0) {
    return 3;
  }
  if ((param_2 == 6) && ((byte *)(param_3 & 0xffffffffffffff00) == (byte *)0x434c4e47432b2b00)) {
    iVar2 = *(int *)(param_4 + -0x24);
    uVar15 = *(undefined8 *)(param_4 + -0x10);
    thunk_FUN_00147334(param_5,0,param_4);
    thunk_FUN_00147334(param_5,1,(long)iVar2);
    FUN_00147200(param_5,uVar15);
    if (-1 < iVar2) {
      return 7;
    }
    goto LAB_00145c6c;
  }
  if ((param_2 & 1) == 0) {
    if ((param_2 >> 1 & 1) == 0) {
      return 3;
    }
    if (((param_2 ^ 0xffffffff) & 0xc) == 0) {
      lVar16 = 0;
LAB_00145c90:
      uVar19 = 0;
      goto LAB_00145c94;
    }
  }
  else if ((param_2 & 0xe) != 0) {
    return 3;
  }
  pcVar6 = (char *)FUN_00147144(param_5);
  if (pcVar6 == (char *)0x0) {
    return 8;
  }
  pbVar7 = (byte *)FUN_001471d0(param_5);
  uVar19 = FUN_00147178(param_5);
  local_70 = (byte *)(pcVar6 + 1);
  if (*pcVar6 == -1) {
    local_88 = uVar19;
  }
  else {
    local_88 = FUN_00146380(&local_70,*pcVar6,0);
  }
  pbVar11 = local_70 + 1;
  local_90 = (ulong)*local_70;
  if (local_90 == 0xff) {
    local_80 = (byte *)0x0;
  }
  else {
    uVar13 = 0;
    uVar12 = 0;
    pbVar20 = pbVar11;
    do {
      pbVar11 = pbVar20 + 1;
      bVar1 = *pbVar20;
      uVar3 = uVar13 & 0x3f;
      uVar13 = uVar13 + 7;
      uVar12 = ((ulong)bVar1 & 0x7f) << uVar3 | uVar12;
      pbVar20 = pbVar11;
    } while ((char)bVar1 < '\0');
    local_80 = pbVar11 + uVar12;
  }
  uVar13 = 0;
  local_98 = 0;
  pbVar20 = pbVar7 + ~uVar19;
  uVar19 = (ulong)*pbVar11;
  pbVar11 = pbVar11 + 1;
  do {
    pbVar17 = pbVar11 + 1;
    bVar1 = *pbVar11;
    uVar12 = uVar13 & 0x3f;
    uVar13 = uVar13 + 7;
    local_98 = ((ulong)bVar1 & 0x7f) << uVar12 | local_98;
    pbVar11 = pbVar17;
  } while ((char)bVar1 < '\0');
  local_98 = local_98 & 0xffffffff;
  pbVar11 = pbVar17 + local_98;
  local_b0 = pcVar6;
  local_a0 = (byte *)(param_3 & 0xffffffffffffff00);
  local_78 = pbVar17;
  local_70 = pbVar17;
  do {
    if (pbVar11 <= local_78) break;
    pbVar7 = (byte *)FUN_00146380(&local_78,uVar19,0);
    unaff_x28 = (byte *)FUN_00146380(&local_78,uVar19,0);
    lVar16 = FUN_00146380(&local_78,uVar19,0);
    uVar13 = 0;
    uVar12 = 0;
    pbVar8 = local_78;
    do {
      local_78 = pbVar8 + 1;
      bVar1 = *pbVar8;
      uVar3 = uVar13 & 0x3f;
      uVar13 = uVar13 + 7;
      uVar12 = ((ulong)bVar1 & 0x7f) << uVar3 | uVar12;
      pbVar8 = local_78;
    } while ((char)bVar1 < '\0');
    if ((pbVar7 <= pbVar20) && (pbVar20 < unaff_x28 + (long)pbVar7)) {
      if (lVar16 == 0) {
        return 8;
      }
      lVar16 = lVar16 + local_88;
      if (uVar12 == 0) {
        if ((param_2 & 1) != 0) {
          return 8;
        }
        goto LAB_00145c90;
      }
      local_88 = local_90 & 0xf;
      pbVar17 = pbVar17 + uVar12 + local_98 + -1;
      local_a8 = (byte *)(param_4 + 0x20);
      local_98 = CONCAT44(local_98._4_4_,0x1c1d >> local_88) & 0xffffffff00000001;
      pbVar11 = local_a0;
      pbVar20 = (byte *)0x0;
      local_b8 = lVar16;
      goto LAB_00145e98;
    }
  } while (pbVar7 <= pbVar20);
  __cxa_begin_catch(param_4);
  pbVar8 = local_a0;
joined_r0x00146148:
  if (pbVar8 != (byte *)0x434c4e47432b2b00) {
                    /* WARNING: Subroutine does not return */
    std::terminate();
  }
  FUN_0012ab60(*(undefined8 *)(param_4 + -0x38));
LAB_00146154:
  __cxa_begin_catch(param_4);
  lVar16 = FUN_0012ab60(*(undefined8 *)(param_4 + -0x38));
  pcStack_118 = __cxa_call_unexpected;
  uStack_f8 = 0x434c4e47432b2b00;
  lStack_120 = (long)register0x00000008 + -0x60;
  pbStack_110 = unaff_x28;
  pbStack_108 = pbVar7;
  uStack_100 = uVar19;
  pbStack_f0 = pbVar17;
  pbStack_e8 = pbVar20;
  pbStack_e0 = pbVar11;
  uStack_d8 = (ulong)param_2;
  lStack_d0 = param_5;
  lStack_c8 = param_4;
  if (lVar16 == 0) {
    __cxa_begin_catch();
                    /* WARNING: Subroutine does not return */
    std::terminate();
  }
  __cxa_begin_catch();
  uVar19 = FUN_001450d4(lVar16);
  if ((uVar19 & 1) == 0) {
    uVar9 = std::get_terminate();
    uVar15 = std::get_unexpected();
    uVar14 = 0;
    lVar18 = 0;
  }
  else {
    uVar15 = *(undefined8 *)(lVar16 + -0x40);
    uVar9 = *(undefined8 *)(lVar16 + -0x38);
    lVar18 = lVar16 + -0x60;
    pbVar17 = *(byte **)(lVar16 + -0x18);
    uVar14 = *(undefined8 *)(lVar16 + -0x10);
    pbVar11 = (byte *)(long)*(int *)(lVar16 + -0x24);
  }
  FUN_0012ab14(uVar15);
  __cxa_begin_catch();
  if ((uVar19 & 1) != 0) {
    pbStack_128 = pbVar17 + 1;
    FUN_00146380(&pbStack_128,*pbVar17,uVar14);
    bVar1 = *pbStack_128;
    if (bVar1 != 0xff) goto LAB_0014620c;
    do {
      FUN_0012ab60(uVar9);
      pbStack_128 = extraout_x9;
LAB_0014620c:
      uVar19 = 0;
      uVar13 = 0;
      pbVar7 = pbStack_128 + 1;
      do {
        pbVar20 = pbVar7 + 1;
        bVar5 = *pbVar7;
        uVar12 = uVar19 & 0x3f;
        uVar19 = uVar19 + 7;
        uVar13 = ((ulong)bVar5 & 0x7f) << uVar12 | uVar13;
        pbVar7 = pbVar20;
      } while ((char)bVar5 < '\0');
      pbStack_128 = pbVar20;
      plVar10 = (long *)__cxa_get_globals_fast();
      lVar21 = *plVar10;
    } while (lVar21 == 0);
    bVar5 = FUN_001450d4(lVar21 + 0x60);
    if ((bVar5 & lVar21 != lVar18) == 1) {
      uVar15 = *(undefined8 *)(lVar21 + 0x10);
      lVar18 = FUN_001450c8(lVar21 + 0x60);
      if (lVar18 == 0x434c4e47432b2b01) {
        lVar18 = *(long *)(lVar21 + 8);
      }
      else {
        lVar18 = lVar21 + 0x80;
      }
      uVar19 = FUN_00146528(pbVar11,pbVar20 + uVar13,bVar1,uVar15,lVar18,lVar16,uVar14);
      if ((uVar19 & 1) == 0) {
        lVar16 = plVar10[1];
        *(int *)(lVar21 + 0x38) = -*(int *)(lVar21 + 0x38);
        *(int *)(plVar10 + 1) = (int)lVar16 + 1;
        __cxa_end_catch();
        __cxa_end_catch();
        __cxa_begin_catch(lVar21 + 0x60);
        uVar15 = __cxa_rethrow();
        std::bad_array_new_length::~bad_array_new_length((bad_array_new_length *)&puStack_130);
        __cxa_end_catch();
                    /* WARNING: Subroutine does not return */
        FUN_00146fcc(uVar15);
      }
    }
    pbVar17 = PTR_vtable_00153b78;
    puStack_130 = PTR_vtable_00153b78 + 0x10;
    uVar19 = FUN_00146528(pbVar11,pbVar20 + uVar13,bVar1,PTR_typeinfo_00153b80,&puStack_130,lVar16,
                          uVar14);
    if ((uVar19 & 1) == 0) goto LAB_001462fc;
    std::bad_array_new_length::~bad_array_new_length((bad_array_new_length *)&puStack_130);
  }
  __cxa_end_catch();
  FUN_0012ab60(uVar9);
LAB_001462fc:
  __cxa_end_catch();
  plVar10 = (long *)__cxa_allocate_exception(8);
  *plVar10 = (long)(pbVar17 + 0x10);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(plVar10,PTR_typeinfo_00153b80,PTR__bad_array_new_length_00153b58);
LAB_00145e98:
  uVar13 = 0;
  uVar19 = 0;
  pbVar8 = pbVar17;
  do {
    unaff_x28 = pbVar8 + 1;
    bVar1 = *pbVar8;
    uVar12 = uVar13 & 0x3f;
    uVar13 = uVar13 + 7;
    uVar19 = ((ulong)bVar1 & 0x7f) << uVar12 | uVar19;
    pbVar8 = unaff_x28;
  } while ((char)bVar1 < '\0');
  uVar12 = -1L << (uVar13 & 0x3f);
  if (0x3f < uVar13 || bVar1 < 0x40) {
    uVar12 = 0;
  }
  uVar19 = uVar19 | uVar12;
  if ((long)uVar19 < 1) {
    pbVar8 = (byte *)(ulong)((uint)(uVar19 == 0) | (uint)pbVar20);
    if (((param_2 >> 3 & 1) == 0) && (uVar19 != 0)) {
      lVar18 = FUN_001450c8(param_4);
      if (pbVar11 != (byte *)0x434c4e47432b2b00) goto joined_r0x00146114;
      pbVar7 = local_a8;
      if (lVar18 == 0x434c4e47432b2b01) {
        pbVar7 = *(byte **)(param_4 + -0x58);
      }
      if ((pbVar7 == (byte *)0x0) || (*(long *)(param_4 + -0x50) == 0)) goto LAB_00146154;
      uVar13 = FUN_00146528(uVar19,local_80,local_90,*(long *)(param_4 + -0x50),pbVar7,param_4,0);
      pbVar8 = pbVar20;
      lVar16 = local_b8;
      pbVar4 = pbVar7;
      if ((uVar13 & 1) != 0) goto joined_r0x0014611c;
    }
  }
  else {
    if (((local_80 == (byte *)0x0) || (0xc < (uint)local_88)) || ((local_98 & 1) == 0)) {
      __cxa_begin_catch(param_4);
      pbVar8 = pbVar11;
      goto joined_r0x00146148;
    }
    local_68 = local_80 + *(long *)(&DAT_001169f0 + local_88 * 8) * uVar19;
    pbVar8 = (byte *)FUN_00146380(&local_68,local_90,0);
    if (pbVar8 == (byte *)0x0) {
      lVar18 = FUN_001450c8(param_4);
joined_r0x00146114:
      lVar16 = local_b8;
      pbVar4 = local_a8;
      if (lVar18 == 0x434c4e47432b2b01) {
        pbVar4 = *(byte **)(param_4 + -0x58);
      }
      goto joined_r0x0014611c;
    }
    if (pbVar11 == (byte *)0x434c4e47432b2b00) {
      lVar16 = FUN_001450c8(param_4);
      local_68 = local_a8;
      if (lVar16 == 0x434c4e47432b2b01) {
        local_68 = *(byte **)(param_4 + -0x58);
      }
      pbVar11 = pbVar8;
      if ((local_68 == (byte *)0x0) || (*(long *)(param_4 + -0x50) == 0)) goto LAB_00146154;
      uVar13 = (**(code **)(*(long *)pbVar8 + 0x20))(pbVar8,*(long *)(param_4 + -0x50),&local_68);
      pbVar11 = local_a0;
      lVar16 = local_b8;
      pbVar4 = local_68;
      if ((uVar13 & 1) != 0) goto joined_r0x0014611c;
    }
    pbVar8 = pbVar20;
  }
  uVar19 = 0;
  uVar13 = 0;
  pbVar20 = unaff_x28;
  do {
    bVar1 = *pbVar20;
    uVar12 = uVar19 & 0x3f;
    uVar19 = uVar19 + 7;
    uVar13 = ((ulong)bVar1 & 0x7f) << uVar12 | uVar13;
    pbVar20 = pbVar20 + 1;
  } while ((char)bVar1 < '\0');
  uVar12 = -1L << (uVar19 & 0x3f);
  if (0x3f < uVar19 || bVar1 < 0x40) {
    uVar12 = 0;
  }
  if ((uVar13 | uVar12) == 0) goto LAB_00146064;
  pbVar17 = unaff_x28 + (uVar13 | uVar12);
  pbVar20 = pbVar8;
  goto LAB_00145e98;
LAB_00146064:
  if (((uint)pbVar8 & (param_2 & 2) >> 1) == 0) {
    return 8;
  }
  pbVar17 = (byte *)0x0;
  uVar19 = 0;
  pbVar11 = local_a0;
  lVar16 = local_b8;
  pbVar4 = (byte *)0x0;
joined_r0x0014611c:
  if ((param_2 & 1) != 0) {
    if (pbVar11 == (byte *)0x434c4e47432b2b00) {
      *(int *)(param_4 + -0x24) = (int)uVar19;
      *(byte **)(param_4 + -0x20) = pbVar17;
      *(char **)(param_4 + -0x18) = local_b0;
      *(long *)(param_4 + -0x10) = lVar16;
      *(byte **)(param_4 + -8) = pbVar4;
      return 6;
    }
    return 6;
  }
  local_b8 = lVar16;
LAB_00145c94:
  thunk_FUN_00147334(param_5,0,param_4);
  thunk_FUN_00147334(param_5,1,uVar19);
  FUN_00147200(param_5,lVar16);
  if (-1 < (long)uVar19) {
    return 7;
  }
LAB_00145c6c:
  *(undefined8 *)(param_4 + -0x10) = 0;
  return 7;
}



/* 00146164 __cxa_call_unexpected */

void __cxa_call_unexpected(long param_1)

{
  byte bVar1;
  ulong uVar2;
  byte bVar3;
  ulong uVar4;
  undefined8 uVar5;
  long *plVar6;
  byte *extraout_x9;
  undefined8 uVar7;
  long unaff_x22;
  undefined1 *unaff_x24;
  long lVar8;
  undefined8 uVar9;
  ulong uVar10;
  byte *pbVar12;
  byte *pbVar11;
  long lVar13;
  undefined *local_70;
  byte *local_68;
  
  if (param_1 == 0) {
    __cxa_begin_catch();
                    /* WARNING: Subroutine does not return */
    std::terminate();
  }
  __cxa_begin_catch();
  uVar4 = FUN_001450d4(param_1);
  if ((uVar4 & 1) == 0) {
    uVar5 = std::get_terminate();
    uVar9 = std::get_unexpected();
    uVar7 = 0;
    lVar8 = 0;
  }
  else {
    uVar9 = *(undefined8 *)(param_1 + -0x40);
    uVar5 = *(undefined8 *)(param_1 + -0x38);
    lVar8 = param_1 + -0x60;
    unaff_x24 = *(undefined1 **)(param_1 + -0x18);
    uVar7 = *(undefined8 *)(param_1 + -0x10);
    unaff_x22 = (long)*(int *)(param_1 + -0x24);
  }
                    /* try { // try from 001461d4 to 001461d7 has its CatchHandler @ 001461d8 */
  FUN_0012ab14(uVar9);
                    /* catch(type#1 @ 00000000) { ... } // from try @ 001461d4 with catch @ 001461d8
                        */
  __cxa_begin_catch();
  if ((uVar4 & 1) != 0) {
    local_68 = unaff_x24 + 1;
    FUN_00146380(&local_68,*unaff_x24,uVar7);
    bVar1 = *local_68;
    if (bVar1 != 0xff) goto LAB_0014620c;
    do {
      FUN_0012ab60(uVar5);
      local_68 = extraout_x9;
LAB_0014620c:
      uVar4 = 0;
      uVar10 = 0;
      pbVar12 = local_68 + 1;
      do {
        pbVar11 = pbVar12 + 1;
        bVar3 = *pbVar12;
        uVar2 = uVar4 & 0x3f;
        uVar4 = uVar4 + 7;
        uVar10 = ((ulong)bVar3 & 0x7f) << uVar2 | uVar10;
        pbVar12 = pbVar11;
      } while ((char)bVar3 < '\0');
      local_68 = pbVar11;
                    /* try { // try from 00146234 to 00146237 has its CatchHandler @ 0014636c */
      plVar6 = (long *)__cxa_get_globals_fast();
      lVar13 = *plVar6;
    } while (lVar13 == 0);
                    /* try { // try from 00146244 to 0014624b has its CatchHandler @ 00146368 */
    bVar3 = FUN_001450d4(lVar13 + 0x60);
    if ((bVar3 & lVar13 != lVar8) == 1) {
      uVar9 = *(undefined8 *)(lVar13 + 0x10);
                    /* try { // try from 00146264 to 001462ab has its CatchHandler @ 00146364 */
      lVar8 = FUN_001450c8(lVar13 + 0x60);
      if (lVar8 == 0x434c4e47432b2b01) {
        lVar8 = *(long *)(lVar13 + 8);
      }
      else {
        lVar8 = lVar13 + 0x80;
      }
      uVar4 = FUN_00146528(unaff_x22,pbVar11 + uVar10,bVar1,uVar9,lVar8,param_1,uVar7);
      if ((uVar4 & 1) == 0) {
        lVar8 = plVar6[1];
        *(int *)(lVar13 + 0x38) = -*(int *)(lVar13 + 0x38);
        *(int *)(plVar6 + 1) = (int)lVar8 + 1;
                    /* try { // try from 00146340 to 00146353 has its CatchHandler @ 00146364 */
        __cxa_end_catch();
        __cxa_end_catch();
        __cxa_begin_catch(lVar13 + 0x60);
        uVar9 = __cxa_rethrow();
                    /* catch(type#1 @ 00000000) { ... } // from try @ 001462c0 with catch @ 00146354
                       catch(type#1 @ 00000000) { ... } // from try @ 001462fc with catch @ 00146354
                       catch(type#1 @ 00000000) { ... } // from try @ 00146310 with catch @ 00146354
                        */
        std::bad_array_new_length::~bad_array_new_length((bad_array_new_length *)&local_70);
                    /* try { // try from 00146370 to 00146373 has its CatchHandler @ 0014637c */
        __cxa_end_catch();
                    /* WARNING: Subroutine does not return */
        FUN_00146fcc(uVar9);
      }
    }
    unaff_x24 = PTR_vtable_00153b78;
    local_70 = PTR_vtable_00153b78 + 0x10;
                    /* try { // try from 001462c0 to 001462e3 has its CatchHandler @ 00146354 */
    uVar4 = FUN_00146528(unaff_x22,pbVar11 + uVar10,bVar1,PTR_typeinfo_00153b80,&local_70,param_1,
                         uVar7);
    if ((uVar4 & 1) == 0) goto LAB_001462fc;
    std::bad_array_new_length::~bad_array_new_length((bad_array_new_length *)&local_70);
  }
  __cxa_end_catch();
  FUN_0012ab60(uVar5);
LAB_001462fc:
                    /* try { // try from 001462fc to 001462ff has its CatchHandler @ 00146354 */
  __cxa_end_catch();
  plVar6 = (long *)__cxa_allocate_exception(8);
  *plVar6 = (long)(unaff_x24 + 0x10);
                    /* try { // try from 00146310 to 00146323 has its CatchHandler @ 00146354 */
                    /* WARNING: Subroutine does not return */
  __cxa_throw(plVar6,PTR_typeinfo_00153b80,PTR__bad_array_new_length_00153b58);
}



/* 00146380 FUN_00146380 */

/* WARNING: Type propagation algorithm not settling */

ulong * FUN_00146380(undefined8 *param_1,uint param_2,long param_3)

{
  uint uVar1;
  byte bVar2;
  ulong uVar3;
  ulong *puVar4;
  uint *puVar5;
  uint *puVar6;
  uint *puVar7;
  ulong uVar8;
  ulong uVar9;
  
  if ((param_2 & 0xff) == 0xff) {
    return (ulong *)0x0;
  }
  uVar1 = param_2 & 0xf;
  puVar5 = (uint *)*param_1;
  if (uVar1 < 4) {
    if (uVar1 < 2) {
      if (uVar1 == 0) goto LAB_00146490;
      if (uVar1 != 1) goto LAB_00146524;
      uVar8 = 0;
      puVar4 = (ulong *)0x0;
      puVar6 = puVar5;
      do {
        puVar7 = (uint *)((long)puVar6 + 1);
        uVar1 = *puVar6;
        uVar3 = uVar8 & 0x3f;
        uVar8 = uVar8 + 7;
        puVar4 = (ulong *)(((ulong)(byte)uVar1 & 0x7f) << uVar3 | (ulong)puVar4);
        puVar6 = puVar7;
      } while ((char)(byte)uVar1 < '\0');
    }
    else if (uVar1 == 2) {
      puVar7 = (uint *)((long)puVar5 + 2);
      puVar4 = (ulong *)(ulong)(ushort)*puVar5;
    }
    else {
      if (uVar1 != 3) {
LAB_00146524:
                    /* WARNING: Subroutine does not return */
        abort();
      }
      puVar7 = puVar5 + 1;
      puVar4 = (ulong *)(ulong)*puVar5;
    }
  }
  else if (uVar1 < 10) {
    if (uVar1 == 4) {
LAB_00146490:
      puVar7 = puVar5 + 2;
      puVar4 = *(ulong **)puVar5;
    }
    else {
      if (uVar1 != 9) goto LAB_00146524;
      uVar8 = 0;
      uVar3 = 0;
      puVar6 = puVar5;
      do {
        puVar7 = (uint *)((long)puVar6 + 1);
        bVar2 = (byte)*puVar6;
        uVar9 = uVar8 & 0x3f;
        uVar8 = uVar8 + 7;
        uVar3 = ((ulong)bVar2 & 0x7f) << uVar9 | uVar3;
        puVar6 = puVar7;
      } while ((char)bVar2 < '\0');
      uVar9 = -1L << (uVar8 & 0x3f);
      if (0x3f < uVar8 || bVar2 < 0x40) {
        uVar9 = 0;
      }
      puVar4 = (ulong *)(uVar3 | uVar9);
    }
  }
  else if (uVar1 == 10) {
    puVar7 = (uint *)((long)puVar5 + 2);
    puVar4 = (ulong *)(long)(short)*puVar5;
  }
  else {
    if (uVar1 != 0xb) {
      if (uVar1 != 0xc) goto LAB_00146524;
      goto LAB_00146490;
    }
    puVar7 = puVar5 + 1;
    puVar4 = (ulong *)(long)(int)*puVar5;
  }
  uVar1 = (param_2 & 0xff) >> 4 & 7;
  if (uVar1 != 0) {
    if (uVar1 == 3) {
      if (puVar4 == (ulong *)0x0) goto LAB_001464f8;
      puVar4 = (ulong *)((long)puVar4 + param_3);
    }
    else {
      if (uVar1 != 1) {
                    /* WARNING: Subroutine does not return */
        abort();
      }
      if (puVar4 == (ulong *)0x0) goto LAB_001464f8;
      puVar4 = (ulong *)((long)puVar4 + (long)puVar5);
    }
  }
  if ((puVar4 != (ulong *)0x0) && ((param_2 >> 7 & 1) != 0)) {
    puVar4 = (ulong *)*puVar4;
  }
LAB_001464f8:
  *param_1 = puVar7;
  return puVar4;
}



/* 00146528 FUN_00146528 */

bool FUN_00146528(ulong param_1,long param_2,ulong param_3,undefined8 param_4,long param_5,
                 long param_6,undefined8 param_7)

{
  byte bVar1;
  long *plVar2;
  ulong uVar3;
  ulong uVar4;
  ulong uVar5;
  ulong uVar6;
  ulong uVar7;
  byte *pbVar9;
  byte *pbVar8;
  long local_68;
  
  if (param_2 == 0) {
LAB_0014663c:
    __cxa_begin_catch(param_6);
                    /* WARNING: Subroutine does not return */
    std::terminate();
  }
  uVar7 = param_3 & 0xf;
  uVar4 = 0;
  uVar5 = 0;
  pbVar9 = (byte *)(param_2 + ~param_1);
  do {
    do {
      pbVar8 = pbVar9 + 1;
      bVar1 = *pbVar9;
      uVar6 = uVar4 & 0x3f;
      uVar4 = uVar4 + 7;
      uVar6 = ((ulong)bVar1 & 0x7f) << uVar6 | uVar5;
      uVar5 = uVar6;
      pbVar9 = pbVar8;
    } while ((char)bVar1 < '\0');
    if (uVar6 == 0) break;
    if ((0xc < (uint)uVar7) || ((0x1c1dU >> uVar7 & 1) == 0)) {
      __cxa_begin_catch(param_6);
      FUN_0012ab60(*(undefined8 *)(param_6 + -0x38));
      goto LAB_0014663c;
    }
    local_68 = param_2 + *(long *)(&DAT_001169f0 + uVar7 * 8) * uVar6;
    plVar2 = (long *)FUN_00146380(&local_68,param_3 & 0xffffffff,param_7);
    local_68 = param_5;
    uVar3 = (**(code **)(*plVar2 + 0x20))(plVar2,param_4,&local_68);
    uVar4 = 0;
    uVar5 = 0;
  } while ((uVar3 & 1) == 0);
  return uVar6 == 0;
}



/* 00146648 __emutls_get_address */

void * __emutls_get_address(size_t *param_1)

{
  pthread_key_t __key;
  undefined8 *__ptr;
  void *pvVar1;
  void *__s;
  size_t __n;
  ulong uVar2;
  size_t sVar3;
  long lVar4;
  
  sVar3 = param_1[2];
  if (sVar3 == 0) {
    pthread_once((pthread_once_t *)&DAT_00158808,FUN_00146870);
    pthread_mutex_lock((pthread_mutex_t *)&DAT_00158818);
    sVar3 = param_1[2];
    if (sVar3 == 0) {
      sVar3 = DAT_00158810 + 1;
      DAT_00158810 = sVar3;
      param_1[2] = sVar3;
    }
    pthread_mutex_unlock((pthread_mutex_t *)&DAT_00158818);
    __ptr = pthread_getspecific(DAT_00158804);
    if (__ptr == (undefined8 *)0x0) goto LAB_00146728;
LAB_0014667c:
    uVar2 = __ptr[1];
    if (sVar3 <= uVar2) goto LAB_00146770;
    lVar4 = (sVar3 + 0x11 & 0xfffffffffffffff0) - 2;
    __ptr = realloc(__ptr,lVar4 * 8 + 0x10);
    if (__ptr == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    memset(__ptr + uVar2 + 2,0,(lVar4 - uVar2) * 8);
  }
  else {
    __ptr = pthread_getspecific(DAT_00158804);
    if (__ptr != (undefined8 *)0x0) goto LAB_0014667c;
LAB_00146728:
    lVar4 = (sVar3 + 0x11 & 0xfffffffffffffff0) - 2;
    __ptr = malloc(lVar4 * 8 + 0x10);
    if (__ptr == (undefined8 *)0x0) {
                    /* WARNING: Subroutine does not return */
      abort();
    }
    memset(__ptr + 2,0,lVar4 * 8);
    *__ptr = 1;
  }
  __key = DAT_00158804;
  __ptr[1] = lVar4;
  pthread_setspecific(__key,__ptr);
LAB_00146770:
  if ((void *)__ptr[sVar3 + 1] != (void *)0x0) {
    return (void *)__ptr[sVar3 + 1];
  }
  uVar2 = param_1[1];
  if (uVar2 < 9) {
    uVar2 = 8;
  }
  if ((uVar2 & uVar2 - 1) != 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
  __n = *param_1;
  pvVar1 = malloc(uVar2 + 7 + __n);
  if (pvVar1 == (void *)0x0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
  __s = (void *)((long)pvVar1 + uVar2 + 7 & -uVar2);
  *(void **)((long)__s + -8) = pvVar1;
  if ((void *)param_1[3] == (void *)0x0) {
    memset(__s,0,__n);
  }
  else {
    memcpy(__s,(void *)param_1[3],__n);
  }
  __ptr[sVar3 + 1] = __s;
  return __s;
}



/* 00146834 FUN_00146834 */

ulong FUN_00146834(ulong param_1)

{
  uint uVar1;
  
  if (DAT_00158800 == '\x01') {
    uVar1 = pthread_key_delete(DAT_00158804);
    param_1 = (ulong)uVar1;
    DAT_00158800 = '\0';
  }
  return param_1;
}



/* 00146870 FUN_00146870 */

void FUN_00146870(void)

{
  int iVar1;
  
  iVar1 = pthread_key_create(&DAT_00158804,FUN_001468ac);
  if (iVar1 != 0) {
                    /* WARNING: Subroutine does not return */
    abort();
  }
  DAT_00158800 = 1;
  return;
}



/* 001468ac FUN_001468ac */

ulong FUN_001468ac(long *param_1)

{
  uint uVar1;
  ulong extraout_x0;
  ulong uVar2;
  ulong uVar3;
  
  if (*param_1 != 0) {
    *param_1 = *param_1 + -1;
    uVar1 = pthread_setspecific(DAT_00158804,param_1);
    return (ulong)uVar1;
  }
  uVar2 = param_1[1];
  if (uVar2 != 0) {
    uVar3 = 0;
    do {
      if (param_1[uVar3 + 2] != 0) {
        free(*(void **)(param_1[uVar3 + 2] + -8));
        uVar2 = param_1[1];
      }
      uVar3 = uVar3 + 1;
    } while (uVar3 < uVar2);
  }
  free(param_1);
  return extraout_x0;
}



/* 00146940 FUN_00146940 */

undefined8 FUN_00146940(undefined8 param_1,undefined8 *param_2)

{
  char cVar1;
  bool bVar2;
  undefined8 uVar3;
  
  if (DAT_00158840 != '\0') {
    LOAcquire();
    uVar3 = *param_2;
    *param_2 = param_1;
    LORelease();
    return uVar3;
  }
  do {
    uVar3 = *param_2;
    cVar1 = '\x01';
    bVar2 = (bool)ExclusiveMonitorPass(param_2,0x10);
    if (bVar2) {
      *param_2 = param_1;
      cVar1 = ExclusiveMonitorsStatus();
    }
  } while (cVar1 != '\0');
  return uVar3;
}



/* 0014696c _INIT_0 */

void _INIT_0(void)

{
  uint uVar1;
  int iVar2;
  char acStack_6c [92];
  
  uVar1 = getauxval(0x10);
  if ((uVar1 >> 8 & 1) == 0) {
    DAT_00158840 = 0;
    return;
  }
  iVar2 = __system_property_get("ro.arch",acStack_6c);
  if (iVar2 < 1) {
    DAT_00158840 = 1;
    return;
  }
  iVar2 = strncmp(acStack_6c,"exynos9810",10);
  DAT_00158840 = iVar2 != 0;
  return;
}



/* 00146a04 FUN_00146a04 */

/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

void FUN_00146a04(ulong param_1,long param_2)

{
  ulong uVar1;
  uint uVar2;
  ulong uVar3;
  ulong uVar4;
  ulong uVar5;
  undefined1 auVar6 [16];
  undefined1 auVar7 [16];
  undefined1 auVar8 [16];
  undefined1 auVar9 [16];
  undefined1 auVar10 [16];
  undefined1 auVar11 [16];
  undefined1 auVar12 [16];
  undefined1 auVar13 [16];
  undefined1 auVar14 [16];
  undefined1 auVar15 [16];
  undefined1 auVar16 [16];
  undefined1 auVar17 [16];
  undefined1 auVar18 [16];
  byte bVar19;
  byte bVar20;
  byte bVar21;
  byte bVar22;
  byte bVar23;
  byte bVar24;
  byte bVar25;
  byte bVar26;
  byte bVar27;
  byte bVar28;
  byte bVar29;
  byte bVar30;
  byte bVar31;
  byte bVar32;
  byte bVar33;
  byte bVar34;
  undefined1 auVar35 [16];
  
  uVar2 = (uint)param_1;
  if (((uint)(param_1 >> 0x3e) & 1) == 0) {
    uVar3 = 0;
  }
  else {
    uVar3 = *(ulong *)(param_2 + 0x10);
  }
  auVar14._8_8_ = param_1;
  auVar14._0_8_ = param_1;
  auVar6._8_8_ = _UNK_00116b08;
  auVar6._0_8_ = _DAT_00116b00;
  auVar8._8_8_ = _UNK_00116aa8;
  auVar8._0_8_ = _DAT_00116aa0;
  auVar18._8_8_ = _UNK_00116ae8;
  auVar18._0_8_ = _DAT_00116ae0;
  auVar35._8_8_ = _UNK_00116af8;
  auVar35._0_8_ = _DAT_00116af0;
  auVar6 = NEON_ushl(auVar14,auVar6,8);
  auVar8 = NEON_ushl(auVar14,auVar8,8);
  auVar11 = NEON_ushl(auVar14,auVar18,8);
  auVar9 = NEON_ushl(auVar14,auVar35,8);
  auVar17._8_8_ = _UNK_00116b28;
  auVar17._0_8_ = _DAT_00116b20;
  auVar15._8_8_ = uVar3;
  auVar15._0_8_ = uVar3;
  auVar13._8_8_ = _UNK_00116b38;
  auVar13._0_8_ = _DAT_00116b30;
  uVar5 = uVar3 >> 1;
  bVar19 = auVar11[0] & (byte)_DAT_00116b40 | auVar9[0] & (byte)_DAT_00116b60 |
           auVar8[0] & (byte)_DAT_00116b50 | auVar6[0] & (byte)_DAT_00116b10;
  bVar20 = auVar11[1] & (byte)((ulong)_DAT_00116b40 >> 8) |
           auVar9[1] & (byte)((ulong)_DAT_00116b60 >> 8) |
           auVar8[1] & (byte)((ulong)_DAT_00116b50 >> 8) |
           auVar6[1] & (byte)((ulong)_DAT_00116b10 >> 8);
  bVar21 = auVar11[2] & (byte)((ulong)_DAT_00116b40 >> 0x10) |
           auVar9[2] & (byte)((ulong)_DAT_00116b60 >> 0x10) |
           auVar8[2] & (byte)((ulong)_DAT_00116b50 >> 0x10) |
           auVar6[2] & (byte)((ulong)_DAT_00116b10 >> 0x10);
  bVar22 = auVar11[3] & (byte)((ulong)_DAT_00116b40 >> 0x18) |
           auVar9[3] & (byte)((ulong)_DAT_00116b60 >> 0x18) |
           auVar8[3] & (byte)((ulong)_DAT_00116b50 >> 0x18) |
           auVar6[3] & (byte)((ulong)_DAT_00116b10 >> 0x18);
  bVar23 = auVar11[4] & (byte)((ulong)_DAT_00116b40 >> 0x20) |
           auVar9[4] & (byte)((ulong)_DAT_00116b60 >> 0x20) |
           auVar8[4] & (byte)((ulong)_DAT_00116b50 >> 0x20) |
           auVar6[4] & (byte)((ulong)_DAT_00116b10 >> 0x20);
  bVar24 = auVar11[5] & (byte)((ulong)_DAT_00116b40 >> 0x28) |
           auVar9[5] & (byte)((ulong)_DAT_00116b60 >> 0x28) |
           auVar8[5] & (byte)((ulong)_DAT_00116b50 >> 0x28) |
           auVar6[5] & (byte)((ulong)_DAT_00116b10 >> 0x28);
  bVar25 = auVar11[6] & (byte)((ulong)_DAT_00116b40 >> 0x30) |
           auVar9[6] & (byte)((ulong)_DAT_00116b60 >> 0x30) |
           auVar8[6] & (byte)((ulong)_DAT_00116b50 >> 0x30) |
           auVar6[6] & (byte)((ulong)_DAT_00116b10 >> 0x30);
  bVar26 = auVar11[7] & (byte)((ulong)_DAT_00116b40 >> 0x38) |
           auVar9[7] & (byte)((ulong)_DAT_00116b60 >> 0x38) |
           auVar8[7] & (byte)((ulong)_DAT_00116b50 >> 0x38) |
           auVar6[7] & (byte)((ulong)_DAT_00116b10 >> 0x38);
  bVar27 = auVar11[8] & (byte)_UNK_00116b48 | auVar9[8] & (byte)_UNK_00116b68 |
           auVar8[8] & (byte)_UNK_00116b58 | auVar6[8] & (byte)_UNK_00116b18;
  bVar28 = auVar11[9] & (byte)((ulong)_UNK_00116b48 >> 8) |
           auVar9[9] & (byte)((ulong)_UNK_00116b68 >> 8) |
           auVar8[9] & (byte)((ulong)_UNK_00116b58 >> 8) |
           auVar6[9] & (byte)((ulong)_UNK_00116b18 >> 8);
  bVar29 = auVar11[10] & (byte)((ulong)_UNK_00116b48 >> 0x10) |
           auVar9[10] & (byte)((ulong)_UNK_00116b68 >> 0x10) |
           auVar8[10] & (byte)((ulong)_UNK_00116b58 >> 0x10) |
           auVar6[10] & (byte)((ulong)_UNK_00116b18 >> 0x10);
  bVar30 = auVar11[0xb] & (byte)((ulong)_UNK_00116b48 >> 0x18) |
           auVar9[0xb] & (byte)((ulong)_UNK_00116b68 >> 0x18) |
           auVar8[0xb] & (byte)((ulong)_UNK_00116b58 >> 0x18) |
           auVar6[0xb] & (byte)((ulong)_UNK_00116b18 >> 0x18);
  bVar31 = auVar11[0xc] & (byte)((ulong)_UNK_00116b48 >> 0x20) |
           auVar9[0xc] & (byte)((ulong)_UNK_00116b68 >> 0x20) |
           auVar8[0xc] & (byte)((ulong)_UNK_00116b58 >> 0x20) |
           auVar6[0xc] & (byte)((ulong)_UNK_00116b18 >> 0x20);
  bVar32 = auVar11[0xd] & (byte)((ulong)_UNK_00116b48 >> 0x28) |
           auVar9[0xd] & (byte)((ulong)_UNK_00116b68 >> 0x28) |
           auVar8[0xd] & (byte)((ulong)_UNK_00116b58 >> 0x28) |
           auVar6[0xd] & (byte)((ulong)_UNK_00116b18 >> 0x28);
  bVar33 = auVar11[0xe] & (byte)((ulong)_UNK_00116b48 >> 0x30) |
           auVar9[0xe] & (byte)((ulong)_UNK_00116b68 >> 0x30) |
           auVar8[0xe] & (byte)((ulong)_UNK_00116b58 >> 0x30) |
           auVar6[0xe] & (byte)((ulong)_UNK_00116b18 >> 0x30);
  bVar34 = auVar11[0xf] & (byte)((ulong)_UNK_00116b48 >> 0x38) |
           auVar9[0xf] & (byte)((ulong)_UNK_00116b68 >> 0x38) |
           auVar8[0xf] & (byte)((ulong)_UNK_00116b58 >> 0x38) |
           auVar6[0xf] & (byte)((ulong)_UNK_00116b18 >> 0x38);
  auVar35 = NEON_ushl(auVar15,auVar13,8);
  auVar14 = NEON_ushl(auVar15,auVar17,8);
  auVar10._8_8_ = _UNK_00116a68;
  auVar10._0_8_ = _DAT_00116a60;
  auVar12._8_8_ = _UNK_00116a98;
  auVar12._0_8_ = _DAT_00116a90;
  auVar9[1] = bVar20;
  auVar9[0] = bVar19;
  auVar9[2] = bVar21;
  auVar9[3] = bVar22;
  auVar9[4] = bVar23;
  auVar9[5] = bVar24;
  auVar9[6] = bVar25;
  auVar9[7] = bVar26;
  auVar9[8] = bVar27;
  auVar9[9] = bVar28;
  auVar9[10] = bVar29;
  auVar9[0xb] = bVar30;
  auVar9[0xc] = bVar31;
  auVar9[0xd] = bVar32;
  auVar9[0xe] = bVar33;
  auVar9[0xf] = bVar34;
  auVar11[1] = bVar20;
  auVar11[0] = bVar19;
  auVar11[2] = bVar21;
  auVar11[3] = bVar22;
  auVar11[4] = bVar23;
  auVar11[5] = bVar24;
  auVar11[6] = bVar25;
  auVar11[7] = bVar26;
  auVar11[8] = bVar27;
  auVar11[9] = bVar28;
  auVar11[10] = bVar29;
  auVar11[0xb] = bVar30;
  auVar11[0xc] = bVar31;
  auVar11[0xd] = bVar32;
  auVar11[0xe] = bVar33;
  auVar11[0xf] = bVar34;
  auVar18 = NEON_ext(auVar9,auVar11,8,1);
  auVar9 = NEON_ushl(auVar15,auVar10,8);
  auVar11 = NEON_ushl(auVar15,auVar12,8);
  auVar16._8_8_ = _UNK_00116ac8;
  auVar16._0_8_ = _DAT_00116ac0;
  auVar16 = NEON_ushl(auVar15,auVar16,8);
  uVar4 = CONCAT17(bVar26 | auVar18[7],
                   CONCAT16(bVar25 | auVar18[6],
                            CONCAT15(bVar24 | auVar18[5],
                                     CONCAT14(bVar23 | auVar18[4],
                                              CONCAT13(bVar22 | auVar18[3],
                                                       CONCAT12(bVar21 | auVar18[2],
                                                                CONCAT11(bVar20 | auVar18[1],
                                                                         bVar19 | auVar18[0])))))))
          | auVar8._0_8_ & 0x8000 |
          auVar6._0_8_ & 0x10000 | ((ulong)(uVar2 >> 7) & 1) << 10 |
          (param_1 & 0x1000000) >> 7 | (param_1 & 0x1000) >> 6 | uVar3 >> 5 & 4;
  if ((param_1 & 0x10000000) != 0) {
    uVar4 = uVar4 | 0x3000000000000;
  }
  auVar7[0] = auVar14[0] & (byte)_DAT_00116b80 | auVar11[0] & (byte)_DAT_00116b70 |
              auVar35[0] & (byte)_DAT_00116ad0 | auVar9[0] & (byte)_DAT_00116a80;
  auVar7[1] = auVar14[1] & (byte)((ulong)_DAT_00116b80 >> 8) |
              auVar11[1] & (byte)((ulong)_DAT_00116b70 >> 8) |
              auVar35[1] & (byte)((ulong)_DAT_00116ad0 >> 8) |
              auVar9[1] & (byte)((ulong)_DAT_00116a80 >> 8);
  auVar7[2] = auVar14[2] & (byte)((ulong)_DAT_00116b80 >> 0x10) |
              auVar11[2] & (byte)((ulong)_DAT_00116b70 >> 0x10) |
              auVar35[2] & (byte)((ulong)_DAT_00116ad0 >> 0x10) |
              auVar9[2] & (byte)((ulong)_DAT_00116a80 >> 0x10);
  auVar7[3] = auVar14[3] & (byte)((ulong)_DAT_00116b80 >> 0x18) |
              auVar11[3] & (byte)((ulong)_DAT_00116b70 >> 0x18) |
              auVar35[3] & (byte)((ulong)_DAT_00116ad0 >> 0x18) |
              auVar9[3] & (byte)((ulong)_DAT_00116a80 >> 0x18);
  auVar7[4] = auVar14[4] & (byte)((ulong)_DAT_00116b80 >> 0x20) |
              auVar11[4] & (byte)((ulong)_DAT_00116b70 >> 0x20) |
              auVar35[4] & (byte)((ulong)_DAT_00116ad0 >> 0x20) |
              auVar9[4] & (byte)((ulong)_DAT_00116a80 >> 0x20);
  auVar7[5] = auVar14[5] & (byte)((ulong)_DAT_00116b80 >> 0x28) |
              auVar11[5] & (byte)((ulong)_DAT_00116b70 >> 0x28) |
              auVar35[5] & (byte)((ulong)_DAT_00116ad0 >> 0x28) |
              auVar9[5] & (byte)((ulong)_DAT_00116a80 >> 0x28);
  auVar7[6] = auVar14[6] & (byte)((ulong)_DAT_00116b80 >> 0x30) |
              auVar11[6] & (byte)((ulong)_DAT_00116b70 >> 0x30) |
              auVar35[6] & (byte)((ulong)_DAT_00116ad0 >> 0x30) |
              auVar9[6] & (byte)((ulong)_DAT_00116a80 >> 0x30);
  auVar7[7] = auVar14[7] & (byte)((ulong)_DAT_00116b80 >> 0x38) |
              auVar11[7] & (byte)((ulong)_DAT_00116b70 >> 0x38) |
              auVar35[7] & (byte)((ulong)_DAT_00116ad0 >> 0x38) |
              auVar9[7] & (byte)((ulong)_DAT_00116a80 >> 0x38);
  auVar7[8] = auVar14[8] & (byte)_UNK_00116b88 | auVar11[8] & (byte)_UNK_00116b78 |
              auVar35[8] & (byte)_UNK_00116ad8 | auVar9[8] & (byte)_UNK_00116a88;
  auVar7[9] = auVar14[9] & (byte)((ulong)_UNK_00116b88 >> 8) |
              auVar11[9] & (byte)((ulong)_UNK_00116b78 >> 8) |
              auVar35[9] & (byte)((ulong)_UNK_00116ad8 >> 8) |
              auVar9[9] & (byte)((ulong)_UNK_00116a88 >> 8);
  auVar7[10] = auVar14[10] & (byte)((ulong)_UNK_00116b88 >> 0x10) |
               auVar11[10] & (byte)((ulong)_UNK_00116b78 >> 0x10) |
               auVar35[10] & (byte)((ulong)_UNK_00116ad8 >> 0x10) |
               auVar9[10] & (byte)((ulong)_UNK_00116a88 >> 0x10);
  auVar7[0xb] = auVar14[0xb] & (byte)((ulong)_UNK_00116b88 >> 0x18) |
                auVar11[0xb] & (byte)((ulong)_UNK_00116b78 >> 0x18) |
                auVar35[0xb] & (byte)((ulong)_UNK_00116ad8 >> 0x18) |
                auVar9[0xb] & (byte)((ulong)_UNK_00116a88 >> 0x18);
  auVar7[0xc] = auVar14[0xc] & (byte)((ulong)_UNK_00116b88 >> 0x20) |
                auVar11[0xc] & (byte)((ulong)_UNK_00116b78 >> 0x20) |
                auVar35[0xc] & (byte)((ulong)_UNK_00116ad8 >> 0x20) |
                auVar9[0xc] & (byte)((ulong)_UNK_00116a88 >> 0x20);
  auVar7[0xd] = auVar14[0xd] & (byte)((ulong)_UNK_00116b88 >> 0x28) |
                auVar11[0xd] & (byte)((ulong)_UNK_00116b78 >> 0x28) |
                auVar35[0xd] & (byte)((ulong)_UNK_00116ad8 >> 0x28) |
                auVar9[0xd] & (byte)((ulong)_UNK_00116a88 >> 0x28);
  auVar7[0xe] = auVar14[0xe] & (byte)((ulong)_UNK_00116b88 >> 0x30) |
                auVar11[0xe] & (byte)((ulong)_UNK_00116b78 >> 0x30) |
                auVar35[0xe] & (byte)((ulong)_UNK_00116ad8 >> 0x30) |
                auVar9[0xe] & (byte)((ulong)_UNK_00116a88 >> 0x30);
  auVar7[0xf] = auVar14[0xf] & (byte)((ulong)_UNK_00116b88 >> 0x38) |
                auVar11[0xf] & (byte)((ulong)_UNK_00116b78 >> 0x38) |
                auVar35[0xf] & (byte)((ulong)_UNK_00116ad8 >> 0x38) |
                auVar9[0xf] & (byte)((ulong)_UNK_00116a88 >> 0x38);
  if ((uVar3 & 0x40000) != 0) {
    uVar4 = uVar4 | 0x180000000000;
  }
  auVar8 = NEON_ext(auVar7,auVar7,8,1);
  uVar4 = CONCAT17(auVar7[7] | auVar8[7],
                   CONCAT16(auVar7[6] | auVar8[6],
                            CONCAT15(auVar7[5] | auVar8[5],
                                     CONCAT14(auVar7[4] | auVar8[4],
                                              CONCAT13(auVar7[3] | auVar8[3],
                                                       CONCAT12(auVar7[2] | auVar8[2],
                                                                CONCAT11(auVar7[1] | auVar8[1],
                                                                         auVar7[0] | auVar8[0]))))))
                  ) | (param_1 & 0x100) >> 1 |
          auVar11._8_8_ & 0x200000000000 | (uVar3 >> 2 & 0x1f) << 0x25 |
          auVar9._0_8_ & 0x80000 | uVar3 >> 0x10 & 1 |
          uVar3 >> 4 & 0x10000000 | (uVar3 >> 0xd & 1) << 0x1a |
          CONCAT17(auVar16[7] & (byte)((ulong)_DAT_00116a70 >> 0x38) |
                   (byte)(uVar3 >> 0x39) & (byte)((ulong)_DAT_00116ab0 >> 0x38) |
                   auVar16[0xf] & (byte)((ulong)_UNK_00116a78 >> 0x38) |
                   auVar14[0xf] & (byte)((ulong)_UNK_00116ab8 >> 0x38),
                   CONCAT16(auVar16[6] & (byte)((ulong)_DAT_00116a70 >> 0x30) |
                            (byte)(uVar5 >> 0x30) & (byte)((ulong)_DAT_00116ab0 >> 0x30) |
                            auVar16[0xe] & (byte)((ulong)_UNK_00116a78 >> 0x30) |
                            auVar14[0xe] & (byte)((ulong)_UNK_00116ab8 >> 0x30),
                            CONCAT15(auVar16[5] & (byte)((ulong)_DAT_00116a70 >> 0x28) |
                                     (byte)(uVar5 >> 0x28) & (byte)((ulong)_DAT_00116ab0 >> 0x28) |
                                     auVar16[0xd] & (byte)((ulong)_UNK_00116a78 >> 0x28) |
                                     auVar14[0xd] & (byte)((ulong)_UNK_00116ab8 >> 0x28),
                                     CONCAT14(auVar16[4] & (byte)((ulong)_DAT_00116a70 >> 0x20) |
                                              (byte)(uVar5 >> 0x20) &
                                              (byte)((ulong)_DAT_00116ab0 >> 0x20) |
                                              auVar16[0xc] & (byte)((ulong)_UNK_00116a78 >> 0x20) |
                                              auVar14[0xc] & (byte)((ulong)_UNK_00116ab8 >> 0x20),
                                              CONCAT13(auVar16[3] &
                                                       (byte)((ulong)_DAT_00116a70 >> 0x18) |
                                                       (byte)(uVar5 >> 0x18) &
                                                       (byte)((ulong)_DAT_00116ab0 >> 0x18) |
                                                       auVar16[0xb] &
                                                       (byte)((ulong)_UNK_00116a78 >> 0x18) |
                                                       auVar14[0xb] &
                                                       (byte)((ulong)_UNK_00116ab8 >> 0x18),
                                                       CONCAT12(auVar16[2] &
                                                                (byte)((ulong)_DAT_00116a70 >> 0x10)
                                                                | (byte)(uVar5 >> 0x10) &
                                                                  (byte)((ulong)_DAT_00116ab0 >>
                                                                        0x10) |
                                                                auVar16[10] &
                                                                (byte)((ulong)_UNK_00116a78 >> 0x10)
                                                                | auVar14[10] &
                                                                  (byte)((ulong)_UNK_00116ab8 >>
                                                                        0x10),
                                                                CONCAT11(auVar16[1] &
                                                                         (byte)((ulong)_DAT_00116a70
                                                                               >> 8) |
                                                                         (byte)(uVar5 >> 8) &
                                                                         (byte)((ulong)_DAT_00116ab0
                                                                               >> 8) |
                                                                         auVar16[9] &
                                                                         (byte)((ulong)_UNK_00116a78
                                                                               >> 8) |
                                                                         auVar14[9] &
                                                                         (byte)((ulong)_UNK_00116ab8
                                                                               >> 8),
                                                                         auVar16[0] &
                                                                         (byte)_DAT_00116a70 |
                                                                         (byte)uVar5 &
                                                                         (byte)_DAT_00116ab0 |
                                                                         auVar16[8] &
                                                                         (byte)_UNK_00116a78 |
                                                                         auVar14[8] &
                                                                         (byte)_UNK_00116ab8)))))))
          | uVar4;
  if ((uVar2 >> 0xb & 1) != 0) {
    uVar5 = id_aa64isar1_el1;
    if ((uVar5 & 0xf0000000000) != 0) {
      uVar4 = uVar4 | 0x800000000000;
    }
    if (uVar5 >> 0x3c != 0) {
      uVar4 = uVar4 | 0x8000000000000;
    }
    uVar1 = uVar4 | 0x10000000000000;
    if (uVar5 >> 0x3d == 0) {
      uVar1 = uVar4;
    }
    uVar4 = uVar1 | 0x20000000000000;
    if (uVar5 >> 0x3c < 3) {
      uVar4 = uVar1;
    }
  }
  if ((param_1 & 1) != 0) {
    uVar4 = uVar4 | 0x300;
  }
  DAT_00158848 = auVar6._0_8_ & 0x400000 | ((ulong)(uVar2 >> 0x10) & 1) << 0x12 |
                 (param_1 & 0x4000000) >> 3 | ((ulong)(uVar2 >> 0x16) & 1) << 0x1e |
                 (param_1 & 0x20000) >> 4 | (uVar3 >> 0x2e & 1) << 0x3a |
                 (uVar3 & 0x4000) << 0xd | auVar9._0_8_ & 0x80000000 | (uVar3 & 2) << 0x23 | uVar4 |
                 0x8000000000000000;
  return;
}



/* 00146cb0 _INIT_1 */

void _INIT_1(void)

{
  int iVar1;
  ulong uVar2;
  char local_70 [8];
  ulong uStack_68;
  undefined8 local_60;
  
  if (DAT_00158848 != 0) {
    return;
  }
  iVar1 = __system_property_get("ro.arch",local_70);
  if ((iVar1 < 1) || (iVar1 = strncmp(local_70,"exynos9810",10), iVar1 != 0)) {
    uVar2 = getauxval(0x10);
    local_60 = getauxval(0x1a);
    local_70[0] = '\x18';
    local_70[1] = '\0';
    local_70[2] = '\0';
    local_70[3] = '\0';
    local_70[4] = '\0';
    local_70[5] = '\0';
    local_70[6] = '\0';
    local_70[7] = '\0';
    uStack_68 = uVar2;
    FUN_00146a04(uVar2 | 0x4000000000000000,local_70);
  }
  return;
}



/* 00146d40 FUN_00146d40 */

int FUN_00146d40(int param_1,int *param_2)

{
  char cVar1;
  bool bVar2;
  int iVar3;
  
  if (DAT_00158840 != '\0') {
    LOAcquire();
    iVar3 = *param_2;
    *param_2 = iVar3 + param_1;
    LORelease();
    return iVar3;
  }
  do {
    iVar3 = *param_2;
    cVar1 = '\x01';
    bVar2 = (bool)ExclusiveMonitorPass(param_2,0x10);
    if (bVar2) {
      *param_2 = iVar3 + param_1;
      cVar1 = ExclusiveMonitorsStatus();
    }
  } while (cVar1 != '\0');
  return iVar3;
}



/* 00146d70 FUN_00146d70 */

long FUN_00146d70(long param_1,long *param_2)

{
  char cVar1;
  bool bVar2;
  long lVar3;
  
  if (DAT_00158840 != '\0') {
    LOAcquire();
    lVar3 = *param_2;
    *param_2 = lVar3 + param_1;
    LORelease();
    return lVar3;
  }
  do {
    lVar3 = *param_2;
    cVar1 = '\x01';
    bVar2 = (bool)ExclusiveMonitorPass(param_2,0x10);
    if (bVar2) {
      *param_2 = lVar3 + param_1;
      cVar1 = ExclusiveMonitorsStatus();
    }
  } while (cVar1 != '\0');
  return lVar3;
}



/* 00146da0 FUN_00146da0 */

undefined8 FUN_00146da0(undefined8 *param_1)

{
  int iVar1;
  undefined8 uVar2;
  undefined1 auStack_4f0 [624];
  undefined1 auStack_280 [528];
  undefined8 local_70;
  undefined1 auStack_68 [24];
  code *local_50;
  
  FUN_0014acb8(auStack_280);
  param_1[2] = 0;
  param_1[3] = 0;
  FUN_00147210(auStack_4f0,auStack_280);
  iVar1 = FUN_00147420(auStack_4f0);
  while( true ) {
    if (iVar1 == 0) {
      return 5;
    }
    if ((iVar1 < 0) || (iVar1 = FUN_00147448(auStack_4f0,auStack_68), iVar1 != 0)) break;
    if ((local_50 != (code *)0x0) &&
       (iVar1 = (*local_50)(1,1,*param_1,param_1,auStack_4f0), iVar1 != 8)) {
      if (iVar1 == 6) {
        FUN_001472b8(auStack_4f0,0xfffffffe,&local_70);
        param_1[3] = local_70;
        uVar2 = FUN_00146e98(auStack_280,auStack_4f0,param_1);
        return uVar2;
      }
      return 3;
    }
    iVar1 = FUN_00147420(auStack_4f0);
  }
  return 3;
}



/* 00146e98 FUN_00146e98 */

undefined8 FUN_00146e98(undefined8 param_1,undefined8 param_2,undefined8 *param_3)

{
  undefined *puVar1;
  int iVar2;
  undefined4 uVar3;
  undefined1 auStack_80 [24];
  code *local_68;
  long local_38;
  
  FUN_00147210(param_2,param_1);
  iVar2 = FUN_00147434(param_2);
  while( true ) {
    if (iVar2 == 0) {
      return 5;
    }
    if (iVar2 < 0) break;
    FUN_001472b8(param_2,0xfffffffe,&local_38);
    iVar2 = FUN_00147448(param_2,auStack_80);
    if (iVar2 != 0) {
      return 2;
    }
    if (local_68 != (code *)0x0) {
      uVar3 = 6;
      if (local_38 != param_3[3]) {
        uVar3 = 2;
      }
      iVar2 = (*local_68)(1,uVar3,*param_3,param_3,param_2);
      puVar1 = PTR___sF_00153af0;
      if (iVar2 != 8) {
        if (iVar2 == 7) {
          FUN_00147488(param_2);
          return 2;
        }
        return 2;
      }
      if (local_38 == param_3[3]) {
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","unwind_phase2",
                "during phase1 personality function said it would stop here, but now in phase2 it did not stop here"
               );
        fflush((FILE *)(puVar1 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    iVar2 = FUN_00147434(param_2);
  }
  return 2;
}



/* 00146fcc FUN_00146fcc */

void FUN_00146fcc(long param_1)

{
  undefined *puVar1;
  undefined1 auStack_4a0 [624];
  undefined1 auStack_230 [528];
  
  FUN_0014acb8(auStack_230);
  if (*(long *)(param_1 + 0x10) == 0) {
    FUN_00146e98(auStack_230,auStack_4a0,param_1);
  }
  else {
    FUN_00147050(auStack_230,auStack_4a0,param_1,*(long *)(param_1 + 0x10),
                 *(undefined8 *)(param_1 + 0x18));
  }
  puVar1 = PTR___sF_00153af0;
  fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","_Unwind_Resume",
          "_Unwind_Resume() can\'t return");
  fflush((FILE *)(puVar1 + 0x130));
                    /* WARNING: Subroutine does not return */
  abort();
}



/* 00147050 FUN_00147050 */

void FUN_00147050(undefined8 param_1,undefined8 param_2,undefined8 *param_3,code *param_4,
                 undefined8 param_5)

{
  int iVar1;
  undefined1 auStack_78 [24];
  code *local_60;
  
  FUN_00147210(param_2,param_1);
  iVar1 = FUN_00147434(param_2);
  while( true ) {
    if (iVar1 < 1) {
      (*param_4)(1,0x1a,*param_3,param_3,param_2,param_5);
      return;
    }
    iVar1 = FUN_00147448(param_2,auStack_78);
    if (iVar1 != 0) break;
    iVar1 = (*param_4)(1,10,*param_3,param_3,param_2,param_5);
    if (iVar1 != 0) {
      return;
    }
    if ((local_60 != (code *)0x0) &&
       (iVar1 = (*local_60)(1,10,*param_3,param_3,param_2), iVar1 != 8)) {
      if (iVar1 != 7) {
        return;
      }
      FUN_00147488(param_2);
    }
    iVar1 = FUN_00147434(param_2);
  }
  return;
}



/* 00147144 FUN_00147144 */

undefined8 FUN_00147144(undefined8 param_1)

{
  int iVar1;
  undefined1 auStack_58 [16];
  undefined8 local_48;
  
  iVar1 = FUN_00147448(param_1,auStack_58);
  if (iVar1 != 0) {
    local_48 = 0;
  }
  return local_48;
}



/* 00147178 FUN_00147178 */

undefined8 FUN_00147178(undefined8 param_1)

{
  int iVar1;
  undefined8 local_58 [9];
  
  iVar1 = FUN_00147448(param_1,local_58);
  if (iVar1 != 0) {
    local_58[0] = 0;
  }
  return local_58[0];
}



/* 001471ac FUN_001471ac */

void FUN_001471ac(long param_1)

{
  if (*(code **)(param_1 + 8) == (code *)0x0) {
    return;
  }
                    /* WARNING: Could not recover jumptable at 0x001471c0. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(param_1 + 8))(1,param_1);
  return;
}



/* 001471d0 FUN_001471d0 */

undefined8 FUN_001471d0(undefined8 param_1)

{
  undefined8 local_18;
  
  FUN_001472b8(param_1,0xffffffff,&local_18);
  return local_18;
}



/* 00147200 FUN_00147200 */

void FUN_00147200(undefined8 param_1,undefined8 param_2)

{
  FUN_00147334(param_1,0xffffffff,param_2);
  return;
}



/* 00147210 FUN_00147210 */

undefined8 FUN_00147210(undefined8 *param_1,void *param_2)

{
  undefined8 uVar1;
  undefined8 uVar2;
  undefined8 uVar3;
  undefined8 uVar4;
  undefined8 uVar5;
  undefined8 uVar6;
  undefined8 uVar7;
  
  *param_1 = &PTR_LAB_001537e8;
  param_1[1] = &DAT_00158850;
  memcpy(param_1 + 2,param_2,0x110);
  uVar3 = *(undefined8 *)((long)param_2 + 0x130);
  uVar2 = *(undefined8 *)((long)param_2 + 0x148);
  uVar1 = *(undefined8 *)((long)param_2 + 0x140);
  uVar7 = *(undefined8 *)((long)param_2 + 0x118);
  uVar6 = *(undefined8 *)((long)param_2 + 0x110);
  uVar5 = *(undefined8 *)((long)param_2 + 0x128);
  uVar4 = *(undefined8 *)((long)param_2 + 0x120);
  param_1[0x29] = *(undefined8 *)((long)param_2 + 0x138);
  param_1[0x28] = uVar3;
  param_1[0x2b] = uVar2;
  param_1[0x2a] = uVar1;
  param_1[0x25] = uVar7;
  param_1[0x24] = uVar6;
  param_1[0x27] = uVar5;
  param_1[0x26] = uVar4;
  uVar3 = *(undefined8 *)((long)param_2 + 0x170);
  uVar2 = *(undefined8 *)((long)param_2 + 0x188);
  uVar1 = *(undefined8 *)((long)param_2 + 0x180);
  uVar7 = *(undefined8 *)((long)param_2 + 0x158);
  uVar6 = *(undefined8 *)((long)param_2 + 0x150);
  uVar5 = *(undefined8 *)((long)param_2 + 0x168);
  uVar4 = *(undefined8 *)((long)param_2 + 0x160);
  param_1[0x31] = *(undefined8 *)((long)param_2 + 0x178);
  param_1[0x30] = uVar3;
  param_1[0x33] = uVar2;
  param_1[0x32] = uVar1;
  param_1[0x2d] = uVar7;
  param_1[0x2c] = uVar6;
  param_1[0x2f] = uVar5;
  param_1[0x2e] = uVar4;
  uVar3 = *(undefined8 *)((long)param_2 + 0x1b0);
  uVar2 = *(undefined8 *)((long)param_2 + 0x1c8);
  uVar1 = *(undefined8 *)((long)param_2 + 0x1c0);
  uVar7 = *(undefined8 *)((long)param_2 + 0x198);
  uVar6 = *(undefined8 *)((long)param_2 + 400);
  uVar5 = *(undefined8 *)((long)param_2 + 0x1a8);
  uVar4 = *(undefined8 *)((long)param_2 + 0x1a0);
  param_1[0x39] = *(undefined8 *)((long)param_2 + 0x1b8);
  param_1[0x38] = uVar3;
  param_1[0x3b] = uVar2;
  param_1[0x3a] = uVar1;
  param_1[0x35] = uVar7;
  param_1[0x34] = uVar6;
  param_1[0x37] = uVar5;
  param_1[0x36] = uVar4;
  uVar3 = *(undefined8 *)((long)param_2 + 0x1f0);
  uVar2 = *(undefined8 *)((long)param_2 + 0x208);
  uVar1 = *(undefined8 *)((long)param_2 + 0x200);
  uVar7 = *(undefined8 *)((long)param_2 + 0x1d8);
  uVar6 = *(undefined8 *)((long)param_2 + 0x1d0);
  uVar5 = *(undefined8 *)((long)param_2 + 0x1e8);
  uVar4 = *(undefined8 *)((long)param_2 + 0x1e0);
  param_1[0x41] = *(undefined8 *)((long)param_2 + 0x1f8);
  param_1[0x40] = uVar3;
  param_1[0x43] = uVar2;
  param_1[0x42] = uVar1;
  param_1[0x3d] = uVar7;
  param_1[0x3c] = uVar6;
  param_1[0x3f] = uVar5;
  param_1[0x3e] = uVar4;
  *(undefined8 *)((long)param_1 + 0x263) = 0;
  *(undefined8 *)((long)param_1 + 0x25b) = 0;
  param_1[0x45] = 0;
  param_1[0x44] = 0;
  param_1[0x47] = 0;
  param_1[0x46] = 0;
  param_1[0x49] = 0;
  param_1[0x48] = 0;
  param_1[0x4b] = 0;
  param_1[0x4a] = 0;
  FUN_00147cd8(param_1,0);
  return 0;
}



/* 001472b8 FUN_001472b8 */

undefined8 FUN_001472b8(long *param_1,undefined4 param_2,undefined8 *param_3)

{
  ulong uVar1;
  undefined8 uVar2;
  
  uVar1 = (**(code **)(*param_1 + 0x10))();
  if ((uVar1 & 1) == 0) {
    return 0xffffe672;
  }
  uVar2 = (**(code **)(*param_1 + 0x18))(param_1,param_2);
  *param_3 = uVar2;
  return 0;
}



/* 00147334 FUN_00147334 */

undefined8 FUN_00147334(long *param_1,int param_2,undefined8 param_3)

{
  ulong uVar1;
  long lVar2;
  undefined1 auStack_78 [32];
  long local_58;
  
  uVar1 = (**(code **)(*param_1 + 0x10))();
  if ((uVar1 & 1) == 0) {
    return 0xffffe672;
  }
  (**(code **)(*param_1 + 0x20))(param_1,param_2,param_3);
  if (param_2 == -1) {
    (**(code **)(*param_1 + 0x48))(param_1,auStack_78);
    (**(code **)(*param_1 + 0x68))(param_1,0);
    if (local_58 != 0) {
      lVar2 = (**(code **)(*param_1 + 0x18))(param_1,0xfffffffe);
      (**(code **)(*param_1 + 0x20))(param_1,0xfffffffe,local_58 + lVar2);
    }
  }
  return 0;
}



/* 00147420 FUN_00147420 */

void FUN_00147420(long *param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00147430. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_1 + 0x40))(param_1,0);
  return;
}



/* 00147434 FUN_00147434 */

void FUN_00147434(long *param_1)

{
                    /* WARNING: Could not recover jumptable at 0x00147444. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  (**(code **)(*param_1 + 0x40))(param_1,1);
  return;
}



/* 00147448 FUN_00147448 */

undefined4 FUN_00147448(long *param_1,long param_2)

{
  undefined4 uVar1;
  
  (**(code **)(*param_1 + 0x48))();
  uVar1 = 0xffffe66b;
  if (*(long *)(param_2 + 8) != 0) {
    uVar1 = 0;
  }
  return uVar1;
}



/* 00147488 FUN_00147488 */

undefined8 FUN_00147488(long *param_1)

{
  (**(code **)(*param_1 + 0x50))();
  return 0xffffe674;
}



/* 001474b0 FUN_001474b0 */

char * FUN_001474b0(undefined8 param_1,uint *param_2,undefined8 *param_3,long *param_4,ulong param_5
                   )

{
  byte bVar1;
  uint *puVar2;
  long lVar3;
  long lVar4;
  long lVar5;
  undefined8 uVar6;
  char *pcVar7;
  long lVar8;
  ulong uVar9;
  uint *puVar10;
  uint *local_48;
  
  puVar10 = param_2 + 1;
  uVar9 = (ulong)*param_2;
  if (*param_2 == 0xffffffff) {
    uVar9 = *(ulong *)(param_2 + 1);
    puVar10 = param_2 + 3;
  }
  if (uVar9 == 0) {
    pcVar7 = "FDE has zero length";
  }
  else if (*puVar10 == 0) {
    pcVar7 = "FDE is really a CIE";
  }
  else {
    lVar8 = (long)puVar10 - (ulong)*puVar10;
    if ((param_5 & 1) == 0) {
      pcVar7 = (char *)FUN_00147640(param_1,lVar8,param_4);
      if (pcVar7 != (char *)0x0) {
        return pcVar7;
      }
    }
    else if (*param_4 != lVar8) {
      return "CIE start does not match";
    }
    lVar8 = (long)puVar10 + uVar9;
    local_48 = puVar10 + 1;
    lVar3 = FUN_00149390(param_1,&local_48,lVar8,(char)param_4[3],0);
    lVar4 = FUN_00149390(param_1,&local_48,lVar8,*(byte *)(param_4 + 3) & 0xf,0);
    bVar1 = *(byte *)((long)param_4 + 0x31);
    param_3[5] = 0;
    if ((bVar1 & 1) == 0) {
      puVar10 = local_48;
    }
    else {
      lVar5 = FUN_0014971c(&local_48,lVar8);
      puVar2 = local_48;
      puVar10 = (uint *)((long)local_48 + lVar5);
      if ((*(byte *)((long)param_4 + 0x19) != 0xff) &&
         (lVar5 = FUN_00149390(param_1,&local_48,lVar8,*(byte *)((long)param_4 + 0x19) & 0xf,0),
         lVar5 != 0)) {
        local_48 = puVar2;
        uVar6 = FUN_00149390(param_1,&local_48,lVar8,*(undefined1 *)((long)param_4 + 0x19),0);
        param_3[5] = uVar6;
      }
    }
    pcVar7 = (char *)0x0;
    param_3[2] = puVar10;
    param_3[3] = lVar3;
    *param_3 = param_2;
    param_3[1] = lVar8 - (long)param_2;
    param_3[4] = lVar4 + lVar3;
  }
  return pcVar7;
}



/* 00147640 FUN_00147640 */

char * FUN_00147640(undefined8 param_1,uint *param_2,long *param_3)

{
  byte *pbVar1;
  byte bVar2;
  ulong uVar3;
  uint uVar4;
  undefined *puVar5;
  undefined1 uVar6;
  undefined4 uVar7;
  char *pcVar8;
  long lVar9;
  uint *puVar10;
  byte *pbVar11;
  byte *pbVar12;
  ulong uVar13;
  ulong uVar14;
  byte *pbVar15;
  byte *pbVar16;
  uint uVar17;
  byte *pbVar18;
  byte *local_48;
  
  *(undefined2 *)((long)param_3 + 0x33) = 0;
  param_3[4] = 0;
  param_3[5] = 0;
  *(undefined2 *)(param_3 + 6) = 0;
  *param_3 = (long)param_2;
  *(undefined4 *)(param_3 + 3) = 0xff00;
  puVar10 = param_2 + 1;
  uVar13 = (ulong)*param_2;
  if (*param_2 == 0xffffffff) {
    uVar13 = *(ulong *)(param_2 + 1);
    puVar10 = param_2 + 3;
    pbVar1 = (byte *)(uVar13 + (long)puVar10);
  }
  else {
    pbVar1 = (byte *)((long)puVar10 + uVar13);
  }
  if (uVar13 == 0) {
    pcVar8 = (char *)0x0;
  }
  else if (*puVar10 == 0) {
    uVar4 = puVar10[1];
    if (((byte)uVar4 & 0xfd) == 1) {
      pbVar18 = (byte *)((long)puVar10 + 5);
      pbVar11 = pbVar18;
      do {
        local_48 = pbVar11 + 1;
        bVar2 = *pbVar11;
        pbVar11 = local_48;
      } while (bVar2 != 0);
      uVar7 = FUN_0014971c(&local_48,pbVar1);
      uVar13 = 0;
      uVar14 = 0;
      *(undefined4 *)(param_3 + 5) = uVar7;
      puVar5 = PTR___sF_00153af0;
      pbVar11 = local_48;
      pbVar15 = local_48;
      do {
        pbVar12 = pbVar11;
        if (pbVar15 == pbVar1) {
          fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                  "truncated sleb128 expression");
          fflush((FILE *)(puVar5 + 0x130));
                    /* WARNING: Subroutine does not return */
          abort();
        }
        pbVar16 = pbVar15 + 1;
        bVar2 = *pbVar15;
        pbVar11 = pbVar12 + 1;
        uVar3 = uVar13 & 0x3f;
        uVar13 = uVar13 + 7;
        uVar14 = ((ulong)bVar2 & 0x7f) << uVar3 | uVar14;
        pbVar15 = pbVar16;
      } while ((char)bVar2 < '\0');
      uVar17 = (uint)(-1L << (uVar13 & 0x3f));
      if (0x38 < (int)uVar13 - 7U || bVar2 < 0x40) {
        uVar17 = 0;
      }
      *(uint *)((long)param_3 + 0x2c) = (uint)uVar14 | uVar17;
      if ((byte)uVar4 == 1) {
        local_48 = pbVar12 + 2;
        *(byte *)((long)param_3 + 0x32) = *pbVar16;
        bVar2 = *pbVar18;
      }
      else {
        local_48 = pbVar11;
        uVar6 = FUN_0014971c(&local_48,pbVar1);
        *(undefined1 *)((long)param_3 + 0x32) = uVar6;
        bVar2 = *pbVar18;
      }
      if (bVar2 == 0x7a) {
        FUN_0014971c(&local_48,pbVar1);
LAB_001477c0:
        bVar2 = *pbVar18;
        if (bVar2 < 0x50) {
          if (bVar2 < 0x47) {
            if (bVar2 != 0x42) {
              if (bVar2 != 0) goto LAB_00147860;
              goto LAB_001478a4;
            }
            *(undefined1 *)((long)param_3 + 0x33) = 1;
            pbVar18 = pbVar18 + 1;
            goto LAB_001477c0;
          }
          if (bVar2 == 0x47) {
            *(undefined1 *)((long)param_3 + 0x34) = 1;
            goto LAB_00147860;
          }
          if (bVar2 == 0x4c) {
            pbVar18 = pbVar18 + 1;
            *(byte *)((long)param_3 + 0x19) = *local_48;
            local_48 = local_48 + 1;
            goto LAB_001477c0;
          }
        }
        else if (bVar2 < 0x53) {
          if (bVar2 == 0x50) {
            bVar2 = *local_48;
            *(byte *)((long)param_3 + 0x1a) = bVar2;
            *(char *)((long)param_3 + 0x1b) = (char)(local_48 + 1) - (char)param_2;
            local_48 = local_48 + 1;
            lVar9 = FUN_00149390(param_1,&local_48,pbVar1,bVar2,0);
            param_3[4] = lVar9;
            pbVar18 = pbVar18 + 1;
            goto LAB_001477c0;
          }
          if (bVar2 == 0x52) {
            pbVar18 = pbVar18 + 1;
            *(byte *)(param_3 + 3) = *local_48;
            local_48 = local_48 + 1;
            goto LAB_001477c0;
          }
        }
        else {
          if (bVar2 == 0x53) {
            *(undefined1 *)(param_3 + 6) = 1;
            pbVar18 = pbVar18 + 1;
            goto LAB_001477c0;
          }
          if (bVar2 == 0x7a) {
            *(undefined1 *)((long)param_3 + 0x31) = 1;
            pbVar18 = pbVar18 + 1;
            goto LAB_001477c0;
          }
        }
LAB_00147860:
        pbVar18 = pbVar18 + 1;
        goto LAB_001477c0;
      }
LAB_001478a4:
      pcVar8 = (char *)0x0;
      param_3[1] = (long)pbVar1 - *param_3;
      param_3[2] = (long)local_48;
    }
    else {
      pcVar8 = "CIE version is not 1 or 3";
    }
  }
  else {
    pcVar8 = "CIE ID is not zero";
  }
  return pcVar8;
}



/* 00147cd8 FUN_00147cd8 */

void FUN_00147cd8(long *param_1,ulong param_2)

{
  int iVar1;
  int iVar2;
  long lVar3;
  ulong uVar4;
  int *piVar5;
  int *piVar6;
  undefined *puVar7;
  ulong uVar8;
  undefined1 auStack_6f0 [32];
  long local_6d0;
  long local_6b8;
  undefined4 uStack_6b0;
  long local_6a0;
  long lStack_698;
  long local_690;
  undefined1 auStack_688 [16];
  long local_678;
  long local_658;
  undefined1 *puStack_650;
  ulong local_648;
  
  *(undefined1 *)((long)param_1 + 0x26a) = 0;
  lVar3 = (**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
  if (lVar3 != 0) {
    local_658 = param_1[1];
    puStack_650 = auStack_688;
    uVar8 = lVar3 - (param_2 & 1);
    local_648 = uVar8;
    iVar2 = dl_iterate_phdr(&LAB_0014a57c,&local_658);
    if (((iVar2 != 0) && (local_678 != 0)) &&
       (uVar4 = FUN_0014a2a8(param_1,uVar8,auStack_688,0), (uVar4 & 1) != 0)) {
      return;
    }
    pthread_rwlock_rdlock((pthread_rwlock_t *)&DAT_00158854);
    for (puVar7 = PTR_DAT_00158380; puVar7 < PTR_DAT_00158388; puVar7 = puVar7 + 0x20) {
      if ((*(ulong *)(puVar7 + 8) <= uVar8) && (uVar8 < *(ulong *)(puVar7 + 0x10))) {
        lVar3 = *(long *)(puVar7 + 0x18);
        pthread_rwlock_unlock((pthread_rwlock_t *)&DAT_00158854);
        if ((lVar3 != 0) &&
           (lVar3 = FUN_001474b0(param_1[1],lVar3,&local_6b8,auStack_6f0,0), lVar3 == 0)) {
          memset(&local_658,0,0x618);
          uVar8 = FUN_001484d4(param_1[1],&local_6b8,auStack_6f0,uVar8,4,&local_658);
          if ((uVar8 & 1) != 0) {
            param_1[0x49] = 0;
            param_1[0x46] = local_690;
            param_1[0x47] = local_6d0;
            param_1[0x48] = local_648 & 0xffffffff;
            *(undefined4 *)(param_1 + 0x4a) = 0x3000000;
            param_1[0x45] = lStack_698;
            param_1[0x44] = local_6a0;
            param_1[0x4c] = 0;
            param_1[0x4b] = local_6b8;
            *(undefined4 *)((long)param_1 + 0x254) = uStack_6b0;
            return;
          }
        }
        goto LAB_00147e50;
      }
    }
    pthread_rwlock_unlock((pthread_rwlock_t *)&DAT_00158854);
LAB_00147e50:
    piVar5 = (int *)(**(code **)(*param_1 + 0x18))(param_1,0xffffffff);
    if (piVar5 != (int *)0x0) {
      piVar6 = (int *)__errno();
      iVar2 = *piVar6;
      syscall(0x87,0xffffffff,piVar5,0,8);
      iVar1 = *piVar6;
      *piVar6 = iVar2;
      if (((iVar1 != 0xe) && (*piVar5 == -0x2d7fee98)) && (piVar5[1] == -0x2bffffff)) {
        param_1[0x4c] = 0;
        param_1[0x45] = (long)(piVar5 + 1);
        param_1[0x44] = (long)piVar5;
        *(undefined1 *)((long)param_1 + 0x26a) = 1;
        param_1[0x49] = 0;
        param_1[0x48] = 0;
        param_1[0x4b] = 0;
        param_1[0x4a] = 0;
        param_1[0x47] = 0;
        param_1[0x46] = 0;
        return;
      }
    }
  }
  *(undefined1 *)(param_1 + 0x4d) = 1;
  return;
}



/* 00147f14 FUN_00147f14 */

void FUN_00147f14(undefined8 param_1,undefined4 param_2)

{
  FUN_0014abf8(param_2);
  return;
}



/* 00147f20 FUN_00147f20 */

undefined8 FUN_00147f20(long param_1)

{
  long lVar1;
  undefined8 uVar2;
  
  lVar1 = *(long *)(param_1 + 0x108);
  *(undefined8 *)(param_1 + 0x10) = *(undefined8 *)(lVar1 + 0x138);
  *(undefined8 *)(param_1 + 0x18) = *(undefined8 *)(lVar1 + 0x140);
  *(undefined8 *)(param_1 + 0x20) = *(undefined8 *)(lVar1 + 0x148);
  *(undefined8 *)(param_1 + 0x28) = *(undefined8 *)(lVar1 + 0x150);
  *(undefined8 *)(param_1 + 0x30) = *(undefined8 *)(lVar1 + 0x158);
  *(undefined8 *)(param_1 + 0x38) = *(undefined8 *)(lVar1 + 0x160);
  *(undefined8 *)(param_1 + 0x40) = *(undefined8 *)(lVar1 + 0x168);
  *(undefined8 *)(param_1 + 0x48) = *(undefined8 *)(lVar1 + 0x170);
  *(undefined8 *)(param_1 + 0x50) = *(undefined8 *)(lVar1 + 0x178);
  *(undefined8 *)(param_1 + 0x58) = *(undefined8 *)(lVar1 + 0x180);
  *(undefined8 *)(param_1 + 0x60) = *(undefined8 *)(lVar1 + 0x188);
  *(undefined8 *)(param_1 + 0x68) = *(undefined8 *)(lVar1 + 400);
  *(undefined8 *)(param_1 + 0x70) = *(undefined8 *)(lVar1 + 0x198);
  *(undefined8 *)(param_1 + 0x78) = *(undefined8 *)(lVar1 + 0x1a0);
  *(undefined8 *)(param_1 + 0x80) = *(undefined8 *)(lVar1 + 0x1a8);
  *(undefined8 *)(param_1 + 0x88) = *(undefined8 *)(lVar1 + 0x1b0);
  *(undefined8 *)(param_1 + 0x90) = *(undefined8 *)(lVar1 + 0x1b8);
  *(undefined8 *)(param_1 + 0x98) = *(undefined8 *)(lVar1 + 0x1c0);
  *(undefined8 *)(param_1 + 0xa0) = *(undefined8 *)(lVar1 + 0x1c8);
  *(undefined8 *)(param_1 + 0xa8) = *(undefined8 *)(lVar1 + 0x1d0);
  *(undefined8 *)(param_1 + 0xb0) = *(undefined8 *)(lVar1 + 0x1d8);
  *(undefined8 *)(param_1 + 0xb8) = *(undefined8 *)(lVar1 + 0x1e0);
  *(undefined8 *)(param_1 + 0xc0) = *(undefined8 *)(lVar1 + 0x1e8);
  *(undefined8 *)(param_1 + 200) = *(undefined8 *)(lVar1 + 0x1f0);
  *(undefined8 *)(param_1 + 0xd0) = *(undefined8 *)(lVar1 + 0x1f8);
  *(undefined8 *)(param_1 + 0xd8) = *(undefined8 *)(lVar1 + 0x200);
  *(undefined8 *)(param_1 + 0xe0) = *(undefined8 *)(lVar1 + 0x208);
  *(undefined8 *)(param_1 + 0xe8) = *(undefined8 *)(lVar1 + 0x210);
  *(undefined8 *)(param_1 + 0xf0) = *(undefined8 *)(lVar1 + 0x218);
  *(undefined8 *)(param_1 + 0xf8) = *(undefined8 *)(lVar1 + 0x220);
  *(undefined8 *)(param_1 + 0x100) = *(undefined8 *)(lVar1 + 0x228);
  *(undefined8 *)(param_1 + 0x108) = *(undefined8 *)(lVar1 + 0x230);
  uVar2 = *(undefined8 *)(lVar1 + 0x238);
  *(undefined1 *)(param_1 + 0x269) = 1;
  *(undefined8 *)(param_1 + 0x110) = uVar2;
  return 1;
}



/* 00148040 FUN_00148040 */

undefined8
FUN_00148040(undefined8 param_1,undefined8 param_2,undefined8 param_3,void *param_4,
            undefined1 *param_5,ulong param_6)

{
  bool bVar1;
  int iVar2;
  undefined *puVar3;
  undefined8 uVar4;
  long lVar5;
  ulong uVar6;
  ulong *puVar7;
  ulong uVar8;
  undefined8 *puVar9;
  undefined8 uVar10;
  int *piVar11;
  uint uVar12;
  ulong *puVar13;
  ulong uVar14;
  undefined1 auStack_b20 [288];
  ulong local_a00 [96];
  undefined1 auStack_700 [24];
  int local_6e8 [2];
  long local_6e0 [67];
  undefined8 local_4c8;
  undefined8 uStack_4c0;
  undefined1 auStack_e8 [48];
  undefined1 local_b8;
  byte local_b6;
  char local_b4;
  undefined1 auStack_b0 [48];
  undefined8 local_80;
  undefined8 uStack_78;
  
  lVar5 = FUN_001474b0(param_1,param_3,auStack_b0,auStack_e8,0);
  if (lVar5 == 0) {
    memset(auStack_700,0,0x618);
    uVar6 = FUN_001484d4(param_1,auStack_b0,auStack_e8,param_2,4,auStack_700);
    if ((uVar6 & 1) != 0) {
      uVar6 = FUN_0014904c(param_1,auStack_700,param_4);
      if (((param_6 & 1) != 0) && (local_b4 != '\0')) {
        for (uVar8 = *(ulong *)((long)param_4 + 0xf8) & 0xfffffffffffffff0; uVar8 < uVar6;
            uVar8 = uVar8 + 0x10) {
        }
      }
      memcpy(local_a00 + 0x1e,param_4,0x210);
      uVar8 = 0;
      uVar10 = 0;
      piVar11 = local_6e8;
      puVar13 = local_a00 + 0x1e;
      local_a00[0x3d] = uVar6;
      do {
        puVar3 = PTR___sF_00153af0;
        iVar2 = *piVar11;
        if (iVar2 == 0) {
          if (uVar8 == local_b6) {
            if (local_b6 < 0x1f) {
              puVar9 = (undefined8 *)((long)param_4 + 0xe8);
              if ((local_b6 != 0x1d) &&
                 (puVar9 = (undefined8 *)((long)param_4 + 0xf0), local_b6 != 0x1e))
              goto LAB_0014832c;
            }
            else {
              puVar9 = (undefined8 *)((long)param_4 + 0x108);
              if ((local_b6 != 0x22) &&
                 ((puVar9 = (undefined8 *)((long)param_4 + 0x100), local_b6 != 0x20 &&
                  (puVar9 = (undefined8 *)((long)param_4 + 0xf8), local_b6 != 0x1f)))) {
LAB_0014832c:
                if (0x1c < local_b6) {
                  fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getRegister",
                          "unsupported arm64 register");
                  fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                puVar9 = (undefined8 *)((long)param_4 + (ulong)local_b6 * 8);
              }
            }
            uVar10 = *puVar9;
          }
        }
        else {
          uVar12 = (uint)uVar8;
          if ((uVar12 & 0x60) == 0x40) {
            if (iVar2 < 5) {
              uVar14 = 0;
              if (iVar2 != 1) {
                if (iVar2 != 2) {
LAB_00148438:
                  fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n",
                          "getSavedFloatRegister","unsupported restore location for float register")
                  ;
                  fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                uVar14 = *(ulong *)(*(long *)(piVar11 + 2) + uVar6);
              }
            }
            else if (iVar2 == 5) {
              uVar14 = *(ulong *)((long)param_4 +
                                 ((*(long *)(piVar11 + 2) << 0x20) + -0x4000000000 >> 0x1d) + 0x110)
              ;
            }
            else {
              if (iVar2 != 6) goto LAB_00148438;
              puVar7 = (ulong *)FUN_001498e4(*(undefined8 *)(piVar11 + 2),param_1,param_4,uVar6);
              uVar14 = *puVar7;
            }
            local_a00[uVar8] = uVar14;
          }
          else if (uVar8 == local_b6) {
            uVar10 = FUN_00149180(param_1,param_4,uVar6,piVar11);
          }
          else if (uVar8 == 0x22) {
            local_a00[0x3f] = FUN_00149180(param_1,param_4,uVar6,piVar11);
          }
          else {
            if (0xffffffe0 < uVar12 - 0x40) {
              return 0xffffe672;
            }
            uVar14 = FUN_00149180(param_1,param_4,uVar6,piVar11);
            puVar3 = PTR___sF_00153af0;
            if ((int)uVar12 < 0x1f) {
              if (uVar12 == 0x1d) {
                local_a00[0x3b] = uVar14;
              }
              else if (uVar12 == 0x1e) {
                local_a00[0x3c] = uVar14;
              }
              else {
LAB_00148380:
                if (0x1c < uVar8) {
                  fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","setRegister",
                          "unsupported arm64 register");
                  fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
                  abort();
                }
                *puVar13 = uVar14;
              }
            }
            else if (uVar12 == 0x1f) {
              local_a00[0x3d] = uVar14;
            }
            else if (uVar12 == 0x22) {
              local_a00[0x3f] = uVar14;
            }
            else if (uVar12 != 0x20) goto LAB_00148380;
          }
        }
        uVar8 = uVar8 + 1;
        piVar11 = piVar11 + 4;
        puVar13 = puVar13 + 1;
        if (uVar8 == 0x60) {
          *param_5 = local_b8;
          memcpy(auStack_b20,param_4,0x210);
          uStack_78 = uStack_4c0;
          local_80 = local_4c8;
          uVar4 = local_80;
          local_80._0_4_ = (int)local_4c8;
          bVar1 = (int)local_80 != 0;
          if (bVar1) {
            local_80 = uVar4;
            FUN_00149180(param_1,auStack_b20,uVar6,&local_80);
          }
          local_a00[0x3e] = uVar10;
          memcpy(param_4,local_a00 + 0x1e,0x210);
          return 1;
        }
      } while( true );
    }
  }
  return 0xffffe66e;
}



/* 001484d4 FUN_001484d4 */

/* WARNING: Type propagation algorithm not settling */

undefined8
FUN_001484d4(undefined8 param_1,long *param_2,long *param_3,long param_4,int param_5,
            undefined4 *param_6)

{
  byte bVar1;
  byte *pbVar2;
  byte bVar3;
  undefined *puVar4;
  undefined8 *puVar5;
  undefined4 uVar6;
  long lVar7;
  char *__ptr;
  size_t __size;
  FILE *__s;
  uint uVar8;
  byte *pbVar9;
  ulong uVar10;
  undefined8 *puVar11;
  long lVar12;
  byte *pbVar13;
  int iVar14;
  ulong uVar15;
  ulong uVar16;
  ulong uVar17;
  ulong uVar18;
  long lVar19;
  ulong uVar20;
  undefined8 uVar21;
  undefined8 uVar22;
  undefined1 auStack_6f0 [8];
  undefined8 *local_6e8;
  undefined8 *puStack_6e0;
  undefined8 local_6d8;
  int local_6cc;
  undefined8 *local_6c8;
  undefined1 *local_6c0;
  undefined1 auStack_6a0 [544];
  undefined8 local_480 [124];
  byte *local_a0;
  ulong local_98 [7];
  
  puVar5 = (undefined8 *)auStack_6f0;
  lVar19 = 0;
  local_98[0] = param_3[2];
  local_98[1] = param_3[1] + *param_3;
  local_98[2] = 0xffffffffffffffff;
  local_98[3] = param_2[2];
  local_6cc = param_5;
  local_6d8 = param_1;
  local_98[4] = param_2[1] + *param_2;
  local_98[5] = param_4 - param_2[3];
  local_6c8 = (undefined8 *)0x0;
  local_6c0 = auStack_6a0;
  local_6e8 = local_480;
  puStack_6e0 = (undefined8 *)(param_6 + 0x8e);
  while( true ) {
    pbVar13 = *(byte **)((long)local_98 + lVar19);
    pbVar2 = *(byte **)((long)local_98 + lVar19 + 8);
    uVar20 = *(ulong *)((long)local_98 + lVar19 + 0x10);
    local_a0 = pbVar13;
    if (pbVar13 < pbVar2 && uVar20 != 0) break;
LAB_00148564:
    lVar19 = lVar19 + 0x18;
    if (lVar19 == 0x30) {
      return 1;
    }
  }
  uVar17 = 0;
LAB_00148594:
  puVar11 = local_6c8;
  puVar4 = PTR___sF_00153af0;
  pbVar9 = pbVar13 + 1;
  bVar3 = *pbVar13;
  local_a0 = pbVar9;
  switch((ulong)bVar3) {
  case 0:
    goto code_r0x00148d8c;
  case 1:
    uVar17 = FUN_00149390(local_6d8,&local_a0,pbVar2,(char)param_3[3],0);
    pbVar13 = local_a0;
    break;
  case 2:
    uVar8 = (uint)pbVar13[1];
    iVar14 = (int)param_3[5];
    local_a0 = pbVar13 + 2;
    goto LAB_001489c4;
  case 3:
    uVar8 = (uint)*(ushort *)(pbVar13 + 1);
    iVar14 = (int)param_3[5];
    local_a0 = pbVar13 + 3;
    goto LAB_001489c4;
  case 4:
    uVar8 = *(uint *)(pbVar13 + 1);
    iVar14 = (int)param_3[5];
    local_a0 = pbVar13 + 5;
LAB_001489c4:
    uVar17 = uVar17 + iVar14 * uVar8;
    pbVar13 = local_a0;
    break;
  case 5:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    lVar7 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_offset_extended DWARF unwind, reg too big\n";
      __size = 0x46;
      __s = (FILE *)(PTR___sF_00153af0 + 0x130);
      goto LAB_00148f3c;
    }
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    lVar12 = (long)*(int *)((long)param_3 + 0x2c);
    if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
      uVar21 = *puVar11;
      *(undefined1 *)((long)puVar11 + 4) = 1;
      *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
      *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
    }
LAB_00148b74:
    lVar7 = lVar7 * lVar12;
LAB_00148b78:
    *(undefined4 *)puVar11 = 2;
    puVar11[1] = lVar7;
    pbVar13 = local_a0;
    break;
  case 6:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_restore_extended DWARF unwind, reg too big\n";
LAB_00148e2c:
      __s = (FILE *)(PTR___sF_00153af0 + 0x130);
      __size = 0x47;
      goto LAB_00148f3c;
    }
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    if (*(char *)((long)puVar11 + 4) != '\0') {
      uVar22 = *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8);
      uVar21 = *(undefined8 *)(local_6c0 + uVar18 * 0x10);
LAB_00148d84:
      puVar11[1] = uVar22;
      *puVar11 = uVar21;
    }
    goto code_r0x00148d8c;
  case 7:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_undefined DWARF unwind, reg too big\n";
LAB_00148f30:
      __s = (FILE *)(PTR___sF_00153af0 + 0x130);
      __size = 0x40;
      goto LAB_00148f3c;
    }
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
      uVar21 = *puVar11;
      *(undefined1 *)((long)puVar11 + 4) = 1;
      *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
      *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
    }
    *(undefined4 *)puVar11 = 1;
    pbVar13 = local_a0;
    break;
  case 8:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_same_value DWARF unwind, reg too big\n";
LAB_00148f14:
      __s = (FILE *)(PTR___sF_00153af0 + 0x130);
      __size = 0x41;
      goto LAB_00148f3c;
    }
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
      uVar21 = *puVar11;
      *(undefined1 *)((long)puVar11 + 4) = 1;
      *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
      *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
    }
    *(undefined4 *)puVar11 = 0;
    pbVar13 = local_a0;
    break;
  case 9:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    uVar15 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_register DWARF unwind, reg too big\n";
      __size = 0x3f;
      __s = (FILE *)(PTR___sF_00153af0 + 0x130);
      goto LAB_00148f3c;
    }
    if (0x5f < uVar15) {
      __ptr = "libunwind: malformed DW_CFA_register DWARF unwind, reg2 too big\n";
      goto LAB_00148f30;
    }
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
      uVar21 = *puVar11;
      *(undefined1 *)((long)puVar11 + 4) = 1;
      *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
      *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
    }
    puVar11[1] = uVar15;
    *(undefined4 *)puVar11 = 5;
    pbVar13 = local_a0;
    break;
  case 10:
    puVar11 = puVar5 + 0xffffffffffffff3c;
    *puVar11 = local_6c8;
    memcpy(puVar5 + 0xffffffffffffff3d,param_6,0x618);
    local_6c8 = puVar11;
    puVar5 = puVar11;
    pbVar13 = local_a0;
    break;
  case 0xb:
    if (local_6c8 == (undefined8 *)0x0) {
      return 0;
    }
    memcpy(param_6,local_6c8 + 1,0x618);
    local_6c8 = (undefined8 *)*puVar11;
    pbVar13 = local_a0;
    break;
  case 0xc:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    uVar6 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_def_cfa DWARF unwind, reg too big\n";
      __size = 0x3e;
      __s = (FILE *)(PTR___sF_00153af0 + 0x130);
      goto LAB_00148f3c;
    }
    *param_6 = (int)uVar18;
    param_6[1] = uVar6;
    pbVar13 = local_a0;
    break;
  case 0xd:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_def_cfa_register DWARF unwind, reg too big\n";
      goto LAB_00148e2c;
    }
    *param_6 = (int)uVar18;
    pbVar13 = local_a0;
    break;
  case 0xe:
    uVar6 = FUN_0014971c(&local_a0,pbVar2);
    param_6[1] = uVar6;
    pbVar13 = local_a0;
    break;
  case 0xf:
    *param_6 = 0;
    *(byte **)(param_6 + 2) = pbVar9;
    goto LAB_00148cdc;
  case 0x10:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_expression DWARF unwind, reg too big\n";
      goto LAB_00148f14;
    }
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
      uVar21 = *puVar11;
      *(undefined1 *)((long)puVar11 + 4) = 1;
      *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
      *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
    }
    uVar6 = 6;
LAB_00148cd4:
    *(undefined4 *)puVar11 = uVar6;
    puVar11[1] = local_a0;
LAB_00148cdc:
    lVar7 = FUN_0014971c(&local_a0,pbVar2);
    local_a0 = local_a0 + lVar7;
    pbVar13 = local_a0;
    break;
  case 0x11:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    puVar4 = PTR___sF_00153af0;
    if (0x5f < uVar18) {
      __ptr = "libunwind: malformed DW_CFA_offset_extended_sf DWARF unwind, reg too big\n";
      __size = 0x49;
      __s = (FILE *)(PTR___sF_00153af0 + 0x130);
      goto LAB_00148f3c;
    }
    uVar15 = 0;
    uVar10 = 0;
    pbVar13 = local_a0;
    pbVar9 = local_a0;
    do {
      if (pbVar9 == pbVar2) {
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                "truncated sleb128 expression");
        fflush((FILE *)(puVar4 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
      bVar3 = *pbVar9;
      pbVar13 = pbVar13 + 1;
      uVar16 = uVar15 & 0x3f;
      uVar15 = uVar15 + 7;
      uVar10 = ((ulong)bVar3 & 0x7f) << uVar16 | uVar10;
      pbVar9 = pbVar9 + 1;
    } while ((char)bVar3 < '\0');
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    local_a0 = pbVar13;
    uVar16 = -1L << (uVar15 & 0x3f);
    iVar14 = *(int *)((long)param_3 + 0x2c);
    if (0x38 < (int)uVar15 - 7U || bVar3 < 0x40) {
      uVar16 = 0;
    }
    if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
      uVar21 = *puVar11;
      *(undefined1 *)((long)puVar11 + 4) = 1;
      *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
      *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
    }
    uVar10 = uVar10 | uVar16;
    uVar6 = 2;
LAB_00148c78:
    *(undefined4 *)puVar11 = uVar6;
    puVar11[1] = uVar10 * (long)iVar14;
    pbVar13 = local_a0;
    break;
  case 0x12:
    uVar15 = FUN_0014971c(&local_a0,pbVar2);
    puVar4 = PTR___sF_00153af0;
    uVar18 = 0;
    uVar10 = 0;
    pbVar13 = local_a0;
    pbVar9 = local_a0;
    do {
      if (pbVar9 == pbVar2) {
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                "truncated sleb128 expression");
        fflush((FILE *)(puVar4 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
      bVar3 = *pbVar9;
      pbVar13 = pbVar13 + 1;
      uVar16 = uVar18 & 0x3f;
      uVar18 = uVar18 + 7;
      uVar10 = ((ulong)bVar3 & 0x7f) << uVar16 | uVar10;
      pbVar9 = pbVar9 + 1;
    } while ((char)bVar3 < '\0');
    local_a0 = pbVar13;
    if (0x5f < uVar15) {
      __ptr = "libunwind: malformed DW_CFA_def_cfa_sf DWARF unwind, reg too big\n";
      goto LAB_00148f14;
    }
    iVar14 = *(int *)((long)param_3 + 0x2c);
    uVar8 = (uint)(-1L << (uVar18 & 0x3f));
    if (0x38 < (int)uVar18 - 7U || bVar3 < 0x40) {
      uVar8 = 0;
    }
    *param_6 = (int)uVar15;
    param_6[1] = iVar14 * ((uint)uVar10 | uVar8);
    break;
  case 0x13:
    uVar18 = 0;
    uVar15 = 0;
    pbVar13 = pbVar9;
    do {
      if (pbVar13 == pbVar2) {
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                "truncated sleb128 expression");
        fflush((FILE *)(puVar4 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
      bVar3 = *pbVar13;
      pbVar9 = pbVar9 + 1;
      uVar10 = uVar18 & 0x3f;
      uVar18 = uVar18 + 7;
      uVar15 = ((ulong)bVar3 & 0x7f) << uVar10 | uVar15;
      pbVar13 = pbVar13 + 1;
    } while ((char)bVar3 < '\0');
    local_a0 = pbVar9;
    uVar8 = (uint)(-1L << (uVar18 & 0x3f));
    if (0x38 < (int)uVar18 - 7U || bVar3 < 0x40) {
      uVar8 = 0;
    }
    param_6[1] = *(int *)((long)param_3 + 0x2c) * ((uint)uVar15 | uVar8);
    pbVar13 = pbVar9;
    break;
  case 0x14:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (0x5f < uVar18) {
      fprintf((FILE *)(PTR___sF_00153af0 + 0x130),
              "libunwind: malformed DW_CFA_val_offset DWARF unwind, reg (%lu) out of range\n\n",
              uVar18);
      goto LAB_00148f44;
    }
    lVar7 = FUN_0014971c(&local_a0,pbVar2);
    puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
    iVar14 = *(int *)((long)param_3 + 0x2c);
    if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
      uVar21 = *puVar11;
      *(undefined1 *)((long)puVar11 + 4) = 1;
      *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
      *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
    }
    *(undefined4 *)puVar11 = 4;
    puVar11[1] = lVar7 * iVar14;
    pbVar13 = local_a0;
    break;
  case 0x15:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    puVar4 = PTR___sF_00153af0;
    if (uVar18 < 0x60) {
      uVar15 = 0;
      uVar10 = 0;
      pbVar13 = local_a0;
      pbVar9 = local_a0;
      do {
        if (pbVar9 == pbVar2) {
          fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                  "truncated sleb128 expression");
          fflush((FILE *)(puVar4 + 0x130));
                    /* WARNING: Subroutine does not return */
          abort();
        }
        bVar3 = *pbVar9;
        pbVar13 = pbVar13 + 1;
        uVar16 = uVar15 & 0x3f;
        uVar15 = uVar15 + 7;
        uVar10 = ((ulong)bVar3 & 0x7f) << uVar16 | uVar10;
        pbVar9 = pbVar9 + 1;
      } while ((char)bVar3 < '\0');
      puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
      local_a0 = pbVar13;
      uVar16 = -1L << (uVar15 & 0x3f);
      iVar14 = *(int *)((long)param_3 + 0x2c);
      if (0x38 < (int)uVar15 - 7U || bVar3 < 0x40) {
        uVar16 = 0;
      }
      if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
        uVar21 = *puVar11;
        *(undefined1 *)((long)puVar11 + 4) = 1;
        *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
        *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
      }
      uVar10 = uVar10 | uVar16;
      uVar6 = 4;
      goto LAB_00148c78;
    }
    __ptr = "libunwind: malformed DW_CFA_val_offset_sf DWARF unwind, reg too big\n";
    __size = 0x44;
    __s = (FILE *)(PTR___sF_00153af0 + 0x130);
    goto LAB_00148f3c;
  case 0x16:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (uVar18 < 0x60) {
      puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
      if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
        uVar21 = *puVar11;
        *(undefined1 *)((long)puVar11 + 4) = 1;
        *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
        *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
      }
      uVar6 = 7;
      goto LAB_00148cd4;
    }
    __ptr = "libunwind: malformed DW_CFA_val_expression DWARF unwind, reg too big\n";
    __size = 0x45;
    __s = (FILE *)(PTR___sF_00153af0 + 0x130);
    goto LAB_00148f3c;
  default:
    bVar1 = bVar3 & 0xc0;
    uVar18 = (ulong)bVar3 & 0x3f;
    if (bVar1 != 0x40) {
      if (bVar1 != 0xc0) {
        if (bVar1 != 0x80) {
          return 0;
        }
        lVar7 = FUN_0014971c(&local_a0,pbVar2);
        puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
        lVar12 = (long)*(int *)((long)param_3 + 0x2c);
        if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
          uVar21 = *puVar11;
          *(undefined1 *)((long)puVar11 + 4) = 1;
          *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
          *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
        }
        goto LAB_00148b74;
      }
      puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
      if (*(char *)((long)puVar11 + 4) != '\0') {
        uVar22 = *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8);
        uVar21 = *(undefined8 *)(local_6c0 + uVar18 * 0x10);
        goto LAB_00148d84;
      }
      goto code_r0x00148d8c;
    }
    uVar17 = uVar17 + (uint)((int)param_3[5] * (int)uVar18);
    pbVar13 = pbVar9;
    break;
  case 0x2d:
    if (local_6cc != 4) goto code_r0x00148d8c;
    if ((*(byte *)(param_6 + 0x8f) & 1) == 0) {
      uVar22 = puStack_6e0[1];
      uVar21 = *puStack_6e0;
      *(undefined1 *)(param_6 + 0x8f) = 1;
      local_6e8[1] = uVar22;
      *local_6e8 = uVar21;
    }
    *(ulong *)(param_6 + 0x90) = *(ulong *)(param_6 + 0x90) ^ 1;
    pbVar13 = local_a0;
    break;
  case 0x2e:
    uVar6 = FUN_0014971c(&local_a0,pbVar2);
    param_6[4] = uVar6;
    pbVar13 = local_a0;
    break;
  case 0x2f:
    uVar18 = FUN_0014971c(&local_a0,pbVar2);
    if (uVar18 < 0x60) {
      lVar7 = FUN_0014971c(&local_a0,pbVar2);
      puVar11 = (undefined8 *)(param_6 + uVar18 * 4 + 6);
      iVar14 = *(int *)((long)param_3 + 0x2c);
      if ((*(byte *)((long)puVar11 + 4) & 1) == 0) {
        uVar21 = *puVar11;
        *(undefined1 *)((long)puVar11 + 4) = 1;
        *(undefined8 *)((long)(local_6c0 + uVar18 * 0x10) + 8) = puVar11[1];
        *(undefined8 *)(local_6c0 + uVar18 * 0x10) = uVar21;
      }
      lVar7 = -(lVar7 * iVar14);
      goto LAB_00148b78;
    }
    __ptr = "libunwind: malformed DW_CFA_GNU_negative_offset_extended DWARF unwind, reg too big\n";
    __size = 0x53;
    __s = (FILE *)(PTR___sF_00153af0 + 0x130);
LAB_00148f3c:
    fwrite(__ptr,__size,1,__s);
LAB_00148f44:
    fflush((FILE *)(PTR___sF_00153af0 + 0x130));
    return 0;
  }
joined_r0x00148b18:
  if ((pbVar2 <= pbVar13) || (uVar20 <= uVar17)) goto LAB_00148564;
  goto LAB_00148594;
code_r0x00148d8c:
  pbVar13 = local_a0;
  goto joined_r0x00148b18;
}



/* 0014904c FUN_0014904c */

long FUN_0014904c(undefined8 param_1,uint *param_2,long param_3)

{
  uint uVar1;
  undefined *puVar2;
  long lVar3;
  
  puVar2 = PTR___sF_00153af0;
  uVar1 = *param_2;
  if ((int)uVar1 < 0x1e) {
    if ((int)uVar1 < 0) {
      if (uVar1 == 0xfffffffe) {
LAB_0014908c:
        return *(long *)(param_3 + 0xf8) + (long)(int)param_2[1];
      }
      if (uVar1 == 0xffffffff) goto LAB_001490d0;
    }
    else {
      if (uVar1 == 0) {
        lVar3 = FUN_001498e4(*(undefined8 *)(param_2 + 2),param_1,param_3,0);
        return lVar3;
      }
      if (uVar1 == 0x1d) {
        return *(long *)(param_3 + 0xe8) + (long)(int)param_2[1];
      }
    }
  }
  else if ((int)uVar1 < 0x20) {
    if (uVar1 == 0x1e) {
      return *(long *)(param_3 + 0xf0) + (long)(int)param_2[1];
    }
    if (uVar1 == 0x1f) goto LAB_0014908c;
  }
  else {
    if (uVar1 == 0x22) {
      return *(long *)(param_3 + 0x108) + (long)(int)param_2[1];
    }
    if (uVar1 == 0x20) {
LAB_001490d0:
      return *(long *)(param_3 + 0x100) + (long)(int)param_2[1];
    }
  }
  if (0x1c < uVar1) {
    fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getRegister",
            "unsupported arm64 register");
    fflush((FILE *)(puVar2 + 0x130));
                    /* WARNING: Subroutine does not return */
    abort();
  }
  return *(long *)(param_3 + (ulong)uVar1 * 8) + (long)(int)param_2[1];
}



/* 00149180 FUN_00149180 */

undefined8 FUN_00149180(undefined8 param_1,long param_2,long param_3,int *param_4)

{
  int iVar1;
  undefined *puVar2;
  undefined8 uVar3;
  undefined8 *puVar4;
  uint uVar5;
  
  puVar2 = PTR___sF_00153af0;
  iVar1 = *param_4;
  if (iVar1 < 5) {
    if (iVar1 == 1) {
      return 0;
    }
    if ((iVar1 == 2) || (iVar1 == 3)) {
      return *(undefined8 *)(*(long *)(param_4 + 2) + param_3);
    }
  }
  else {
    if (iVar1 == 5) {
      uVar5 = (uint)*(ulong *)(param_4 + 2);
      if ((int)uVar5 < 0x1e) {
        if (uVar5 == 0xfffffffe) {
LAB_001492bc:
          return *(undefined8 *)(param_2 + 0xf8);
        }
        if (uVar5 == 0xffffffff) goto LAB_001492a4;
        if (uVar5 == 0x1d) {
          return *(undefined8 *)(param_2 + 0xe8);
        }
      }
      else if ((int)uVar5 < 0x20) {
        if (uVar5 == 0x1e) {
          return *(undefined8 *)(param_2 + 0xf0);
        }
        if (uVar5 == 0x1f) goto LAB_001492bc;
      }
      else {
        if (uVar5 == 0x22) {
          return *(undefined8 *)(param_2 + 0x108);
        }
        if (uVar5 == 0x20) {
LAB_001492a4:
          return *(undefined8 *)(param_2 + 0x100);
        }
      }
      if (0x1c < uVar5) {
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getRegister",
                "unsupported arm64 register");
        fflush((FILE *)(puVar2 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
      return *(undefined8 *)(param_2 + (*(ulong *)(param_4 + 2) & 0x1f) * 8);
    }
    if (iVar1 == 6) {
      puVar4 = (undefined8 *)FUN_001498e4(*(undefined8 *)(param_4 + 2),param_1,param_2,param_3);
      return *puVar4;
    }
    if (iVar1 == 7) {
      uVar3 = FUN_001498e4(*(undefined8 *)(param_4 + 2),param_1,param_2,param_3);
      return uVar3;
    }
  }
  fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSavedRegister",
          "unsupported restore location for register");
  fflush((FILE *)(puVar2 + 0x130));
                    /* WARNING: Subroutine does not return */
  abort();
}



/* 00149390 FUN_00149390 */

/* WARNING: Type propagation algorithm not settling */

undefined8 * FUN_00149390(undefined8 param_1,long *param_2,ulong *param_3,uint param_4,long param_5)

{
  uint uVar1;
  byte bVar2;
  undefined *puVar3;
  undefined8 *puVar4;
  ulong uVar5;
  ulong *puVar6;
  ulong uVar7;
  ulong uVar8;
  ulong *puVar9;
  ulong *puVar10;
  
  puVar3 = PTR___sF_00153af0;
  uVar1 = param_4 & 0xf;
  puVar10 = (ulong *)*param_2;
  if (uVar1 < 4) {
    if (uVar1 < 2) {
      if ((param_4 & 0xf) == 0) goto LAB_001494dc;
      if (uVar1 != 1) {
LAB_001496e8:
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getEncodedP",
                "unknown pointer encoding");
        fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
      puVar4 = (undefined8 *)FUN_0014971c(param_2,param_3);
      puVar3 = PTR___sF_00153af0;
    }
    else if (uVar1 == 2) {
      puVar4 = (undefined8 *)(ulong)(ushort)*puVar10;
      *param_2 = (long)puVar10 + 2;
      puVar3 = PTR___sF_00153af0;
    }
    else {
      if (uVar1 != 3) goto LAB_001496e8;
      puVar4 = (undefined8 *)(ulong)(uint)*puVar10;
      *param_2 = (long)((long)puVar10 + 4);
      puVar3 = PTR___sF_00153af0;
    }
  }
  else if (uVar1 < 10) {
    if (uVar1 == 4) {
LAB_001494dc:
      puVar4 = (undefined8 *)*puVar10;
      *param_2 = (long)(puVar10 + 1);
      puVar3 = PTR___sF_00153af0;
    }
    else {
      if (uVar1 != 9) goto LAB_001496e8;
      uVar7 = 0;
      uVar5 = 0;
      puVar6 = puVar10;
      puVar9 = puVar10;
      do {
        if (puVar9 == param_3) {
          fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                  "truncated sleb128 expression");
          fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
          abort();
        }
        bVar2 = (byte)*puVar9;
        puVar6 = (ulong *)((long)puVar6 + 1);
        uVar8 = uVar7 & 0x3f;
        uVar7 = uVar7 + 7;
        uVar5 = ((ulong)bVar2 & 0x7f) << uVar8 | uVar5;
        puVar9 = (ulong *)((long)puVar9 + 1);
      } while ((char)bVar2 < '\0');
      *param_2 = (long)puVar6;
      uVar8 = -1L << (uVar7 & 0x3f);
      if (0x38 < (int)uVar7 - 7U || bVar2 < 0x40) {
        uVar8 = 0;
      }
      puVar4 = (undefined8 *)(uVar5 | uVar8);
      puVar3 = PTR___sF_00153af0;
    }
  }
  else if (uVar1 == 10) {
    puVar4 = (undefined8 *)(long)(short)*puVar10;
    *param_2 = (long)puVar10 + 2;
    puVar3 = PTR___sF_00153af0;
  }
  else {
    if (uVar1 != 0xb) {
      if (uVar1 != 0xc) goto LAB_001496e8;
      goto LAB_001494dc;
    }
    puVar4 = (undefined8 *)(long)(int)(uint)*puVar10;
    *param_2 = (long)((long)puVar10 + 4);
    puVar3 = PTR___sF_00153af0;
  }
  uVar1 = (param_4 & 0xff) >> 4 & 7;
  PTR___sF_00153af0 = puVar3;
  if (uVar1 < 2) {
    if (uVar1 != 0) {
      if (uVar1 != 1) goto LAB_001496b4;
      puVar4 = (undefined8 *)((long)puVar4 + (long)puVar10);
    }
LAB_00149568:
    if ((param_4 >> 7 & 1) == 0) {
      return puVar4;
    }
    return (undefined8 *)*puVar4;
  }
  if (uVar1 < 4) {
    if (uVar1 == 3) {
      if (param_5 == 0) {
        fprintf((FILE *)(puVar3 + 0x130),"libunwind: %s - %s\n","getEncodedP",
                "DW_EH_PE_datarel is invalid with a datarelBase of 0");
        fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
      puVar4 = (undefined8 *)((long)puVar4 + param_5);
      goto LAB_00149568;
    }
    if (uVar1 == 2) {
      fprintf((FILE *)(puVar3 + 0x130),"libunwind: %s - %s\n","getEncodedP",
              "DW_EH_PE_textrel pointer encoding not supported");
      fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
      abort();
    }
  }
  else {
    if (uVar1 == 4) {
      fprintf((FILE *)(puVar3 + 0x130),"libunwind: %s - %s\n","getEncodedP",
              "DW_EH_PE_funcrel pointer encoding not supported");
      fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
      abort();
    }
    if (uVar1 == 5) {
      fprintf((FILE *)(puVar3 + 0x130),"libunwind: %s - %s\n","getEncodedP",
              "DW_EH_PE_aligned pointer encoding not supported");
      fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
      abort();
    }
  }
LAB_001496b4:
  fprintf((FILE *)(puVar3 + 0x130),"libunwind: %s - %s\n","getEncodedP","unknown pointer encoding");
  fflush((FILE *)(puVar3 + 0x130));
                    /* WARNING: Subroutine does not return */
  abort();
}



/* 0014971c FUN_0014971c */

ulong FUN_0014971c(long *param_1,byte *param_2)

{
  byte bVar1;
  undefined *puVar2;
  ulong uVar3;
  byte *pbVar4;
  byte *pbVar5;
  
  puVar2 = PTR___sF_00153af0;
  pbVar4 = (byte *)*param_1;
  if (pbVar4 != param_2) {
    pbVar5 = pbVar4 + 1;
    uVar3 = (ulong)*pbVar4 & 0x7f;
    if (-1 < (char)*pbVar4) {
LAB_0014974c:
      *param_1 = (long)pbVar5;
      return uVar3;
    }
    if (pbVar5 != param_2) {
      uVar3 = uVar3 | (ulong)((int)(char)pbVar4[1] & 0x7f) << 7;
      pbVar5 = pbVar4 + 2;
      if (-1 < (char)pbVar4[1]) goto LAB_0014974c;
      if (pbVar5 != param_2) {
        uVar3 = uVar3 | (ulong)((int)(char)pbVar4[2] & 0x7f) << 0xe;
        pbVar5 = pbVar4 + 3;
        if (-1 < (char)pbVar4[2]) goto LAB_0014974c;
        if (pbVar5 != param_2) {
          uVar3 = uVar3 | (ulong)((int)(char)pbVar4[3] & 0x7f) << 0x15;
          pbVar5 = pbVar4 + 4;
          if (-1 < (char)pbVar4[3]) goto LAB_0014974c;
          if (pbVar5 != param_2) {
            uVar3 = uVar3 | (ulong)((int)(char)pbVar4[4] & 0x7f) << 0x1c;
            pbVar5 = pbVar4 + 5;
            if (-1 < (char)pbVar4[4]) goto LAB_0014974c;
            if (pbVar5 != param_2) {
              uVar3 = uVar3 | (ulong)((int)(char)pbVar4[5] & 0x7f) << 0x23;
              pbVar5 = pbVar4 + 6;
              if (-1 < (char)pbVar4[5]) goto LAB_0014974c;
              if (pbVar5 != param_2) {
                uVar3 = uVar3 | (ulong)((int)(char)pbVar4[6] & 0x7f) << 0x2a;
                pbVar5 = pbVar4 + 7;
                if (-1 < (char)pbVar4[6]) goto LAB_0014974c;
                if (pbVar5 != param_2) {
                  uVar3 = uVar3 | (ulong)((int)(char)pbVar4[7] & 0x7f) << 0x31;
                  pbVar5 = pbVar4 + 8;
                  if (-1 < (char)pbVar4[7]) goto LAB_0014974c;
                  if (pbVar5 != param_2) {
                    uVar3 = uVar3 | (ulong)((int)(char)pbVar4[8] & 0x7f) << 0x38;
                    pbVar5 = pbVar4 + 9;
                    if (-1 < (char)pbVar4[8]) goto LAB_0014974c;
                    if (pbVar5 != param_2) {
                      bVar1 = *pbVar5;
                      if ((bVar1 & 0x7e) == 0) {
                        if (-1 < (char)bVar1) {
                          *param_1 = (long)(pbVar4 + 10);
                          return uVar3 | (ulong)bVar1 << 0x3f;
                        }
                        if (pbVar4 + 10 == param_2) goto LAB_0014987c;
                      }
                      fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n",
                              "getULEB128","malformed uleb128 expression");
                      fflush((FILE *)(puVar2 + 0x130));
                    /* WARNING: Subroutine does not return */
                      abort();
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
LAB_0014987c:
  fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getULEB128",
          "truncated uleb128 expression");
  fflush((FILE *)(puVar2 + 0x130));
                    /* WARNING: Subroutine does not return */
  abort();
}



/* 001498e4 FUN_001498e4 */

ulong FUN_001498e4(byte *param_1,undefined8 param_2,long param_3,ulong param_4)

{
  ulong *puVar1;
  ulong *puVar2;
  ulong *puVar3;
  ulong *puVar4;
  ulong *puVar5;
  byte *pbVar6;
  byte bVar7;
  byte bVar8;
  undefined *puVar9;
  uint uVar10;
  long lVar11;
  ulong uVar12;
  ulong uVar13;
  byte *pbVar14;
  ulong *puVar15;
  uint uVar16;
  ulong uVar17;
  ulong uVar18;
  byte *pbVar19;
  ulong *puVar20;
  undefined1 auVar21 [16];
  ulong local_380 [99];
  byte *local_68;
  
  local_68 = param_1;
  lVar11 = FUN_0014971c(&local_68,param_1 + 0x14);
  local_380[0] = param_4;
  pbVar6 = local_68 + lVar11;
  if (local_68 < pbVar6) {
    puVar1 = (ulong *)(param_3 + 0xf0);
    puVar2 = (ulong *)(param_3 + 0xe8);
    puVar3 = (ulong *)(param_3 + 0x108);
    puVar4 = (ulong *)(param_3 + 0xf8);
    puVar20 = local_380;
    puVar5 = (ulong *)(param_3 + 0x100);
    pbVar19 = local_68;
    do {
      puVar9 = PTR___sF_00153af0;
      pbVar14 = pbVar19 + 1;
      local_68 = pbVar14;
      bVar8 = *pbVar19;
      uVar10 = (uint)bVar8;
      if (0x91 < uVar10 - 3) {
code_r0x0014a168:
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","evaluateExpression",
                "DWARF opcode not implemented");
        fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
      uVar16 = (uint)bVar8;
      puVar15 = puVar4;
      switch(uVar10) {
      case 3:
      case 0xe:
      case 0xf:
        uVar17 = *(ulong *)(pbVar19 + 1);
        local_68 = pbVar19 + 9;
        goto LAB_00149dcc;
      case 4:
      case 5:
      case 7:
        goto code_r0x0014a168;
      case 6:
        puVar15 = (ulong *)*puVar20;
LAB_00149d5c:
        *puVar20 = *puVar15;
        goto LAB_00149968;
      case 8:
        uVar17 = (ulong)pbVar19[1];
        goto LAB_00149d30;
      case 9:
        uVar17 = (ulong)(char)pbVar19[1];
LAB_00149d30:
        local_68 = pbVar19 + 2;
        goto LAB_00149dcc;
      case 10:
        uVar17 = (ulong)*(ushort *)(pbVar19 + 1);
        local_68 = pbVar19 + 3;
        goto LAB_00149dcc;
      case 0xb:
        uVar17 = (ulong)*(short *)(pbVar19 + 1);
        local_68 = pbVar19 + 3;
        goto LAB_00149dcc;
      case 0xc:
        uVar17 = (ulong)*(uint *)(pbVar19 + 1);
        local_68 = pbVar19 + 5;
        goto LAB_00149dcc;
      case 0xd:
        uVar17 = (ulong)*(int *)(pbVar19 + 1);
        local_68 = pbVar19 + 5;
        goto LAB_00149dcc;
      case 0x10:
        uVar17 = FUN_0014971c(&local_68,pbVar6);
        puVar20 = puVar20 + 1;
        *puVar20 = uVar17;
        goto LAB_00149968;
      case 0x11:
        uVar17 = 0;
        uVar12 = 0;
        pbVar19 = pbVar14;
        do {
          if (pbVar19 == pbVar6) {
            fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                    "truncated sleb128 expression");
            fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
            abort();
          }
          bVar8 = *pbVar19;
          pbVar14 = pbVar14 + 1;
          uVar13 = uVar17 & 0x3f;
          uVar17 = uVar17 + 7;
          uVar12 = ((ulong)bVar8 & 0x7f) << uVar13 | uVar12;
          pbVar19 = pbVar19 + 1;
        } while ((char)bVar8 < '\0');
        local_68 = pbVar14;
        uVar13 = -1L << (uVar17 & 0x3f);
        if (0x38 < (int)uVar17 - 7U || bVar8 < 0x40) {
          uVar13 = 0;
        }
        puVar20 = puVar20 + 1;
        *puVar20 = uVar12 | uVar13;
        goto LAB_00149968;
      case 0x12:
        uVar17 = *puVar20;
        goto LAB_00149964;
      case 0x13:
        puVar20 = puVar20 + -1;
        goto LAB_00149968;
      case 0x14:
        uVar17 = puVar20[-1];
        goto LAB_00149964;
      case 0x15:
        local_68 = pbVar19 + 2;
        uVar17 = puVar20[-(ulong)pbVar19[1]];
LAB_00149dcc:
LAB_00149964:
        puVar20[1] = uVar17;
        puVar20 = puVar20 + 1;
        goto LAB_00149968;
      case 0x16:
        auVar21 = NEON_ext(*(undefined1 (*) [16])(puVar20 + -1),*(undefined1 (*) [16])(puVar20 + -1)
                           ,8,1);
        *puVar20 = auVar21._8_8_;
        puVar20[-1] = auVar21._0_8_;
        goto LAB_00149968;
      case 0x17:
        uVar17 = *puVar20;
        *puVar20 = SUB168(*(undefined1 (*) [16])(puVar20 + -2),8);
        puVar20[-1] = SUB168(*(undefined1 (*) [16])(puVar20 + -2),0);
        puVar20[-2] = uVar17;
        goto LAB_00149968;
      case 0x18:
        puVar15 = (ulong *)*puVar20;
        puVar20 = puVar20 + -1;
        *puVar20 = *puVar15;
        goto LAB_00149968;
      case 0x19:
        uVar17 = *puVar20;
        if ((long)uVar17 < 0) goto LAB_00149f04;
        goto LAB_00149968;
      case 0x1a:
        uVar17 = puVar20[-1] & *puVar20;
        break;
      case 0x1b:
        uVar17 = 0;
        if (*puVar20 != 0) {
          uVar17 = (long)puVar20[-1] / (long)*puVar20;
        }
        break;
      case 0x1c:
        uVar17 = puVar20[-1] - *puVar20;
        break;
      case 0x1d:
        uVar17 = *puVar20;
        lVar11 = 0;
        if (uVar17 != 0) {
          lVar11 = (long)puVar20[-1] / (long)uVar17;
        }
        uVar17 = puVar20[-1] - lVar11 * uVar17;
        break;
      case 0x1e:
        uVar17 = puVar20[-1] * *puVar20;
        break;
      case 0x1f:
        uVar17 = *puVar20;
LAB_00149f04:
        *puVar20 = -uVar17;
        goto LAB_00149968;
      case 0x20:
        *puVar20 = ~*puVar20;
        goto LAB_00149968;
      case 0x21:
        uVar17 = puVar20[-1] | *puVar20;
        break;
      case 0x22:
        uVar17 = puVar20[-1] + *puVar20;
        break;
      case 0x23:
        lVar11 = FUN_0014971c(&local_68,pbVar6);
        *puVar20 = *puVar20 + lVar11;
        goto LAB_00149968;
      case 0x24:
        uVar17 = puVar20[-1] << (*puVar20 & 0x3f);
        break;
      case 0x25:
        uVar17 = puVar20[-1] >> (*puVar20 & 0x3f);
        break;
      case 0x26:
        uVar17 = (long)puVar20[-1] >> (*puVar20 & 0x3f);
        break;
      case 0x27:
        uVar17 = puVar20[-1] ^ *puVar20;
        break;
      case 0x28:
        puVar15 = puVar20 + -1;
        uVar17 = *puVar20;
        local_68 = pbVar19 + 3;
        puVar20 = puVar15;
        if (uVar17 != 0) {
          local_68 = pbVar19 + 3 + *(short *)(pbVar19 + 1);
        }
        goto LAB_00149968;
      case 0x29:
        uVar17 = (ulong)(puVar20[-1] == *puVar20);
        break;
      case 0x2a:
        uVar17 = (ulong)(*puVar20 <= puVar20[-1]);
        break;
      case 0x2b:
        uVar17 = (ulong)(*puVar20 < puVar20[-1]);
        break;
      case 0x2c:
        uVar17 = (ulong)(puVar20[-1] <= *puVar20);
        break;
      case 0x2d:
        uVar17 = (ulong)(puVar20[-1] < *puVar20);
        break;
      case 0x2e:
        uVar17 = (ulong)(puVar20[-1] != *puVar20);
        break;
      case 0x2f:
        local_68 = pbVar19 + (long)*(short *)(pbVar19 + 1) + 3;
        goto LAB_00149968;
      default:
        uVar17 = (ulong)(uVar16 - 0x30);
        goto LAB_00149964;
      case 0x50:
      case 0x51:
      case 0x52:
      case 0x53:
      case 0x54:
      case 0x55:
      case 0x56:
      case 0x57:
      case 0x58:
      case 0x59:
      case 0x5a:
      case 0x5b:
      case 0x5c:
      case 0x5d:
      case 0x5e:
      case 0x5f:
      case 0x60:
      case 0x61:
      case 0x62:
      case 99:
      case 100:
      case 0x65:
      case 0x66:
      case 0x67:
      case 0x68:
      case 0x69:
      case 0x6a:
      case 0x6b:
      case 0x6c:
      case 0x6d:
      case 0x6e:
      case 0x6f:
        if (((uVar16 != 0x6f) && (puVar15 = puVar1, bVar8 != 0x6e)) &&
           (puVar15 = puVar2, bVar8 != 0x6d)) {
          puVar15 = (ulong *)(param_3 + (ulong)(uVar16 - 0x50) * 8);
        }
        goto LAB_00149960;
      case 0x70:
      case 0x71:
      case 0x72:
      case 0x73:
      case 0x74:
      case 0x75:
      case 0x76:
      case 0x77:
      case 0x78:
      case 0x79:
      case 0x7a:
      case 0x7b:
      case 0x7c:
      case 0x7d:
      case 0x7e:
      case 0x7f:
      case 0x80:
      case 0x81:
      case 0x82:
      case 0x83:
      case 0x84:
      case 0x85:
      case 0x86:
      case 0x87:
      case 0x88:
      case 0x89:
      case 0x8a:
      case 0x8b:
      case 0x8c:
      case 0x8d:
      case 0x8e:
      case 0x8f:
        uVar17 = 0;
        uVar12 = 0;
        pbVar19 = pbVar14;
        do {
          if (pbVar19 == pbVar6) {
            fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                    "truncated sleb128 expression");
            fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
            abort();
          }
          bVar7 = *pbVar19;
          pbVar14 = pbVar14 + 1;
          uVar13 = uVar17 & 0x3f;
          uVar17 = uVar17 + 7;
          uVar12 = ((ulong)bVar7 & 0x7f) << uVar13 | uVar12;
          pbVar19 = pbVar19 + 1;
        } while ((char)bVar7 < '\0');
        local_68 = pbVar14;
        uVar13 = -1L << (uVar17 & 0x3f);
        if (0x38 < (int)uVar17 - 7U || bVar7 < 0x40) {
          uVar13 = 0;
        }
        if (bVar8 < 0x8e) {
          if (((bVar8 != 0x6e) && (puVar15 = puVar5, bVar8 != 0x6f)) &&
             (puVar15 = puVar2, bVar8 != 0x8d)) goto LAB_00149aa0;
        }
        else if (bVar8 < 0x90) {
          puVar15 = puVar1;
          if ((bVar8 != 0x8e) && (puVar15 = puVar4, uVar16 != 0x8f)) goto LAB_00149aa0;
        }
        else {
          puVar15 = puVar5;
          if ((bVar8 != 0x90) && (puVar15 = puVar3, bVar8 != 0x92)) {
LAB_00149aa0:
            if (0x1c < uVar10 - 0x70) {
              fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getRegister",
                      "unsupported arm64 register");
              fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
              abort();
            }
            puVar15 = (ulong *)(param_3 + (ulong)(uVar10 - 0x70) * 8);
          }
        }
        uVar17 = *puVar15 + (uVar12 | uVar13);
        goto LAB_00149964;
      case 0x90:
        uVar17 = FUN_0014971c(&local_68,pbVar6);
        puVar9 = PTR___sF_00153af0;
        uVar10 = (uint)uVar17;
        if ((int)uVar10 < 0x1e) {
          if (((uVar10 != 0xfffffffe) && (puVar15 = puVar5, uVar10 != 0xffffffff)) &&
             (puVar15 = puVar2, uVar10 != 0x1d)) goto LAB_0014a004;
        }
        else if ((int)uVar10 < 0x20) {
          puVar15 = puVar1;
          if ((uVar10 != 0x1e) && (puVar15 = puVar4, uVar10 != 0x1f)) goto LAB_0014a004;
        }
        else {
          puVar15 = puVar5;
          if ((uVar10 != 0x20) && (puVar15 = puVar3, uVar10 != 0x22)) {
LAB_0014a004:
            if (0x1c < uVar10) {
              fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getRegister",
                      "unsupported arm64 register");
              fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
              abort();
            }
            puVar15 = (ulong *)(param_3 + (uVar17 & 0x1f) * 8);
          }
        }
LAB_00149960:
        uVar17 = *puVar15;
        goto LAB_00149964;
      case 0x91:
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","evaluateExpression",
                "DW_OP_fbreg not implemented");
        fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      case 0x92:
        uVar12 = FUN_0014971c(&local_68,pbVar6);
        puVar9 = PTR___sF_00153af0;
        uVar17 = 0;
        uVar13 = 0;
        pbVar19 = local_68;
        pbVar14 = local_68;
        do {
          if (pbVar14 == pbVar6) {
            fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getSLEB128",
                    "truncated sleb128 expression");
            fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
            abort();
          }
          bVar8 = *pbVar14;
          pbVar19 = pbVar19 + 1;
          uVar18 = uVar17 & 0x3f;
          uVar17 = uVar17 + 7;
          uVar13 = ((ulong)bVar8 & 0x7f) << uVar18 | uVar13;
          pbVar14 = pbVar14 + 1;
        } while ((char)bVar8 < '\0');
        local_68 = pbVar19;
        uVar18 = -1L << (uVar17 & 0x3f);
        if (0x38 < (int)uVar17 - 7U || bVar8 < 0x40) {
          uVar18 = 0;
        }
        uVar10 = (uint)uVar12;
        if ((int)uVar10 < 0x1e) {
          if (((uVar10 != 0xfffffffe) && (puVar15 = puVar5, uVar10 != 0xffffffff)) &&
             (puVar15 = puVar2, uVar10 != 0x1d)) goto LAB_0014a030;
        }
        else if ((int)uVar10 < 0x20) {
          puVar15 = puVar1;
          if ((uVar10 != 0x1e) && (puVar15 = puVar4, uVar10 != 0x1f)) goto LAB_0014a030;
        }
        else {
          puVar15 = puVar5;
          if ((uVar10 != 0x20) && (puVar15 = puVar3, uVar10 != 0x22)) {
LAB_0014a030:
            if (0x1c < uVar10) {
              fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getRegister",
                      "unsupported arm64 register");
              fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
              abort();
            }
            puVar15 = (ulong *)(param_3 + (uVar12 & 0x1f) * 8);
          }
        }
        uVar17 = *puVar15 + (uVar13 | uVar18);
        goto LAB_00149964;
      case 0x93:
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","evaluateExpression",
                "DW_OP_piece not implemented");
        fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      case 0x94:
        local_68 = pbVar19 + 2;
        puVar15 = (ulong *)*puVar20;
        bVar8 = pbVar19[1];
        if (bVar8 < 4) {
          if (bVar8 == 1) {
            *puVar20 = (ulong)(byte)*puVar15;
          }
          else {
            if (bVar8 != 2) goto LAB_0014a20c;
            *puVar20 = (ulong)(ushort)*puVar15;
          }
        }
        else {
          if (bVar8 != 4) {
            if (bVar8 != 8) {
LAB_0014a20c:
              fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n",
                      "evaluateExpression","DW_OP_deref_size with bad size");
              fflush((FILE *)(puVar9 + 0x130));
                    /* WARNING: Subroutine does not return */
              abort();
            }
            goto LAB_00149d5c;
          }
          *puVar20 = (ulong)(uint)*puVar15;
        }
        goto LAB_00149968;
      }
      puVar20[-1] = uVar17;
      puVar20 = puVar20 + -1;
LAB_00149968:
      pbVar19 = local_68;
    } while (local_68 < pbVar6);
    param_4 = *puVar20;
  }
  return param_4;
}



/* 0014a2a8 FUN_0014a2a8 */

undefined8 FUN_0014a2a8(long param_1,ulong param_2,long *param_3,uint param_4)

{
  bool bVar1;
  undefined *__src;
  ulong uVar2;
  undefined *__dest;
  long *plVar3;
  size_t __n;
  long lVar4;
  byte bVar5;
  undefined1 auStack_6e8 [32];
  undefined8 local_6c8;
  long local_6b0;
  undefined4 uStack_6a8;
  long local_698;
  long local_690;
  undefined8 uStack_688;
  undefined1 auStack_680 [16];
  uint local_670;
  
  if (((param_4 == 0) ||
      (uVar2 = FUN_0014a7cc(*(undefined8 *)(param_1 + 8),param_2,param_3[2],param_3[3],
                            param_3[2] + (ulong)param_4,&local_6b0,auStack_6e8), (uVar2 & 1) == 0))
     && ((param_3[4] == 0 ||
         (uVar2 = FUN_0014a994(*(undefined8 *)(param_1 + 8),param_2,param_3[4],(int)param_3[5],
                               &local_6b0,auStack_6e8), (uVar2 & 1) == 0)))) {
    lVar4 = *param_3;
    pthread_rwlock_rdlock((pthread_rwlock_t *)&DAT_00158854);
    if (PTR_DAT_00158380 < PTR_DAT_00158388) {
      plVar3 = (long *)PTR_DAT_00158380;
      if (lVar4 == -1) {
        do {
          if (((ulong)plVar3[1] <= param_2) && (param_2 < (ulong)plVar3[2])) goto LAB_0014a3b0;
          plVar3 = plVar3 + 4;
        } while (plVar3 < PTR_DAT_00158388);
      }
      else {
        do {
          if (((*plVar3 == lVar4) && ((ulong)plVar3[1] <= param_2)) && (param_2 < (ulong)plVar3[2]))
          goto LAB_0014a3b0;
          plVar3 = plVar3 + 4;
        } while (plVar3 < PTR_DAT_00158388);
      }
    }
    pthread_rwlock_unlock((pthread_rwlock_t *)&DAT_00158854);
    goto LAB_0014a3f8;
  }
LAB_0014a418:
  bVar5 = 1;
LAB_0014a41c:
  lVar4 = *param_3;
  memset(auStack_680,0,0x618);
  uVar2 = FUN_001484d4(*(undefined8 *)(param_1 + 8),&local_6b0,auStack_6e8,param_2,4,auStack_680);
  if ((uVar2 & 1) == 0) {
    return 0;
  }
  *(undefined8 *)(param_1 + 0x230) = uStack_688;
  *(long *)(param_1 + 0x228) = local_690;
  *(undefined8 *)(param_1 + 0x238) = local_6c8;
  bVar1 = (bool)(bVar5 ^ 1);
  *(ulong *)(param_1 + 0x240) = (ulong)local_670;
  *(undefined4 *)(param_1 + 0x250) = 0x3000000;
  *(long *)(param_1 + 0x220) = local_698;
  *(undefined8 *)(param_1 + 0x248) = 0;
  *(undefined4 *)(param_1 + 0x254) = uStack_6a8;
  if (param_4 != 0) {
    bVar1 = true;
  }
  *(long *)(param_1 + 600) = local_6b0;
  *(long *)(param_1 + 0x260) = lVar4;
  if (bVar1) {
    return 1;
  }
  if (param_3[4] != 0) {
    return 1;
  }
  lVar4 = *param_3;
  pthread_rwlock_wrlock((pthread_rwlock_t *)&DAT_00158854);
  __src = PTR_DAT_00158380;
  if (DAT_00158390 <= PTR_DAT_00158388) {
    __n = (long)DAT_00158390 - (long)PTR_DAT_00158380;
    __dest = malloc(__n * 4);
    memcpy(__dest,__src,__n);
    if ((undefined8 *)__src != &DAT_00158890) {
      free(__src);
    }
    DAT_00158390 = __dest + ((long)__n >> 3) * 0x20;
    PTR_DAT_00158388 = __dest + __n;
    PTR_DAT_00158380 = __dest;
  }
  *(long *)PTR_DAT_00158388 = lVar4;
  *(long *)((long)PTR_DAT_00158388 + 8) = local_698;
  *(long *)((long)PTR_DAT_00158388 + 0x18) = local_6b0;
  *(long *)((long)PTR_DAT_00158388 + 0x10) = local_690;
  PTR_DAT_00158388 = (undefined *)((long)PTR_DAT_00158388 + 0x20);
  pthread_rwlock_unlock((pthread_rwlock_t *)&DAT_00158854);
  return 1;
LAB_0014a3b0:
  lVar4 = plVar3[3];
  pthread_rwlock_unlock((pthread_rwlock_t *)&DAT_00158854);
  if ((lVar4 != 0) &&
     (uVar2 = FUN_0014a7cc(*(undefined8 *)(param_1 + 8),param_2,param_3[2],param_3[3],lVar4,
                           &local_6b0,auStack_6e8), (uVar2 & 1) != 0)) {
    bVar5 = 0;
    goto LAB_0014a41c;
  }
LAB_0014a3f8:
  uVar2 = FUN_0014a7cc(*(undefined8 *)(param_1 + 8),param_2,param_3[2],param_3[3],0,&local_6b0,
                       auStack_6e8);
  if ((uVar2 & 1) == 0) {
    return 0;
  }
  goto LAB_0014a418;
}



/* 0014a6ac FUN_0014a6ac */

undefined8 FUN_0014a6ac(undefined8 param_1,byte *param_2,byte *param_3,undefined8 *param_4)

{
  byte bVar1;
  byte bVar2;
  undefined *puVar3;
  undefined8 uVar4;
  byte *local_28;
  
  puVar3 = PTR___sF_00153af0;
  if ((ulong)((long)param_3 - (long)param_2) < 4) {
    if (param_3 == param_2) {
      return 0;
    }
    fprintf((FILE *)(PTR___sF_00153af0 + 0x130),
            "libunwind: unsupported .eh_frame_hdr at %lx: need at least 4 bytes of data but only got %zd\n"
            ,(ulong)param_2,(long)param_3 - (long)param_2);
  }
  else {
    if (*param_2 == 1) {
      local_28 = param_2 + 4;
      bVar1 = param_2[2];
      bVar2 = param_2[1];
      *(byte *)(param_4 + 3) = param_2[3];
      uVar4 = FUN_00149390(param_1,&local_28,param_3,bVar2,param_2);
      *param_4 = uVar4;
      if (bVar1 == 0xff) {
        uVar4 = 0;
      }
      else {
        uVar4 = FUN_00149390(param_1,&local_28,param_3,bVar1,param_2);
      }
      param_4[1] = uVar4;
      param_4[2] = local_28;
      return 1;
    }
    fprintf((FILE *)(PTR___sF_00153af0 + 0x130),
            "libunwind: unsupported .eh_frame_hdr version: %u at %lx\n",(uint)*param_2,
            (ulong)param_2);
  }
  fflush((FILE *)(puVar3 + 0x130));
  return 0;
}



/* 0014a7cc FUN_0014a7cc */

undefined8
FUN_0014a7cc(undefined8 param_1,ulong param_2,uint *param_3,long param_4,uint *param_5,
            undefined8 *param_6,long param_7)

{
  uint *puVar1;
  byte bVar2;
  uint *puVar3;
  long lVar4;
  long lVar5;
  undefined8 uVar6;
  uint *puVar7;
  ulong uVar8;
  uint *puVar9;
  uint *local_68;
  
  puVar9 = (uint *)(param_4 + (long)param_3);
  puVar1 = param_3;
  if (param_5 != (uint *)0x0) {
    puVar1 = param_5;
  }
  if (param_4 == -1) {
    puVar9 = (uint *)0xffffffffffffffff;
  }
  while( true ) {
    puVar3 = puVar1;
    if (puVar9 <= puVar3) {
      return 0;
    }
    local_68 = puVar3 + 1;
    uVar8 = (ulong)*puVar3;
    if (*puVar3 == 0xffffffff) {
      uVar8 = *(ulong *)(puVar3 + 1);
      local_68 = puVar3 + 3;
    }
    if (uVar8 == 0) break;
    puVar1 = (uint *)((long)local_68 + uVar8);
    if ((((*local_68 != 0) &&
         (puVar7 = (uint *)((long)local_68 - (ulong)*local_68), param_3 <= puVar7)) &&
        (puVar7 < puVar9)) && (lVar4 = FUN_00147640(param_1,puVar7,param_7), lVar4 == 0)) {
      local_68 = local_68 + 1;
      uVar8 = FUN_00149390(param_1,&local_68,puVar1,*(undefined1 *)(param_7 + 0x18),0);
      lVar4 = FUN_00149390(param_1,&local_68,puVar1,*(byte *)(param_7 + 0x18) & 0xf,0);
      if ((uVar8 < param_2) && (param_2 <= lVar4 + uVar8)) {
        bVar2 = *(byte *)(param_7 + 0x31);
        param_6[5] = 0;
        if ((bVar2 & 1) == 0) {
          puVar9 = local_68;
        }
        else {
          lVar5 = FUN_0014971c(&local_68,puVar1);
          puVar7 = local_68;
          puVar9 = (uint *)((long)local_68 + lVar5);
          if ((*(byte *)(param_7 + 0x19) != 0xff) &&
             (lVar5 = FUN_00149390(param_1,&local_68,puVar1,*(byte *)(param_7 + 0x19) & 0xf,0),
             lVar5 != 0)) {
            local_68 = puVar7;
            uVar6 = FUN_00149390(param_1,&local_68,puVar1,*(undefined1 *)(param_7 + 0x19),0);
            param_6[5] = uVar6;
          }
        }
        param_6[2] = puVar9;
        param_6[3] = uVar8;
        *param_6 = puVar3;
        param_6[1] = (long)puVar1 - (long)puVar3;
        param_6[4] = lVar4 + uVar8;
        return 1;
      }
    }
  }
  return 0;
}



/* 0014a994 FUN_0014a994 */

undefined8
FUN_0014a994(undefined8 param_1,ulong param_2,long param_3,ulong param_4,long param_5,
            undefined8 param_6)

{
  ulong uVar1;
  long lVar2;
  undefined8 uVar3;
  long lVar4;
  ulong uVar5;
  ulong uVar6;
  long lVar7;
  long lVar8;
  long local_88;
  undefined1 auStack_80 [8];
  ulong local_78;
  long local_70;
  undefined1 local_68;
  
  lVar4 = param_3 + (param_4 & 0xffffffff);
  uVar1 = FUN_0014a6ac(param_1,param_3,lVar4,auStack_80);
  if (((uVar1 & 1) != 0) && (local_78 != 0)) {
    lVar2 = FUN_0014aafc(local_68);
    lVar7 = 0;
    do {
      if (local_78 < 2) {
        lVar8 = lVar7 * lVar2;
        break;
      }
      uVar6 = local_78 >> 1;
      lVar8 = (uVar6 + lVar7) * lVar2;
      local_88 = local_70 + lVar8;
      uVar1 = FUN_00149390(param_1,&local_88,lVar4,local_68,param_3);
      uVar5 = local_78 - uVar6;
      local_78 = uVar6;
      if (uVar1 < param_2) {
        local_78 = uVar5;
        lVar7 = uVar6 + lVar7;
      }
    } while (uVar1 != param_2);
    local_88 = local_70 + lVar8;
    FUN_00149390(param_1,&local_88,lVar4,local_68,param_3);
    uVar3 = FUN_00149390(param_1,&local_88,lVar4,local_68,param_3);
    lVar4 = FUN_001474b0(param_1,uVar3,param_5,param_6,0);
    if (((lVar4 == 0) && (*(ulong *)(param_5 + 0x18) <= param_2)) &&
       (param_2 < *(ulong *)(param_5 + 0x20))) {
      return 1;
    }
  }
  return 0;
}



/* 0014aafc FUN_0014aafc */

undefined8 FUN_0014aafc(uint param_1)

{
  undefined *puVar1;
  
  puVar1 = PTR___sF_00153af0;
  param_1 = param_1 & 0xf;
  if (param_1 < 9) {
    if (param_1 < 3) {
      if (param_1 == 2) {
        return 4;
      }
      if (param_1 == 1) {
LAB_0014abc4:
        fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getTableEntrySize",
                "Can\'t binary search on variable length encoded data.");
        fflush((FILE *)(puVar1 + 0x130));
                    /* WARNING: Subroutine does not return */
        abort();
      }
    }
    else {
      if (param_1 == 3) {
        return 8;
      }
      if (param_1 == 4) {
        return 0x10;
      }
    }
  }
  else if (param_1 < 0xb) {
    if (param_1 == 10) {
      return 4;
    }
    if (param_1 == 9) goto LAB_0014abc4;
  }
  else {
    if (param_1 == 0xc) {
      return 0x10;
    }
    if (param_1 == 0xb) {
      return 8;
    }
  }
  fprintf((FILE *)(PTR___sF_00153af0 + 0x130),"libunwind: %s - %s\n","getTableEntrySize",
          "Unknown DWARF encoding for search table.");
  fflush((FILE *)(puVar1 + 0x130));
                    /* WARNING: Subroutine does not return */
  abort();
}



/* 0014abf8 FUN_0014abf8 */

char * FUN_0014abf8(int param_1)

{
  if (param_1 + 2U < 0x62) {
    return &DAT_00116d14 + *(int *)(&DAT_00116d14 + (ulong)(param_1 + 2U) * 4);
  }
  return "unknown register";
}



/* 0014ac28 FUN_0014ac28 */

undefined8 FUN_0014ac28(undefined8 *param_1)

{
  return *param_1;
}



/* 0014acb8 FUN_0014acb8 */

undefined8
FUN_0014acb8(undefined8 param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4,
            undefined8 param_5,undefined8 param_6,undefined8 param_7,undefined8 param_8,
            undefined8 param_9,long param_10,undefined8 param_11,undefined8 param_12,
            undefined8 param_13,undefined8 param_14,undefined8 param_15,undefined8 param_16,
            undefined8 param_17)

{
  undefined8 in_x9;
  undefined8 in_x10;
  undefined8 in_x11;
  undefined8 in_x12;
  undefined8 in_x13;
  undefined8 in_x14;
  undefined8 in_x15;
  undefined8 in_x16;
  undefined8 in_x17;
  undefined8 in_x18;
  undefined8 unaff_x19;
  undefined8 unaff_x20;
  undefined8 unaff_x21;
  undefined8 unaff_x22;
  undefined8 unaff_x23;
  undefined8 unaff_x24;
  undefined8 unaff_x25;
  undefined8 unaff_x26;
  undefined8 unaff_x27;
  undefined8 unaff_x28;
  undefined8 unaff_x29;
  undefined8 unaff_x30;
  undefined8 unaff_d8;
  undefined8 unaff_d9;
  undefined8 unaff_d10;
  undefined8 unaff_d11;
  undefined8 unaff_d12;
  undefined8 unaff_d13;
  undefined8 unaff_d14;
  undefined8 unaff_d15;
  undefined8 in_d16;
  undefined8 in_d17;
  undefined8 in_d18;
  undefined8 in_d19;
  undefined8 in_d20;
  undefined8 in_d21;
  undefined8 in_d22;
  undefined8 in_d23;
  undefined8 in_d24;
  undefined8 in_d25;
  undefined8 in_d26;
  undefined8 in_d27;
  undefined8 in_d28;
  undefined8 in_d29;
  undefined8 in_d30;
  undefined8 in_d31;
  
  *(long *)param_10 = param_10;
  *(undefined8 *)(param_10 + 8) = param_11;
  *(undefined8 *)(param_10 + 0x10) = param_12;
  *(undefined8 *)(param_10 + 0x18) = param_13;
  *(undefined8 *)(param_10 + 0x20) = param_14;
  *(undefined8 *)(param_10 + 0x28) = param_15;
  *(undefined8 *)(param_10 + 0x30) = param_16;
  *(undefined8 *)(param_10 + 0x38) = param_17;
  *(undefined8 *)(param_10 + 0x40) = param_1;
  *(undefined8 *)(param_10 + 0x48) = in_x9;
  *(undefined8 *)(param_10 + 0x50) = in_x10;
  *(undefined8 *)(param_10 + 0x58) = in_x11;
  *(undefined8 *)(param_10 + 0x60) = in_x12;
  *(undefined8 *)(param_10 + 0x68) = in_x13;
  *(undefined8 *)(param_10 + 0x70) = in_x14;
  *(undefined8 *)(param_10 + 0x78) = in_x15;
  *(undefined8 *)(param_10 + 0x80) = in_x16;
  *(undefined8 *)(param_10 + 0x88) = in_x17;
  *(undefined8 *)(param_10 + 0x90) = in_x18;
  *(undefined8 *)(param_10 + 0x98) = unaff_x19;
  *(undefined8 *)(param_10 + 0xa0) = unaff_x20;
  *(undefined8 *)(param_10 + 0xa8) = unaff_x21;
  *(undefined8 *)(param_10 + 0xb0) = unaff_x22;
  *(undefined8 *)(param_10 + 0xb8) = unaff_x23;
  *(undefined8 *)(param_10 + 0xc0) = unaff_x24;
  *(undefined8 *)(param_10 + 200) = unaff_x25;
  *(undefined8 *)(param_10 + 0xd0) = unaff_x26;
  *(undefined8 *)(param_10 + 0xd8) = unaff_x27;
  *(undefined8 *)(param_10 + 0xe0) = unaff_x28;
  *(undefined8 *)(param_10 + 0xe8) = unaff_x29;
  *(undefined8 *)(param_10 + 0xf0) = unaff_x30;
  *(BADSPACEBASE **)(param_10 + 0xf8) = register0x00000008;
  *(undefined8 *)(param_10 + 0x100) = unaff_x30;
  *(undefined8 *)(param_10 + 0x110) = param_2;
  *(undefined8 *)(param_10 + 0x118) = param_3;
  *(undefined8 *)(param_10 + 0x120) = param_4;
  *(undefined8 *)(param_10 + 0x128) = param_5;
  *(undefined8 *)(param_10 + 0x130) = param_6;
  *(undefined8 *)(param_10 + 0x138) = param_7;
  *(undefined8 *)(param_10 + 0x140) = param_8;
  *(undefined8 *)(param_10 + 0x148) = param_9;
  *(undefined8 *)(param_10 + 0x150) = unaff_d8;
  *(undefined8 *)(param_10 + 0x158) = unaff_d9;
  *(undefined8 *)(param_10 + 0x160) = unaff_d10;
  *(undefined8 *)(param_10 + 0x168) = unaff_d11;
  *(undefined8 *)(param_10 + 0x170) = unaff_d12;
  *(undefined8 *)(param_10 + 0x178) = unaff_d13;
  *(undefined8 *)(param_10 + 0x180) = unaff_d14;
  *(undefined8 *)(param_10 + 0x188) = unaff_d15;
  *(undefined8 *)(param_10 + 400) = in_d16;
  *(undefined8 *)(param_10 + 0x198) = in_d17;
  *(undefined8 *)(param_10 + 0x1a0) = in_d18;
  *(undefined8 *)(param_10 + 0x1a8) = in_d19;
  *(undefined8 *)(param_10 + 0x1b0) = in_d20;
  *(undefined8 *)(param_10 + 0x1b8) = in_d21;
  *(undefined8 *)(param_10 + 0x1c0) = in_d22;
  *(undefined8 *)(param_10 + 0x1c8) = in_d23;
  *(undefined8 *)(param_10 + 0x1d0) = in_d24;
  *(undefined8 *)(param_10 + 0x1d8) = in_d25;
  *(undefined8 *)(param_10 + 0x1e0) = in_d26;
  *(undefined8 *)(param_10 + 0x1e8) = in_d27;
  *(undefined8 *)(param_10 + 0x1f0) = in_d28;
  *(undefined8 *)(param_10 + 0x1f8) = in_d29;
  *(undefined8 *)(param_10 + 0x200) = in_d30;
  *(undefined8 *)(param_10 + 0x208) = in_d31;
  return 0;
}



/* 0014af34 operator.new */

/* operator new(unsigned long) */

void * operator_new(ulong param_1)

{
  void *pvVar1;
  code *pcVar2;
  bad_alloc *this;
  
  if (param_1 < 2) {
    param_1 = 1;
  }
  while( true ) {
    pvVar1 = malloc(param_1);
    if (pvVar1 != (void *)0x0) {
      return pvVar1;
    }
    pcVar2 = (code *)std::get_new_handler();
    if (pcVar2 == (code *)0x0) break;
    (*pcVar2)();
  }
  this = (bad_alloc *)__cxa_allocate_exception(8);
  std::bad_alloc::bad_alloc(this);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(this,PTR_typeinfo_00153ac8,PTR__bad_array_new_length_00153b68);
}



/* 0014afa0 operator.new[] */

/* operator new[](unsigned long) */

void * operator_new__(ulong param_1)

{
  void *pvVar1;
  
  pvVar1 = operator_new(param_1);
  return pvVar1;
}



/* 0014afa8 operator.new */

/* operator new(unsigned long, std::align_val_t) */

void * operator_new(size_t param_1,size_t param_2)

{
  code *pcVar1;
  bad_alloc *this;
  void *local_28;
  
  if (param_1 < 2) {
    param_1 = 1;
  }
  if (param_2 < 9) {
    param_2 = 8;
  }
  while( true ) {
    local_28 = (void *)0x0;
    posix_memalign(&local_28,param_2,param_1);
    if (local_28 != (void *)0x0) {
      return local_28;
    }
    pcVar1 = (code *)std::get_new_handler();
    if (pcVar1 == (code *)0x0) break;
    (*pcVar1)();
  }
  this = (bad_alloc *)__cxa_allocate_exception(8);
  std::bad_alloc::bad_alloc(this);
                    /* WARNING: Subroutine does not return */
  __cxa_throw(this,PTR_typeinfo_00153ac8,PTR__bad_array_new_length_00153b68);
}



/* 0014b038 operator.new[] */

/* operator new[](unsigned long, std::align_val_t) */

void * operator_new__(void)

{
  void *pvVar1;
  
  pvVar1 = operator_new();
  return pvVar1;
}



/* 0014b040 FUN_0014b040 */

void FUN_0014b040(void)

{
  (*(code *)PTR_00153be8)();
  return;
}


