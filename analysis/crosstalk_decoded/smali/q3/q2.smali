.class public final enum Lq3/q2;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum zza:Lq3/q2;

.field public static final enum zzb:Lq3/q2;

.field public static final enum zzc:Lq3/q2;

.field private static final synthetic zzd:[Lq3/q2;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lq3/q2;

    const-string v1, "DEFAULT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lq3/q2;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lq3/q2;->zza:Lq3/q2;

    new-instance v1, Lq3/q2;

    const-string v3, "SIGNED"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lq3/q2;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lq3/q2;->zzb:Lq3/q2;

    new-instance v3, Lq3/q2;

    const-string v5, "FIXED"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Lq3/q2;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lq3/q2;->zzc:Lq3/q2;

    const/4 v5, 0x3

    new-array v5, v5, [Lq3/q2;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lq3/q2;->zzd:[Lq3/q2;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static values()[Lq3/q2;
    .locals 1

    sget-object v0, Lq3/q2;->zzd:[Lq3/q2;

    invoke-virtual {v0}, [Lq3/q2;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lq3/q2;

    return-object v0
.end method
