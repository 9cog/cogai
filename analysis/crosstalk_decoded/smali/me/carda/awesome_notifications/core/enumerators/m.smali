.class public final enum Lme/carda/awesome_notifications/core/enumerators/m;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lme/carda/awesome_notifications/core/enumerators/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lme/carda/awesome_notifications/core/enumerators/m;",
        ">;",
        "Lme/carda/awesome_notifications/core/enumerators/q;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum buffering:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum connecting:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum error:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum forwarding:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum next:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum none:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum paused:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum playing:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum previous:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum rewinding:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum skippingToQueueItem:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum stopped:Lme/carda/awesome_notifications/core/enumerators/m;

.field public static final enum unknown:Lme/carda/awesome_notifications/core/enumerators/m;


# instance fields
.field public final rawValue:I

.field private final safeName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    new-instance v0, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v1, "unknown"

    const/4 v2, 0x0

    const/4 v3, -0x1

    invoke-direct {v0, v1, v2, v1, v3}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v0, Lme/carda/awesome_notifications/core/enumerators/m;->unknown:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v1, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v3, "none"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4, v3, v2}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v1, Lme/carda/awesome_notifications/core/enumerators/m;->none:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v3, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v5, "stopped"

    const/4 v6, 0x2

    invoke-direct {v3, v5, v6, v5, v4}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v3, Lme/carda/awesome_notifications/core/enumerators/m;->stopped:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v5, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v7, "paused"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v7, v6}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v5, Lme/carda/awesome_notifications/core/enumerators/m;->paused:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v7, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v9, "playing"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10, v9, v8}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v7, Lme/carda/awesome_notifications/core/enumerators/m;->playing:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v9, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v11, "forwarding"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12, v11, v10}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v9, Lme/carda/awesome_notifications/core/enumerators/m;->forwarding:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v11, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v13, "rewinding"

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14, v13, v12}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v11, Lme/carda/awesome_notifications/core/enumerators/m;->rewinding:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v13, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v15, "buffering"

    const/4 v12, 0x7

    invoke-direct {v13, v15, v12, v15, v14}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v13, Lme/carda/awesome_notifications/core/enumerators/m;->buffering:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v15, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v14, "error"

    const/16 v10, 0x8

    invoke-direct {v15, v14, v10, v14, v12}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v15, Lme/carda/awesome_notifications/core/enumerators/m;->error:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v14, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v12, "connecting"

    const/16 v8, 0x9

    invoke-direct {v14, v12, v8, v12, v10}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v14, Lme/carda/awesome_notifications/core/enumerators/m;->connecting:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v12, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v10, "previous"

    const/16 v6, 0xa

    const-string v4, "previous"

    invoke-direct {v12, v10, v6, v4, v8}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v12, Lme/carda/awesome_notifications/core/enumerators/m;->previous:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v4, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v10, "next"

    const/16 v8, 0xb

    const-string v2, "next"

    invoke-direct {v4, v10, v8, v2, v6}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v4, Lme/carda/awesome_notifications/core/enumerators/m;->next:Lme/carda/awesome_notifications/core/enumerators/m;

    new-instance v2, Lme/carda/awesome_notifications/core/enumerators/m;

    const-string v10, "skippingToQueueItem"

    const/16 v6, 0xc

    move-object/from16 v16, v4

    const-string v4, "skippingToQueueItem"

    invoke-direct {v2, v10, v6, v4, v8}, Lme/carda/awesome_notifications/core/enumerators/m;-><init>(Ljava/lang/String;ILjava/lang/String;I)V

    sput-object v2, Lme/carda/awesome_notifications/core/enumerators/m;->skippingToQueueItem:Lme/carda/awesome_notifications/core/enumerators/m;

    const/16 v4, 0xd

    new-array v4, v4, [Lme/carda/awesome_notifications/core/enumerators/m;

    const/4 v6, 0x0

    aput-object v0, v4, v6

    const/4 v0, 0x1

    aput-object v1, v4, v0

    const/4 v0, 0x2

    aput-object v3, v4, v0

    const/4 v0, 0x3

    aput-object v5, v4, v0

    const/4 v0, 0x4

    aput-object v7, v4, v0

    const/4 v0, 0x5

    aput-object v9, v4, v0

    const/4 v0, 0x6

    aput-object v11, v4, v0

    const/4 v0, 0x7

    aput-object v13, v4, v0

    const/16 v0, 0x8

    aput-object v15, v4, v0

    const/16 v0, 0x9

    aput-object v14, v4, v0

    const/16 v0, 0xa

    aput-object v12, v4, v0

    aput-object v16, v4, v8

    const/16 v0, 0xc

    aput-object v2, v4, v0

    sput-object v4, Lme/carda/awesome_notifications/core/enumerators/m;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/m;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lme/carda/awesome_notifications/core/enumerators/m;->safeName:Ljava/lang/String;

    iput p4, p0, Lme/carda/awesome_notifications/core/enumerators/m;->rawValue:I

    return-void
.end method

.method public static i(Ljava/lang/Object;)Lme/carda/awesome_notifications/core/enumerators/m;
    .locals 5

    instance-of v0, p0, Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p0, Ljava/lang/String;

    invoke-static {}, Lme/carda/awesome_notifications/core/enumerators/m;->values()[Lme/carda/awesome_notifications/core/enumerators/m;

    move-result-object v0

    array-length v2, v0

    :goto_0
    if-ge v1, v2, :cond_3

    aget-object v3, v0, v1

    iget-object v4, v3, Lme/carda/awesome_notifications/core/enumerators/m;->safeName:Ljava/lang/String;

    invoke-virtual {v4, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    instance-of v0, p0, Ljava/lang/Number;

    if-eqz v0, :cond_3

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0

    invoke-static {}, Lme/carda/awesome_notifications/core/enumerators/m;->values()[Lme/carda/awesome_notifications/core/enumerators/m;

    move-result-object v0

    array-length v2, v0

    :goto_1
    if-ge v1, v2, :cond_3

    aget-object v3, v0, v1

    iget v4, v3, Lme/carda/awesome_notifications/core/enumerators/m;->rawValue:I

    if-ne v4, p0, :cond_2

    return-object v3

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    const/4 p0, 0x0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lme/carda/awesome_notifications/core/enumerators/m;
    .locals 1

    const-class v0, Lme/carda/awesome_notifications/core/enumerators/m;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lme/carda/awesome_notifications/core/enumerators/m;

    return-object p0
.end method

.method public static values()[Lme/carda/awesome_notifications/core/enumerators/m;
    .locals 1

    sget-object v0, Lme/carda/awesome_notifications/core/enumerators/m;->$VALUES:[Lme/carda/awesome_notifications/core/enumerators/m;

    invoke-virtual {v0}, [Lme/carda/awesome_notifications/core/enumerators/m;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lme/carda/awesome_notifications/core/enumerators/m;

    return-object v0
.end method


# virtual methods
.method public g()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lme/carda/awesome_notifications/core/enumerators/m;->safeName:Ljava/lang/String;

    return-object v0
.end method
