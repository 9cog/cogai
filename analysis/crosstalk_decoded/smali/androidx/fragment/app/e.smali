.class public final synthetic Landroidx/fragment/app/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/fragment/app/w0$c;

.field public final synthetic f:Landroidx/fragment/app/w0$c;

.field public final synthetic g:Z

.field public final synthetic h:Ll0/a;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/w0$c;Landroidx/fragment/app/w0$c;ZLl0/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/e;->e:Landroidx/fragment/app/w0$c;

    iput-object p2, p0, Landroidx/fragment/app/e;->f:Landroidx/fragment/app/w0$c;

    iput-boolean p3, p0, Landroidx/fragment/app/e;->g:Z

    iput-object p4, p0, Landroidx/fragment/app/e;->h:Ll0/a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Landroidx/fragment/app/e;->e:Landroidx/fragment/app/w0$c;

    iget-object v1, p0, Landroidx/fragment/app/e;->f:Landroidx/fragment/app/w0$c;

    iget-boolean v2, p0, Landroidx/fragment/app/e;->g:Z

    iget-object v3, p0, Landroidx/fragment/app/e;->h:Ll0/a;

    invoke-static {v0, v1, v2, v3}, Landroidx/fragment/app/k;->x(Landroidx/fragment/app/w0$c;Landroidx/fragment/app/w0$c;ZLl0/a;)V

    return-void
.end method
