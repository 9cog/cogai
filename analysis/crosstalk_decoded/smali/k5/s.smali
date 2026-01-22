.class public abstract enum Lk5/s;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lk5/s;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lk5/s;

.field public static final enum DEFAULT:Lk5/s;

.field public static final enum STRING:Lk5/s;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lk5/s$a;

    const-string v1, "DEFAULT"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lk5/s$a;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lk5/s;->DEFAULT:Lk5/s;

    new-instance v1, Lk5/s$b;

    const-string v3, "STRING"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Lk5/s$b;-><init>(Ljava/lang/String;I)V

    sput-object v1, Lk5/s;->STRING:Lk5/s;

    const/4 v3, 0x2

    new-array v3, v3, [Lk5/s;

    aput-object v0, v3, v2

    aput-object v1, v3, v4

    sput-object v3, Lk5/s;->$VALUES:[Lk5/s;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;ILk5/s$a;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lk5/s;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lk5/s;
    .locals 1

    const-class v0, Lk5/s;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lk5/s;

    return-object p0
.end method

.method public static values()[Lk5/s;
    .locals 1

    sget-object v0, Lk5/s;->$VALUES:[Lk5/s;

    invoke-virtual {v0}, [Lk5/s;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lk5/s;

    return-object v0
.end method
