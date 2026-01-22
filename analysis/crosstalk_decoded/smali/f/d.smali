.class public final synthetic Lf/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/j;


# instance fields
.field public final synthetic e:Lf/e;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lf/b;

.field public final synthetic h:Lg/a;


# direct methods
.method public synthetic constructor <init>(Lf/e;Ljava/lang/String;Lf/b;Lg/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf/d;->e:Lf/e;

    iput-object p2, p0, Lf/d;->f:Ljava/lang/String;

    iput-object p3, p0, Lf/d;->g:Lf/b;

    iput-object p4, p0, Lf/d;->h:Lg/a;

    return-void
.end method


# virtual methods
.method public final g(Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V
    .locals 6

    iget-object v0, p0, Lf/d;->e:Lf/e;

    iget-object v1, p0, Lf/d;->f:Ljava/lang/String;

    iget-object v2, p0, Lf/d;->g:Lf/b;

    iget-object v3, p0, Lf/d;->h:Lg/a;

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v0 .. v5}, Lf/e;->a(Lf/e;Ljava/lang/String;Lf/b;Lg/a;Landroidx/lifecycle/l;Landroidx/lifecycle/g$a;)V

    return-void
.end method
