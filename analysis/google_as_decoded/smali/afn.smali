.class public final Lafn;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lajq;

.field public final d:Ljava/util/List;

.field public final e:Z

.field public final f:Lagn;

.field public final g:Ljava/util/concurrent/Executor;

.field public final h:Ljava/util/concurrent/Executor;

.field public final i:Z

.field public final j:Z

.field public final k:Ljava/util/Set;

.field public final l:Ljava/util/List;

.field public final m:Ljava/util/List;

.field public final n:Lbdx;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lajq;Lbdx;Ljava/util/List;ZLagn;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZLjava/util/Set;Ljava/util/List;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "journalMode"

    invoke-static {p7, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lafn;->a:Landroid/content/Context;

    iput-object p2, p0, Lafn;->b:Ljava/lang/String;

    iput-object p3, p0, Lafn;->c:Lajq;

    iput-object p4, p0, Lafn;->n:Lbdx;

    iput-object p5, p0, Lafn;->d:Ljava/util/List;

    iput-boolean p6, p0, Lafn;->e:Z

    iput-object p7, p0, Lafn;->f:Lagn;

    iput-object p8, p0, Lafn;->g:Ljava/util/concurrent/Executor;

    iput-object p9, p0, Lafn;->h:Ljava/util/concurrent/Executor;

    iput-boolean p10, p0, Lafn;->i:Z

    iput-boolean p11, p0, Lafn;->j:Z

    iput-object p12, p0, Lafn;->k:Ljava/util/Set;

    iput-object p13, p0, Lafn;->l:Ljava/util/List;

    iput-object p14, p0, Lafn;->m:Ljava/util/List;

    return-void
.end method
