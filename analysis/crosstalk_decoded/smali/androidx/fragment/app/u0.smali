.class public final synthetic Landroidx/fragment/app/u0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/fragment/app/w0;

.field public final synthetic f:Landroidx/fragment/app/w0$b;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/w0;Landroidx/fragment/app/w0$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/u0;->e:Landroidx/fragment/app/w0;

    iput-object p2, p0, Landroidx/fragment/app/u0;->f:Landroidx/fragment/app/w0$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Landroidx/fragment/app/u0;->e:Landroidx/fragment/app/w0;

    iget-object v1, p0, Landroidx/fragment/app/u0;->f:Landroidx/fragment/app/w0$b;

    invoke-static {v0, v1}, Landroidx/fragment/app/w0;->b(Landroidx/fragment/app/w0;Landroidx/fragment/app/w0$b;)V

    return-void
.end method
