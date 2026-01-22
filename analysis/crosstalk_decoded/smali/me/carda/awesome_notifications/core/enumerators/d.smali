.class public final enum Lme/carda/awesome_notifications/core/enumerators/d;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lme/carda/awesome_notifications/core/enumerators/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lme/carda/awesome_notifications/core/enumerators/d;",
        ">;",
        "Lme/carda/awesome_notifications/core/enumerators/q;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lme/carda/awesome_notifications/core/enumerators/d;

.field public static final enum deliverIntent:Lme/carda/awesome_notifications/core/enumerators/d;

.field public static final enum notStick:Lme/carda/awesome_notifications/core/enumerators/d;

.field public static final enum stick:Lme/carda/awesome_notifications/core/enumerators/d;

.field public static final enum stickCompatibility:Lme/carda/awesome_notifications/core/enumerators/d;

.field static valueList:[Lme/carda/awesome_notifications/core/enumerators/d;


# instance fields
.field private final safeName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lme/carda/awesome_notifications/core/enumerators/d;

    const-string v1, "stick"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, Lme/carda/awesome_notifications/core/enumerators/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/d;->stick:Lme/carda/awesome_notifications/core/enumerators/d;

    new-instance v1, Lme/carda/awesome_notifications/core/enumerators/d;

    const-string v3, "stickCompatibility"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v3}, Lme/carda/awesome_notifications/core/enumerators/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lme/carda/awesome_notifications/core/enumerators/d;->stickCompatibility:Lme/carda/awesome_notifications/core/enumerators/d;

    new-instance v3, Lme/carda/awesome_notifications/core/enumerators/d;

    const-string v5, "notStick"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v5}, Lme/carda/awesome_notifications/core/enumerators/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Lme/carda/awesome_notifications/core/enumerators/d;->notStick:Lme/carda/awesome_notifications/core/enumerators/d;

    new-instance v5, Lme/carda/awesome_notifications/core/enumerators/d;

    const-string v7, "deliverIntent"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v7}, Lme/carda/awesome_notifications/core/enumerators/d;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, Lme/carda/awesome_notifications/core/enumerators/d;->deliverIntent:Lme/carda/awesome_notifications/core/enumerators/d;

    const/4 v7, 0x4

    new-array v7, v7, [Lme/carda/awesome_notifications/core/enumerators/d;

    aput-object v0, v7, v2

    aput-object v1, v7, v4

    aput-object v3, v7, v6

    aput-object v5, v7, v8

    sput-object v7, Lme/carda/awesome_notifications/core/enumerators/d;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/d;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/d;

    invoke-virtual {v0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/d;

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/d;->valueList:[Lme/carda/awesome_notifications/core/enumerators/d;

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

    iput-object p3, p0, Lme/carda/awesome_notifications/core/enumerators/d;->safeName:Ljava/lang/String;

    return-void
.end method

.method public static i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/d;
    .locals 4

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    const/16 v2, 0x73

    const/4 v3, 0x0

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_3

    const/4 v0, 0x5

    const/16 v2, 0x63

    invoke-static {p0, v1, v0, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_2

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/d;->stickCompatibility:Lme/carda/awesome_notifications/core/enumerators/d;

    return-object p0

    :cond_2
    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/d;->stick:Lme/carda/awesome_notifications/core/enumerators/d;

    return-object p0

    :cond_3
    const/16 v2, 0x6e

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_4

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/d;->notStick:Lme/carda/awesome_notifications/core/enumerators/d;

    return-object p0

    :cond_4
    const/16 v2, 0x64

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_5

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/d;->deliverIntent:Lme/carda/awesome_notifications/core/enumerators/d;

    return-object p0

    :cond_5
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/d;
    .locals 1

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/d;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lme/carda/awesome_notifications/core/enumerators/d;

    return-object p0
.end method

.method public static values()[Lme/carda/awesome_notifications/core/enumerators/d;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/d;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/d;

    invoke-virtual {v0}, [Lme/carda/awesome_notifications/core/enumerators/d;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/d;

    return-object v0
.end method


# virtual methods
.method public g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/enumerators/d;->safeName:Ljava/lang/String;

    return-object v0
.end method

.method public k()I
    .locals 3

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/d$a;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    return v2

    :cond_0
    return v1

    :cond_1
    const/4 v0, 0x0

    return v0

    :cond_2
    return v1
.end method
