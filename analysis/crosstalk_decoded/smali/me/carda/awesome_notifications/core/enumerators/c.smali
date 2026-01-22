.class public final enum Lme/carda/awesome_notifications/core/enumerators/c;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lme/carda/awesome_notifications/core/enumerators/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lme/carda/awesome_notifications/core/enumerators/c;",
        ">;",
        "Lme/carda/awesome_notifications/core/enumerators/q;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum camera:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum connectedDevice:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum dataSync:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum location:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum manifest:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum mediaPlayback:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum mediaProjection:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum microphone:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum none:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum phoneCall:Lme/carda/awesome_notifications/core/enumerators/c;

.field public static final enum redeliveryIntent:Lme/carda/awesome_notifications/core/enumerators/c;

.field static valueList:[Lme/carda/awesome_notifications/core/enumerators/c;


# instance fields
.field private final safeName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 16

    new-instance v0, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v1, "none"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2, v1}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/c;->none:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v1, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v3, "manifest"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v3}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, Lme/carda/awesome_notifications/core/enumerators/c;->manifest:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v3, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v5, "dataSync"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v5}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, Lme/carda/awesome_notifications/core/enumerators/c;->dataSync:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v5, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v7, "mediaPlayback"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v7}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, Lme/carda/awesome_notifications/core/enumerators/c;->mediaPlayback:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v7, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v9, "redeliveryIntent"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10, v9}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, Lme/carda/awesome_notifications/core/enumerators/c;->redeliveryIntent:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v9, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v11, "phoneCall"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12, v11}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v9, Lme/carda/awesome_notifications/core/enumerators/c;->phoneCall:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v11, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v13, "connectedDevice"

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14, v13}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v11, Lme/carda/awesome_notifications/core/enumerators/c;->connectedDevice:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v13, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v15, "mediaProjection"

    const/4 v14, 0x7

    invoke-direct {v13, v15, v14, v15}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v13, Lme/carda/awesome_notifications/core/enumerators/c;->mediaProjection:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v15, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v14, "location"

    const/16 v12, 0x8

    invoke-direct {v15, v14, v12, v14}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v15, Lme/carda/awesome_notifications/core/enumerators/c;->location:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v14, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v12, "camera"

    const/16 v10, 0x9

    invoke-direct {v14, v12, v10, v12}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v14, Lme/carda/awesome_notifications/core/enumerators/c;->camera:Lme/carda/awesome_notifications/core/enumerators/c;

    new-instance v12, Lme/carda/awesome_notifications/core/enumerators/c;

    const-string v10, "microphone"

    const/16 v8, 0xa

    invoke-direct {v12, v10, v8, v10}, Lme/carda/awesome_notifications/core/enumerators/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v12, Lme/carda/awesome_notifications/core/enumerators/c;->microphone:Lme/carda/awesome_notifications/core/enumerators/c;

    const/16 v10, 0xb

    new-array v10, v10, [Lme/carda/awesome_notifications/core/enumerators/c;

    aput-object v0, v10, v2

    aput-object v1, v10, v4

    aput-object v3, v10, v6

    const/4 v0, 0x3

    aput-object v5, v10, v0

    const/4 v0, 0x4

    aput-object v7, v10, v0

    const/4 v0, 0x5

    aput-object v9, v10, v0

    const/4 v0, 0x6

    aput-object v11, v10, v0

    const/4 v0, 0x7

    aput-object v13, v10, v0

    const/16 v0, 0x8

    aput-object v15, v10, v0

    const/16 v0, 0x9

    aput-object v14, v10, v0

    aput-object v12, v10, v8

    sput-object v10, Lme/carda/awesome_notifications/core/enumerators/c;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/c;

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/c;

    invoke-virtual {v0}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/c;

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/c;->valueList:[Lme/carda/awesome_notifications/core/enumerators/c;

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

    iput-object p1, p0, Lme/carda/awesome_notifications/core/enumerators/c;->safeName:Ljava/lang/String;

    return-void
.end method

.method public static i(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/c;
    .locals 6

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    const/16 v2, 0x70

    const/4 v3, 0x0

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_2

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->phoneCall:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_2
    const/16 v2, 0x6e

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_3

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->none:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_3
    const/16 v2, 0x63

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    const/4 v4, 0x1

    if-eqz v2, :cond_5

    const/16 v0, 0x61

    invoke-static {p0, v1, v4, v0}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_4

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->camera:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_4
    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->connectedDevice:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_5
    const/16 v2, 0x6d

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    const/16 v5, 0x6c

    if-eqz v2, :cond_9

    const/16 v0, 0x69

    invoke-static {p0, v1, v4, v0}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->microphone:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_6
    const/4 v0, 0x5

    invoke-static {p0, v1, v0, v5}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_7

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->mediaPlayback:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_7
    const/16 v2, 0x72

    invoke-static {p0, v1, v0, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_8

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->mediaProjection:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_8
    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->manifest:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_9
    const/16 v2, 0x64

    invoke-static {p0, v1, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result v2

    if-eqz v2, :cond_a

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->dataSync:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_a
    invoke-static {p0, v1, v3, v5}, Lme/carda/awesome_notifications/core/enumerators/p;->a(Ljava/lang/String;IIC)Z

    move-result p0

    if-eqz p0, :cond_b

    sget-object p0, Lme/carda/awesome_notifications/core/enumerators/c;->location:Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0

    :cond_b
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/c;
    .locals 1

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lme/carda/awesome_notifications/core/enumerators/c;

    return-object p0
.end method

.method public static values()[Lme/carda/awesome_notifications/core/enumerators/c;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/c;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/c;

    invoke-virtual {v0}, [Lme/carda/awesome_notifications/core/enumerators/c;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/c;

    return-object v0
.end method


# virtual methods
.method public g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/enumerators/c;->safeName:Ljava/lang/String;

    return-object v0
.end method

.method public k()I
    .locals 2

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/c$a;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x0

    return v0

    :pswitch_0
    const/4 v0, 0x4

    return v0

    :pswitch_1
    const/16 v0, 0x80

    return v0

    :pswitch_2
    const/16 v0, 0x20

    return v0

    :pswitch_3
    const/4 v0, 0x2

    return v0

    :pswitch_4
    const/4 v0, -0x1

    return v0

    :pswitch_5
    const/16 v0, 0x8

    return v0

    :pswitch_6
    const/4 v0, 0x1

    return v0

    :pswitch_7
    const/16 v0, 0x10

    return v0

    :pswitch_8
    const/16 v0, 0x40

    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
