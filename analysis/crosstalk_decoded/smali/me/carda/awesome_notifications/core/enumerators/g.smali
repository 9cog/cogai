.class public final enum Lme/carda/awesome_notifications/core/enumerators/g;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lme/carda/awesome_notifications/core/enumerators/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lme/carda/awesome_notifications/core/enumerators/g;",
        ">;",
        "Lme/carda/awesome_notifications/core/enumerators/q;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lme/carda/awesome_notifications/core/enumerators/g;

.field public static final enum Asset:Lme/carda/awesome_notifications/core/enumerators/g;

.field public static final enum File:Lme/carda/awesome_notifications/core/enumerators/g;

.field public static final enum Network:Lme/carda/awesome_notifications/core/enumerators/g;

.field public static final enum Resource:Lme/carda/awesome_notifications/core/enumerators/g;

.field public static final enum Unknown:Lme/carda/awesome_notifications/core/enumerators/g;

.field static valueList:[Lme/carda/awesome_notifications/core/enumerators/g;


# instance fields
.field private final safeName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, Lme/carda/awesome_notifications/core/enumerators/g;

    const-string v1, "Resource"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, Lme/carda/awesome_notifications/core/enumerators/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/g;->Resource:Lme/carda/awesome_notifications/core/enumerators/g;

    new-instance v1, Lme/carda/awesome_notifications/core/enumerators/g;

    const-string v3, "Asset"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v3}, Lme/carda/awesome_notifications/core/enumerators/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lme/carda/awesome_notifications/core/enumerators/g;->Asset:Lme/carda/awesome_notifications/core/enumerators/g;

    new-instance v3, Lme/carda/awesome_notifications/core/enumerators/g;

    const-string v5, "File"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v5}, Lme/carda/awesome_notifications/core/enumerators/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Lme/carda/awesome_notifications/core/enumerators/g;->File:Lme/carda/awesome_notifications/core/enumerators/g;

    new-instance v5, Lme/carda/awesome_notifications/core/enumerators/g;

    const-string v7, "Network"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v7}, Lme/carda/awesome_notifications/core/enumerators/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, Lme/carda/awesome_notifications/core/enumerators/g;->Network:Lme/carda/awesome_notifications/core/enumerators/g;

    new-instance v7, Lme/carda/awesome_notifications/core/enumerators/g;

    const-string v9, "Unknown"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10, v9}, Lme/carda/awesome_notifications/core/enumerators/g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, Lme/carda/awesome_notifications/core/enumerators/g;->Unknown:Lme/carda/awesome_notifications/core/enumerators/g;

    const/4 v9, 0x5

    new-array v9, v9, [Lme/carda/awesome_notifications/core/enumerators/g;

    aput-object v0, v9, v2

    aput-object v1, v9, v4

    aput-object v3, v9, v6

    aput-object v5, v9, v8

    aput-object v7, v9, v10

    sput-object v9, Lme/carda/awesome_notifications/core/enumerators/g;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/g;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/g;

    invoke-virtual {v0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/g;

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/g;->valueList:[Lme/carda/awesome_notifications/core/enumerators/g;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lme/carda/awesome_notifications/core/enumerators/g;->safeName:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/g;
    .locals 1

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/g;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lme/carda/awesome_notifications/core/enumerators/g;

    return-object p0
.end method

.method public static values()[Lme/carda/awesome_notifications/core/enumerators/g;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/g;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/g;

    invoke-virtual {v0}, [Lme/carda/awesome_notifications/core/enumerators/g;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/g;

    return-object v0
.end method


# virtual methods
.method public g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/enumerators/g;->safeName:Ljava/lang/String;

    return-object v0
.end method
