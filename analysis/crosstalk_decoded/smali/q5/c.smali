.class Lq5/c;
.super Lk5/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk5/w<",
        "Ljava/sql/Timestamp;",
        ">;"
    }
.end annotation


# static fields
.field static final b:Lk5/x;


# instance fields
.field private final a:Lk5/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lk5/w<",
            "Ljava/util/Date;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lq5/c$a;

    invoke-direct {v0}, Lq5/c$a;-><init>()V

    sput-object v0, Lq5/c;->b:Lk5/x;

    return-void
.end method

.method private constructor <init>(Lk5/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk5/w<",
            "Ljava/util/Date;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Lk5/w;-><init>()V

    iput-object p1, p0, Lq5/c;->a:Lk5/w;

    return-void
.end method

.method synthetic constructor <init>(Lk5/w;Lq5/c$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lq5/c;-><init>(Lk5/w;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ls5/a;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lq5/c;->e(Ls5/a;)Ljava/sql/Timestamp;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Ls5/c;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Ljava/sql/Timestamp;

    invoke-virtual {p0, p1, p2}, Lq5/c;->f(Ls5/c;Ljava/sql/Timestamp;)V

    return-void
.end method

.method public e(Ls5/a;)Ljava/sql/Timestamp;
    .locals 3

    iget-object v0, p0, Lq5/c;->a:Lk5/w;

    invoke-virtual {v0, p1}, Lk5/w;->b(Ls5/a;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Date;

    if-eqz p1, :cond_0

    new-instance v0, Ljava/sql/Timestamp;

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/sql/Timestamp;-><init>(J)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public f(Ls5/c;Ljava/sql/Timestamp;)V
    .locals 1

    iget-object v0, p0, Lq5/c;->a:Lk5/w;

    invoke-virtual {v0, p1, p2}, Lk5/w;->d(Ls5/c;Ljava/lang/Object;)V

    return-void
.end method
