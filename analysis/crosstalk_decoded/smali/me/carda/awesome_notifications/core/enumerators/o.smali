.class public final enum Lme/carda/awesome_notifications/core/enumerators/o;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lme/carda/awesome_notifications/core/enumerators/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lme/carda/awesome_notifications/core/enumerators/o;",
        ">;",
        "Lme/carda/awesome_notifications/core/enumerators/q;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lme/carda/awesome_notifications/core/enumerators/o;

.field public static final enum CallKit:Lme/carda/awesome_notifications/core/enumerators/o;

.field public static final enum Firebase:Lme/carda/awesome_notifications/core/enumerators/o;

.field public static final enum ForegroundService:Lme/carda/awesome_notifications/core/enumerators/o;

.field public static final enum Local:Lme/carda/awesome_notifications/core/enumerators/o;

.field public static final enum OneSignal:Lme/carda/awesome_notifications/core/enumerators/o;

.field public static final enum Schedule:Lme/carda/awesome_notifications/core/enumerators/o;

.field static valueList:[Lme/carda/awesome_notifications/core/enumerators/o;


# instance fields
.field private final safeName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    new-instance v0, Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v1, "Local"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, Lme/carda/awesome_notifications/core/enumerators/o;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/o;->Local:Lme/carda/awesome_notifications/core/enumerators/o;

    new-instance v1, Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v3, "Schedule"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v3}, Lme/carda/awesome_notifications/core/enumerators/o;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lme/carda/awesome_notifications/core/enumerators/o;->Schedule:Lme/carda/awesome_notifications/core/enumerators/o;

    new-instance v3, Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v5, "ForegroundService"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v5}, Lme/carda/awesome_notifications/core/enumerators/o;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Lme/carda/awesome_notifications/core/enumerators/o;->ForegroundService:Lme/carda/awesome_notifications/core/enumerators/o;

    new-instance v5, Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v7, "Firebase"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v7}, Lme/carda/awesome_notifications/core/enumerators/o;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, Lme/carda/awesome_notifications/core/enumerators/o;->Firebase:Lme/carda/awesome_notifications/core/enumerators/o;

    new-instance v7, Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v9, "OneSignal"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10, v9}, Lme/carda/awesome_notifications/core/enumerators/o;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, Lme/carda/awesome_notifications/core/enumerators/o;->OneSignal:Lme/carda/awesome_notifications/core/enumerators/o;

    new-instance v9, Lme/carda/awesome_notifications/core/enumerators/o;

    const-string v11, "CallKit"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12, v11}, Lme/carda/awesome_notifications/core/enumerators/o;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v9, Lme/carda/awesome_notifications/core/enumerators/o;->CallKit:Lme/carda/awesome_notifications/core/enumerators/o;

    const/4 v11, 0x6

    new-array v11, v11, [Lme/carda/awesome_notifications/core/enumerators/o;

    aput-object v0, v11, v2

    aput-object v1, v11, v4

    aput-object v3, v11, v6

    aput-object v5, v11, v8

    aput-object v7, v11, v10

    aput-object v9, v11, v12

    sput-object v11, Lme/carda/awesome_notifications/core/enumerators/o;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/o;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-virtual {v0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/o;

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/o;->valueList:[Lme/carda/awesome_notifications/core/enumerators/o;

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

    iput-object p3, p0, Lme/carda/awesome_notifications/core/enumerators/o;->safeName:Ljava/lang/String;

    return-void
.end method

.method public static i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/o;
    .locals 5

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    const/16 v2, 0x6c

    const/4 v3, 0x0

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/o;->Local:Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p0

    :cond_2
    const/16 v2, 0x66

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    const/16 v4, 0x6f

    if-eqz v2, :cond_4

    const/4 v0, 0x1

    invoke-static {p0, v1, v0, v4}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_3

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/o;->ForegroundService:Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p0

    :cond_3
    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/o;->Firebase:Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p0

    :cond_4
    const/16 v2, 0x73

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_5

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/o;->Schedule:Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p0

    :cond_5
    const/16 v2, 0x63

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_6

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/o;->CallKit:Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p0

    :cond_6
    invoke-static {p0, v1, v3, v4}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_7

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/o;->OneSignal:Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p0

    :cond_7
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/o;
    .locals 1

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lme/carda/awesome_notifications/core/enumerators/o;

    return-object p0
.end method

.method public static values()[Lme/carda/awesome_notifications/core/enumerators/o;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/o;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/o;

    invoke-virtual {v0}, [Lme/carda/awesome_notifications/core/enumerators/o;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/o;

    return-object v0
.end method


# virtual methods
.method public g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/enumerators/o;->safeName:Ljava/lang/String;

    return-object v0
.end method
