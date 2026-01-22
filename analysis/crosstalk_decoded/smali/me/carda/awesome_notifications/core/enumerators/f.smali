.class public final enum Lme/carda/awesome_notifications/core/enumerators/f;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lme/carda/awesome_notifications/core/enumerators/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lme/carda/awesome_notifications/core/enumerators/f;",
        ">;",
        "Lme/carda/awesome_notifications/core/enumerators/q;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lme/carda/awesome_notifications/core/enumerators/f;

.field public static final enum Asc:Lme/carda/awesome_notifications/core/enumerators/f;

.field public static final enum Desc:Lme/carda/awesome_notifications/core/enumerators/f;

.field static valueList:[Lme/carda/awesome_notifications/core/enumerators/f;


# instance fields
.field private final safeName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lme/carda/awesome_notifications/core/enumerators/f;

    const-string v1, "Asc"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, Lme/carda/awesome_notifications/core/enumerators/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/f;->Asc:Lme/carda/awesome_notifications/core/enumerators/f;

    new-instance v1, Lme/carda/awesome_notifications/core/enumerators/f;

    const-string v3, "Desc"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v3}, Lme/carda/awesome_notifications/core/enumerators/f;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lme/carda/awesome_notifications/core/enumerators/f;->Desc:Lme/carda/awesome_notifications/core/enumerators/f;

    const/4 v3, 0x2

    new-array v3, v3, [Lme/carda/awesome_notifications/core/enumerators/f;

    aput-object v0, v3, v2

    aput-object v1, v3, v4

    sput-object v3, Lme/carda/awesome_notifications/core/enumerators/f;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/f;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/f;

    invoke-virtual {v0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/f;

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/f;->valueList:[Lme/carda/awesome_notifications/core/enumerators/f;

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

    sget-object p1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p3, p1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lme/carda/awesome_notifications/core/enumerators/f;->safeName:Ljava/lang/String;

    return-void
.end method

.method public static i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/f;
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
    const/16 v2, 0x61

    const/4 v3, 0x0

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/f;->Asc:Lme/carda/awesome_notifications/core/enumerators/f;

    return-object p0

    :cond_2
    const/16 v2, 0x64

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_3

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/f;->Desc:Lme/carda/awesome_notifications/core/enumerators/f;

    return-object p0

    :cond_3
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/f;
    .locals 1

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/f;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lme/carda/awesome_notifications/core/enumerators/f;

    return-object p0
.end method

.method public static values()[Lme/carda/awesome_notifications/core/enumerators/f;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/f;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/f;

    invoke-virtual {v0}, [Lme/carda/awesome_notifications/core/enumerators/f;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/f;

    return-object v0
.end method


# virtual methods
.method public g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/enumerators/f;->safeName:Ljava/lang/String;

    return-object v0
.end method
