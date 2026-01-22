.class public Lp8/f;
.super Li8/g1;
.source "SourceFile"


# instance fields
.field private final h:I

.field private final i:I

.field private final j:J

.field private final k:Ljava/lang/String;

.field private l:Lp8/a;


# direct methods
.method public constructor <init>(IIJLjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Li8/g1;-><init>()V

    iput p1, p0, Lp8/f;->h:I

    iput p2, p0, Lp8/f;->i:I

    iput-wide p3, p0, Lp8/f;->j:J

    iput-object p5, p0, Lp8/f;->k:Ljava/lang/String;

    invoke-direct {p0}, Lp8/f;->S()Lp8/a;

    move-result-object p1

    iput-object p1, p0, Lp8/f;->l:Lp8/a;

    return-void
.end method

.method private final S()Lp8/a;
    .locals 7

    new-instance v6, Lp8/a;

    iget v1, p0, Lp8/f;->h:I

    iget v2, p0, Lp8/f;->i:I

    iget-wide v3, p0, Lp8/f;->j:J

    iget-object v5, p0, Lp8/f;->k:Ljava/lang/String;

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lp8/a;-><init>(IIJLjava/lang/String;)V

    return-object v6
.end method


# virtual methods
.method public P(Lq7/g;Ljava/lang/Runnable;)V
    .locals 6

    iget-object v0, p0, Lp8/f;->l:Lp8/a;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x6

    const/4 v5, 0x0

    move-object v1, p2

    invoke-static/range {v0 .. v5}, Lp8/a;->n(Lp8/a;Ljava/lang/Runnable;Lp8/i;ZILjava/lang/Object;)V

    return-void
.end method

.method public final T(Ljava/lang/Runnable;Lp8/i;Z)V
    .locals 1

    iget-object v0, p0, Lp8/f;->l:Lp8/a;

    invoke-virtual {v0, p1, p2, p3}, Lp8/a;->l(Ljava/lang/Runnable;Lp8/i;Z)V

    return-void
.end method
