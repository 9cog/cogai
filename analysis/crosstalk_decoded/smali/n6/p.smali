.class public final synthetic Ln6/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Ln6/t;

.field public final synthetic f:Lb5/a;

.field public final synthetic g:Ly7/l;

.field public final synthetic h:Landroid/util/Size;

.field public final synthetic i:Z

.field public final synthetic j:Lx/q;

.field public final synthetic k:Ly7/l;

.field public final synthetic l:Ljava/util/concurrent/Executor;

.field public final synthetic m:Z

.field public final synthetic n:Ly7/l;

.field public final synthetic o:Ly7/l;


# direct methods
.method public synthetic constructor <init>(Ln6/t;Lb5/a;Ly7/l;Landroid/util/Size;ZLx/q;Ly7/l;Ljava/util/concurrent/Executor;ZLy7/l;Ly7/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/p;->e:Ln6/t;

    iput-object p2, p0, Ln6/p;->f:Lb5/a;

    iput-object p3, p0, Ln6/p;->g:Ly7/l;

    iput-object p4, p0, Ln6/p;->h:Landroid/util/Size;

    iput-boolean p5, p0, Ln6/p;->i:Z

    iput-object p6, p0, Ln6/p;->j:Lx/q;

    iput-object p7, p0, Ln6/p;->k:Ly7/l;

    iput-object p8, p0, Ln6/p;->l:Ljava/util/concurrent/Executor;

    iput-boolean p9, p0, Ln6/p;->m:Z

    iput-object p10, p0, Ln6/p;->n:Ly7/l;

    iput-object p11, p0, Ln6/p;->o:Ly7/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget-object v0, p0, Ln6/p;->e:Ln6/t;

    iget-object v1, p0, Ln6/p;->f:Lb5/a;

    iget-object v2, p0, Ln6/p;->g:Ly7/l;

    iget-object v3, p0, Ln6/p;->h:Landroid/util/Size;

    iget-boolean v4, p0, Ln6/p;->i:Z

    iget-object v5, p0, Ln6/p;->j:Lx/q;

    iget-object v6, p0, Ln6/p;->k:Ly7/l;

    iget-object v7, p0, Ln6/p;->l:Ljava/util/concurrent/Executor;

    iget-boolean v8, p0, Ln6/p;->m:Z

    iget-object v9, p0, Ln6/p;->n:Ly7/l;

    iget-object v10, p0, Ln6/p;->o:Ly7/l;

    invoke-static/range {v0 .. v10}, Ln6/t;->c(Ln6/t;Lb5/a;Ly7/l;Landroid/util/Size;ZLx/q;Ly7/l;Ljava/util/concurrent/Executor;ZLy7/l;Ly7/l;)V

    return-void
.end method
