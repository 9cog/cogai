.class public final synthetic Landroidx/activity/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/activity/ComponentActivity$f;

.field public final synthetic f:I

.field public final synthetic g:Lg/a$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/ComponentActivity$f;ILg/a$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/activity/k;->e:Landroidx/activity/ComponentActivity$f;

    iput p2, p0, Landroidx/activity/k;->f:I

    iput-object p3, p0, Landroidx/activity/k;->g:Lg/a$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/activity/k;->e:Landroidx/activity/ComponentActivity$f;

    iget v1, p0, Landroidx/activity/k;->f:I

    iget-object v2, p0, Landroidx/activity/k;->g:Lg/a$a;

    invoke-static {v0, v1, v2}, Landroidx/activity/ComponentActivity$f;->r(Landroidx/activity/ComponentActivity$f;ILg/a$a;)V

    return-void
.end method
