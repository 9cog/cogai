.class public final synthetic Landroidx/browser/customtabs/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/browser/customtabs/k;

.field public final synthetic f:Z

.field public final synthetic g:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/browser/customtabs/g;->e:Landroidx/browser/customtabs/k;

    iput-boolean p2, p0, Landroidx/browser/customtabs/g;->f:Z

    iput-object p3, p0, Landroidx/browser/customtabs/g;->g:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/browser/customtabs/g;->e:Landroidx/browser/customtabs/k;

    iget-boolean v1, p0, Landroidx/browser/customtabs/g;->f:Z

    iget-object v2, p0, Landroidx/browser/customtabs/g;->g:Landroid/os/Bundle;

    invoke-static {v0, v1, v2}, Landroidx/browser/customtabs/j$a;->l(Landroidx/browser/customtabs/k;ZLandroid/os/Bundle;)V

    return-void
.end method
