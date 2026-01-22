.class public final enum Ly5/a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ly5/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum ENTITY_EXTRACTION:Ly5/a;

.field public static final enum IMAGE_CAPTIONING:Ly5/a;

.field public static final enum TOXICITY_DETECTION:Ly5/a;

.field public static final enum TRANSLATE:Ly5/a;

.field public static final enum zza:Ly5/a;

.field public static final enum zzb:Ly5/a;

.field private static final synthetic zzc:[Ly5/a;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, Ly5/a;

    const-string v1, "FACE_DETECTION"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ly5/a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ly5/a;->zza:Ly5/a;

    new-instance v1, Ly5/a;

    const-string v3, "SMART_REPLY"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Ly5/a;-><init>(Ljava/lang/String;I)V

    sput-object v1, Ly5/a;->zzb:Ly5/a;

    new-instance v3, Ly5/a;

    const-string v5, "TRANSLATE"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6}, Ly5/a;-><init>(Ljava/lang/String;I)V

    sput-object v3, Ly5/a;->TRANSLATE:Ly5/a;

    new-instance v5, Ly5/a;

    const-string v7, "ENTITY_EXTRACTION"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8}, Ly5/a;-><init>(Ljava/lang/String;I)V

    sput-object v5, Ly5/a;->ENTITY_EXTRACTION:Ly5/a;

    new-instance v7, Ly5/a;

    const-string v9, "TOXICITY_DETECTION"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10}, Ly5/a;-><init>(Ljava/lang/String;I)V

    sput-object v7, Ly5/a;->TOXICITY_DETECTION:Ly5/a;

    new-instance v9, Ly5/a;

    const-string v11, "IMAGE_CAPTIONING"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12}, Ly5/a;-><init>(Ljava/lang/String;I)V

    sput-object v9, Ly5/a;->IMAGE_CAPTIONING:Ly5/a;

    const/4 v11, 0x6

    new-array v11, v11, [Ly5/a;

    aput-object v0, v11, v2

    aput-object v1, v11, v4

    aput-object v3, v11, v6

    aput-object v5, v11, v8

    aput-object v7, v11, v10

    aput-object v9, v11, v12

    sput-object v11, Ly5/a;->zzc:[Ly5/a;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static values()[Ly5/a;
    .locals 1

    sget-object v0, Ly5/a;->zzc:[Ly5/a;

    invoke-virtual {v0}, [Ly5/a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ly5/a;

    return-object v0
.end method
