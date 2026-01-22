.class public final Li0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li0/c$a;
    }
.end annotation


# instance fields
.field private final a:Li0/a;

.field private final b:Li0/d;

.field private final c:Li0/b;

.field private final d:I


# direct methods
.method constructor <init>(Li0/a;Li0/d;Li0/b;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Li0/c;->a:Li0/a;

    iput-object p2, p0, Li0/c;->b:Li0/d;

    iput-object p3, p0, Li0/c;->c:Li0/b;

    iput p4, p0, Li0/c;->d:I

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget v0, p0, Li0/c;->d:I

    return v0
.end method

.method public b()Li0/a;
    .locals 1

    iget-object v0, p0, Li0/c;->a:Li0/a;

    return-object v0
.end method

.method public c()Li0/b;
    .locals 1

    iget-object v0, p0, Li0/c;->c:Li0/b;

    return-object v0
.end method

.method public d()Li0/d;
    .locals 1

    iget-object v0, p0, Li0/c;->b:Li0/d;

    return-object v0
.end method
