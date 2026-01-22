.class public final enum Le7/s$g;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le7/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "g"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Le7/s$g;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Le7/s$g;

.field public static final enum DATETIME:Le7/s$g;

.field public static final enum EMAIL_ADDRESS:Le7/s$g;

.field public static final enum MULTILINE:Le7/s$g;

.field public static final enum NAME:Le7/s$g;

.field public static final enum NONE:Le7/s$g;

.field public static final enum NUMBER:Le7/s$g;

.field public static final enum PHONE:Le7/s$g;

.field public static final enum POSTAL_ADDRESS:Le7/s$g;

.field public static final enum TEXT:Le7/s$g;

.field public static final enum URL:Le7/s$g;

.field public static final enum VISIBLE_PASSWORD:Le7/s$g;


# instance fields
.field private final encodedName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Le7/s$g;

    const-string v1, "TEXT"

    const/4 v2, 0x0

    const-string v3, "TextInputType.text"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->TEXT:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "DATETIME"

    const/4 v2, 0x1

    const-string v3, "TextInputType.datetime"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->DATETIME:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "NAME"

    const/4 v2, 0x2

    const-string v3, "TextInputType.name"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->NAME:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "POSTAL_ADDRESS"

    const/4 v2, 0x3

    const-string v3, "TextInputType.address"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->POSTAL_ADDRESS:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "NUMBER"

    const/4 v2, 0x4

    const-string v3, "TextInputType.number"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->NUMBER:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "PHONE"

    const/4 v2, 0x5

    const-string v3, "TextInputType.phone"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->PHONE:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "MULTILINE"

    const/4 v2, 0x6

    const-string v3, "TextInputType.multiline"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->MULTILINE:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "EMAIL_ADDRESS"

    const/4 v2, 0x7

    const-string v3, "TextInputType.emailAddress"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->EMAIL_ADDRESS:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "URL"

    const/16 v2, 0x8

    const-string v3, "TextInputType.url"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->URL:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "VISIBLE_PASSWORD"

    const/16 v2, 0x9

    const-string v3, "TextInputType.visiblePassword"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->VISIBLE_PASSWORD:Le7/s$g;

    new-instance v0, Le7/s$g;

    const-string v1, "NONE"

    const/16 v2, 0xa

    const-string v3, "TextInputType.none"

    invoke-direct {v0, v1, v2, v3}, Le7/s$g;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Le7/s$g;->NONE:Le7/s$g;

    invoke-static {}, Le7/s$g;->g()[Le7/s$g;

    move-result-object v0

    sput-object v0, Le7/s$g;->$VALUES:[Le7/s$g;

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

    iput-object p3, p0, Le7/s$g;->encodedName:Ljava/lang/String;

    return-void
.end method

.method private static synthetic g()[Le7/s$g;
    .locals 3

    const/16 v0, 0xb

    new-array v0, v0, [Le7/s$g;

    sget-object v1, Le7/s$g;->TEXT:Le7/s$g;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->DATETIME:Le7/s$g;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->NAME:Le7/s$g;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->POSTAL_ADDRESS:Le7/s$g;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->NUMBER:Le7/s$g;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->PHONE:Le7/s$g;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->MULTILINE:Le7/s$g;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->EMAIL_ADDRESS:Le7/s$g;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->URL:Le7/s$g;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->VISIBLE_PASSWORD:Le7/s$g;

    const/16 v2, 0x9

    aput-object v1, v0, v2

    sget-object v1, Le7/s$g;->NONE:Le7/s$g;

    const/16 v2, 0xa

    aput-object v1, v0, v2

    return-object v0
.end method

.method static i(Ljava/lang/String;)Le7/s$g;
    .locals 5

    invoke-static {}, Le7/s$g;->values()[Le7/s$g;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    iget-object v4, v3, Le7/s$g;->encodedName:Ljava/lang/String;

    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/NoSuchFieldException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "No such TextInputType: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/NoSuchFieldException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Le7/s$g;
    .locals 1

    const-class v0, Le7/s$g;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Le7/s$g;

    return-object p0
.end method

.method public static values()[Le7/s$g;
    .locals 1

    sget-object v0, Le7/s$g;->$VALUES:[Le7/s$g;

    invoke-virtual {v0}, [Le7/s$g;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Le7/s$g;

    return-object v0
.end method
