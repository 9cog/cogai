.class public final enum Lme/carda/awesome_notifications/core/enumerators/n;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lme/carda/awesome_notifications/core/enumerators/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lme/carda/awesome_notifications/core/enumerators/n;",
        ">;",
        "Lme/carda/awesome_notifications/core/enumerators/q;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lme/carda/awesome_notifications/core/enumerators/n;

.field public static final enum Private:Lme/carda/awesome_notifications/core/enumerators/n;

.field public static final enum Public:Lme/carda/awesome_notifications/core/enumerators/n;

.field public static final enum Secret:Lme/carda/awesome_notifications/core/enumerators/n;

.field static valueList:[Lme/carda/awesome_notifications/core/enumerators/n;


# instance fields
.field private final safeName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lme/carda/awesome_notifications/core/enumerators/n;

    const-string v1, "Secret"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, Lme/carda/awesome_notifications/core/enumerators/n;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/n;->Secret:Lme/carda/awesome_notifications/core/enumerators/n;

    new-instance v1, Lme/carda/awesome_notifications/core/enumerators/n;

    const-string v3, "Private"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v3}, Lme/carda/awesome_notifications/core/enumerators/n;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lme/carda/awesome_notifications/core/enumerators/n;->Private:Lme/carda/awesome_notifications/core/enumerators/n;

    new-instance v3, Lme/carda/awesome_notifications/core/enumerators/n;

    const-string v5, "Public"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v5}, Lme/carda/awesome_notifications/core/enumerators/n;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Lme/carda/awesome_notifications/core/enumerators/n;->Public:Lme/carda/awesome_notifications/core/enumerators/n;

    const/4 v5, 0x3

    new-array v5, v5, [Lme/carda/awesome_notifications/core/enumerators/n;

    aput-object v0, v5, v2

    aput-object v1, v5, v4

    aput-object v3, v5, v6

    sput-object v5, Lme/carda/awesome_notifications/core/enumerators/n;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/n;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/n;

    invoke-virtual {v0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/n;

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/n;->valueList:[Lme/carda/awesome_notifications/core/enumerators/n;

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

    iput-object p3, p0, Lme/carda/awesome_notifications/core/enumerators/n;->safeName:Ljava/lang/String;

    return-void
.end method

.method public static i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/n;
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
    const/4 v2, 0x0

    const/16 v3, 0x73

    invoke-static {p0, v1, v2, v3}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/n;->Secret:Lme/carda/awesome_notifications/core/enumerators/n;

    return-object p0

    :cond_2
    const/16 v2, 0x75

    const/4 v3, 0x1

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_3

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/n;->Public:Lme/carda/awesome_notifications/core/enumerators/n;

    return-object p0

    :cond_3
    const/16 v2, 0x72

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_4

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/n;->Private:Lme/carda/awesome_notifications/core/enumerators/n;

    return-object p0

    :cond_4
    return-object v0
.end method

.method public static k(Lme/carda/awesome_notifications/core/enumerators/n;)I
    .locals 2

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/n$a;->a:[I

    if-nez p0, :cond_0

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/n;->Private:Lme/carda/awesome_notifications/core/enumerators/n;

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    aget p0, v0, p0

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v1, 0x2

    if-eq p0, v1, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    return v0

    :cond_2
    const/4 p0, -0x1

    return p0
.end method

.method public static valueOf(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/n;
    .locals 1

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/n;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lme/carda/awesome_notifications/core/enumerators/n;

    return-object p0
.end method

.method public static values()[Lme/carda/awesome_notifications/core/enumerators/n;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/n;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/n;

    invoke-virtual {v0}, [Lme/carda/awesome_notifications/core/enumerators/n;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/n;

    return-object v0
.end method


# virtual methods
.method public g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/enumerators/n;->safeName:Ljava/lang/String;

    return-object v0
.end method
