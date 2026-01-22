.class public final Lcxk;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:I

.field public b:Lchv;

.field public c:Lj$/util/Optional;

.field public d:I

.field public e:Lj$/util/Optional;

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:Ljava/lang/String;

.field public k:Lj$/util/Optional;

.field public l:Lj$/util/Optional;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->c:Lj$/util/Optional;

    const/4 v0, -0x1

    iput v0, p0, Lcxk;->d:I

    .line 2
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->e:Lj$/util/Optional;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcxk;->f:Z

    iput-boolean v0, p0, Lcxk;->g:Z

    iput-boolean v0, p0, Lcxk;->h:Z

    iput-boolean v0, p0, Lcxk;->i:Z

    const-string v0, ""

    iput-object v0, p0, Lcxk;->j:Ljava/lang/String;

    .line 3
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->k:Lj$/util/Optional;

    .line 4
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->l:Lj$/util/Optional;

    return-void
.end method

.method public constructor <init>(Lcxl;)V
    .locals 2

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->c:Lj$/util/Optional;

    const/4 v0, -0x1

    iput v0, p0, Lcxk;->d:I

    .line 6
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->e:Lj$/util/Optional;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcxk;->f:Z

    iput-boolean v0, p0, Lcxk;->g:Z

    iput-boolean v0, p0, Lcxk;->h:Z

    iput-boolean v0, p0, Lcxk;->i:Z

    const-string v0, ""

    iput-object v0, p0, Lcxk;->j:Ljava/lang/String;

    .line 7
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->k:Lj$/util/Optional;

    .line 8
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->l:Lj$/util/Optional;

    iget v0, p1, Lcxl;->a:I

    iput v0, p0, Lcxk;->a:I

    iget-object v0, p1, Lcxl;->b:Lchv;

    iput-object v0, p0, Lcxk;->b:Lchv;

    iget-object v0, p1, Lcxl;->c:Lj$/util/Optional;

    iput-object v0, p0, Lcxk;->c:Lj$/util/Optional;

    iget v0, p1, Lcxl;->d:I

    iput v0, p0, Lcxk;->d:I

    iget-boolean v0, p1, Lcxl;->f:Z

    iput-boolean v0, p0, Lcxk;->f:Z

    iget-boolean v0, p1, Lcxl;->g:Z

    iput-boolean v0, p0, Lcxk;->g:Z

    iget-boolean v0, p1, Lcxl;->h:Z

    iput-boolean v0, p0, Lcxk;->h:Z

    iget-boolean v0, p1, Lcxl;->i:Z

    iput-boolean v0, p0, Lcxk;->i:Z

    iget-wide v0, p1, Lcxl;->e:J

    .line 9
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    move-result-object v0

    iput-object v0, p0, Lcxk;->e:Lj$/util/Optional;

    iget-object v0, p1, Lcxl;->j:Ljava/lang/String;

    iput-object v0, p0, Lcxk;->j:Ljava/lang/String;

    iget-object v0, p1, Lcxl;->k:Lj$/util/Optional;

    iput-object v0, p0, Lcxk;->k:Lj$/util/Optional;

    iget-object p1, p1, Lcxl;->l:Lj$/util/Optional;

    iput-object p1, p0, Lcxk;->l:Lj$/util/Optional;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcxk;->l:Lj$/util/Optional;

    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final b(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lj$/util/Optional;->ofNullable(Ljava/lang/Object;)Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcxk;->c:Lj$/util/Optional;

    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcxk;->k:Lj$/util/Optional;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcxk;->k:Lj$/util/Optional;

    .line 14
    .line 15
    :cond_0
    return-void
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
