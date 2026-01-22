.class public final synthetic Lj0/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj0/d$a;


# instance fields
.field public final synthetic a:Lj0/d;


# direct methods
.method public synthetic constructor <init>(Lj0/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj0/c;->a:Lj0/d;

    return-void
.end method


# virtual methods
.method public final a(II)Lb5/a;
    .locals 1

    iget-object v0, p0, Lj0/c;->a:Lj0/d;

    invoke-static {v0, p1, p2}, Lj0/d;->W(Lj0/d;II)Lb5/a;

    move-result-object p1

    return-object p1
.end method
